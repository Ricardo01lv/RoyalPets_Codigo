package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.VeterinarioAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.domain.Veterinario;
import com.mycompany.royalpets.domain.enumeration.Estado;
import com.mycompany.royalpets.repository.VeterinarioRepository;
import com.mycompany.royalpets.service.VeterinarioService;
import com.mycompany.royalpets.service.dto.VeterinarioDTO;
import com.mycompany.royalpets.service.mapper.VeterinarioMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link VeterinarioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class VeterinarioResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_LICENCIA_PROFESIONAL = "AAAAAAAAAA";
    private static final String UPDATED_LICENCIA_PROFESIONAL = "BBBBBBBBBB";

    private static final String DEFAULT_ESPECIALIDAD = "AAAAAAAAAA";
    private static final String UPDATED_ESPECIALIDAD = "BBBBBBBBBB";

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final LocalTime DEFAULT_HORA_INICIO_JORNADA = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_INICIO_JORNADA = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_HORA_FIN_JORNADA = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_FIN_JORNADA = LocalTime.MAX.withNano(0);

    private static final String DEFAULT_DIAS_ATENCION = "AAAAAAAAAA";
    private static final String UPDATED_DIAS_ATENCION = "BBBBBBBBBB";

    private static final Integer DEFAULT_DURACION_CITA = 1;
    private static final Integer UPDATED_DURACION_CITA = 2;

    private static final String ENTITY_API_URL = "/api/veterinarios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Mock
    private VeterinarioRepository veterinarioRepositoryMock;

    @Autowired
    private VeterinarioMapper veterinarioMapper;

    @Mock
    private VeterinarioService veterinarioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVeterinarioMockMvc;

    private Veterinario veterinario;

    private Veterinario insertedVeterinario;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Veterinario createEntity(EntityManager em) {
        Veterinario veterinario = new Veterinario()
            .licenciaProfesional(DEFAULT_LICENCIA_PROFESIONAL)
            .especialidad(DEFAULT_ESPECIALIDAD)
            .estado(DEFAULT_ESTADO)
            .horaInicioJornada(DEFAULT_HORA_INICIO_JORNADA)
            .horaFinJornada(DEFAULT_HORA_FIN_JORNADA)
            .diasAtencion(DEFAULT_DIAS_ATENCION)
            .duracionCita(DEFAULT_DURACION_CITA);
        // Add required entity
        Perfil perfil;
        if (TestUtil.findAll(em, Perfil.class).isEmpty()) {
            perfil = PerfilResourceIT.createEntity(em);
            em.persist(perfil);
            em.flush();
        } else {
            perfil = TestUtil.findAll(em, Perfil.class).getFirst();
        }
        veterinario.setPerfil(perfil);
        return veterinario;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Veterinario createUpdatedEntity(EntityManager em) {
        Veterinario updatedVeterinario = new Veterinario()
            .licenciaProfesional(UPDATED_LICENCIA_PROFESIONAL)
            .especialidad(UPDATED_ESPECIALIDAD)
            .estado(UPDATED_ESTADO)
            .horaInicioJornada(UPDATED_HORA_INICIO_JORNADA)
            .horaFinJornada(UPDATED_HORA_FIN_JORNADA)
            .diasAtencion(UPDATED_DIAS_ATENCION)
            .duracionCita(UPDATED_DURACION_CITA);
        // Add required entity
        Perfil perfil;
        if (TestUtil.findAll(em, Perfil.class).isEmpty()) {
            perfil = PerfilResourceIT.createUpdatedEntity(em);
            em.persist(perfil);
            em.flush();
        } else {
            perfil = TestUtil.findAll(em, Perfil.class).getFirst();
        }
        updatedVeterinario.setPerfil(perfil);
        return updatedVeterinario;
    }

    @BeforeEach
    void initTest() {
        veterinario = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedVeterinario != null) {
            veterinarioRepository.delete(insertedVeterinario);
            insertedVeterinario = null;
        }
    }

    @Test
    @Transactional
    void createVeterinario() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);
        var returnedVeterinarioDTO = om.readValue(
            restVeterinarioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VeterinarioDTO.class
        );

        // Validate the Veterinario in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVeterinario = veterinarioMapper.toEntity(returnedVeterinarioDTO);
        assertVeterinarioUpdatableFieldsEquals(returnedVeterinario, getPersistedVeterinario(returnedVeterinario));

        insertedVeterinario = returnedVeterinario;
    }

    @Test
    @Transactional
    void createVeterinarioWithExistingId() throws Exception {
        // Create the Veterinario with an existing ID
        veterinario.setId(1L);
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLicenciaProfesionalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setLicenciaProfesional(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEspecialidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setEspecialidad(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setEstado(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraInicioJornadaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setHoraInicioJornada(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraFinJornadaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setHoraFinJornada(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDiasAtencionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setDiasAtencion(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        veterinario.setDuracionCita(null);

        // Create the Veterinario, which fails.
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        restVeterinarioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllVeterinarios() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        // Get all the veterinarioList
        restVeterinarioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(veterinario.getId().intValue())))
            .andExpect(jsonPath("$.[*].licenciaProfesional").value(hasItem(DEFAULT_LICENCIA_PROFESIONAL)))
            .andExpect(jsonPath("$.[*].especialidad").value(hasItem(DEFAULT_ESPECIALIDAD)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].horaInicioJornada").value(hasItem(DEFAULT_HORA_INICIO_JORNADA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].horaFinJornada").value(hasItem(DEFAULT_HORA_FIN_JORNADA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].diasAtencion").value(hasItem(DEFAULT_DIAS_ATENCION)))
            .andExpect(jsonPath("$.[*].duracionCita").value(hasItem(DEFAULT_DURACION_CITA)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVeterinariosWithEagerRelationshipsIsEnabled() throws Exception {
        when(veterinarioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVeterinarioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(veterinarioServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVeterinariosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(veterinarioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVeterinarioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(veterinarioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getVeterinario() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        // Get the veterinario
        restVeterinarioMockMvc
            .perform(get(ENTITY_API_URL_ID, veterinario.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(veterinario.getId().intValue()))
            .andExpect(jsonPath("$.licenciaProfesional").value(DEFAULT_LICENCIA_PROFESIONAL))
            .andExpect(jsonPath("$.especialidad").value(DEFAULT_ESPECIALIDAD))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.horaInicioJornada").value(DEFAULT_HORA_INICIO_JORNADA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.horaFinJornada").value(DEFAULT_HORA_FIN_JORNADA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.diasAtencion").value(DEFAULT_DIAS_ATENCION))
            .andExpect(jsonPath("$.duracionCita").value(DEFAULT_DURACION_CITA));
    }

    @Test
    @Transactional
    void getNonExistingVeterinario() throws Exception {
        // Get the veterinario
        restVeterinarioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVeterinario() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the veterinario
        Veterinario updatedVeterinario = veterinarioRepository.findById(veterinario.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVeterinario are not directly saved in db
        em.detach(updatedVeterinario);
        updatedVeterinario
            .licenciaProfesional(UPDATED_LICENCIA_PROFESIONAL)
            .especialidad(UPDATED_ESPECIALIDAD)
            .estado(UPDATED_ESTADO)
            .horaInicioJornada(UPDATED_HORA_INICIO_JORNADA)
            .horaFinJornada(UPDATED_HORA_FIN_JORNADA)
            .diasAtencion(UPDATED_DIAS_ATENCION)
            .duracionCita(UPDATED_DURACION_CITA);
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(updatedVeterinario);

        restVeterinarioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, veterinarioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(veterinarioDTO))
            )
            .andExpect(status().isOk());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVeterinarioToMatchAllProperties(updatedVeterinario);
    }

    @Test
    @Transactional
    void putNonExistingVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, veterinarioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(veterinarioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(veterinarioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVeterinarioWithPatch() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the veterinario using partial update
        Veterinario partialUpdatedVeterinario = new Veterinario();
        partialUpdatedVeterinario.setId(veterinario.getId());

        partialUpdatedVeterinario
            .licenciaProfesional(UPDATED_LICENCIA_PROFESIONAL)
            .estado(UPDATED_ESTADO)
            .horaInicioJornada(UPDATED_HORA_INICIO_JORNADA)
            .horaFinJornada(UPDATED_HORA_FIN_JORNADA)
            .diasAtencion(UPDATED_DIAS_ATENCION)
            .duracionCita(UPDATED_DURACION_CITA);

        restVeterinarioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVeterinario.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVeterinario))
            )
            .andExpect(status().isOk());

        // Validate the Veterinario in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVeterinarioUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedVeterinario, veterinario),
            getPersistedVeterinario(veterinario)
        );
    }

    @Test
    @Transactional
    void fullUpdateVeterinarioWithPatch() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the veterinario using partial update
        Veterinario partialUpdatedVeterinario = new Veterinario();
        partialUpdatedVeterinario.setId(veterinario.getId());

        partialUpdatedVeterinario
            .licenciaProfesional(UPDATED_LICENCIA_PROFESIONAL)
            .especialidad(UPDATED_ESPECIALIDAD)
            .estado(UPDATED_ESTADO)
            .horaInicioJornada(UPDATED_HORA_INICIO_JORNADA)
            .horaFinJornada(UPDATED_HORA_FIN_JORNADA)
            .diasAtencion(UPDATED_DIAS_ATENCION)
            .duracionCita(UPDATED_DURACION_CITA);

        restVeterinarioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVeterinario.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVeterinario))
            )
            .andExpect(status().isOk());

        // Validate the Veterinario in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVeterinarioUpdatableFieldsEquals(partialUpdatedVeterinario, getPersistedVeterinario(partialUpdatedVeterinario));
    }

    @Test
    @Transactional
    void patchNonExistingVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, veterinarioDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(veterinarioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(veterinarioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVeterinario() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        veterinario.setId(longCount.incrementAndGet());

        // Create the Veterinario
        VeterinarioDTO veterinarioDTO = veterinarioMapper.toDto(veterinario);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVeterinarioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(veterinarioDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Veterinario in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVeterinario() throws Exception {
        // Initialize the database
        insertedVeterinario = veterinarioRepository.saveAndFlush(veterinario);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the veterinario
        restVeterinarioMockMvc
            .perform(delete(ENTITY_API_URL_ID, veterinario.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return veterinarioRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Veterinario getPersistedVeterinario(Veterinario veterinario) {
        return veterinarioRepository.findById(veterinario.getId()).orElseThrow();
    }

    protected void assertPersistedVeterinarioToMatchAllProperties(Veterinario expectedVeterinario) {
        assertVeterinarioAllPropertiesEquals(expectedVeterinario, getPersistedVeterinario(expectedVeterinario));
    }

    protected void assertPersistedVeterinarioToMatchUpdatableProperties(Veterinario expectedVeterinario) {
        assertVeterinarioAllUpdatablePropertiesEquals(expectedVeterinario, getPersistedVeterinario(expectedVeterinario));
    }
}
