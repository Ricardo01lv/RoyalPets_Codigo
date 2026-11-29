package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.CitaMedicaAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.CitaMedica;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.domain.Veterinario;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import com.mycompany.royalpets.repository.CitaMedicaRepository;
import com.mycompany.royalpets.service.CitaMedicaService;
import com.mycompany.royalpets.service.dto.CitaMedicaDTO;
import com.mycompany.royalpets.service.mapper.CitaMedicaMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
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
 * Integration tests for the {@link CitaMedicaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CitaMedicaResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_FECHA_CITA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_CITA = LocalDate.parse("2023-12-08");

    private static final String DEFAULT_MOTIVO_CITA = "AAAAAAAAAA";
    private static final String UPDATED_MOTIVO_CITA = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_HORA_INICIO = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_INICIO = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_HORA_FIN = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_FIN = LocalTime.MAX.withNano(0);

    private static final EstadoAgenda DEFAULT_ESTADO = EstadoAgenda.PROGRAMADA;
    private static final EstadoAgenda UPDATED_ESTADO = EstadoAgenda.ATENDIDA;

    private static final String ENTITY_API_URL = "/api/cita-medicas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CitaMedicaRepository citaMedicaRepository;

    @Mock
    private CitaMedicaRepository citaMedicaRepositoryMock;

    @Autowired
    private CitaMedicaMapper citaMedicaMapper;

    @Mock
    private CitaMedicaService citaMedicaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCitaMedicaMockMvc;

    private CitaMedica citaMedica;

    private CitaMedica insertedCitaMedica;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaMedica createEntity(EntityManager em) {
        CitaMedica citaMedica = new CitaMedica()
            .fechaCita(DEFAULT_FECHA_CITA)
            .motivoCita(DEFAULT_MOTIVO_CITA)
            .horaInicio(DEFAULT_HORA_INICIO)
            .horaFin(DEFAULT_HORA_FIN)
            .estado(DEFAULT_ESTADO);
        // Add required entity
        Mascota mascota;
        if (TestUtil.findAll(em, Mascota.class).isEmpty()) {
            mascota = MascotaResourceIT.createEntity(em);
            em.persist(mascota);
            em.flush();
        } else {
            mascota = TestUtil.findAll(em, Mascota.class).getFirst();
        }
        citaMedica.setMascota(mascota);
        // Add required entity
        Veterinario veterinario;
        if (TestUtil.findAll(em, Veterinario.class).isEmpty()) {
            veterinario = VeterinarioResourceIT.createEntity(em);
            em.persist(veterinario);
            em.flush();
        } else {
            veterinario = TestUtil.findAll(em, Veterinario.class).getFirst();
        }
        citaMedica.setVeterinario(veterinario);
        return citaMedica;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaMedica createUpdatedEntity(EntityManager em) {
        CitaMedica updatedCitaMedica = new CitaMedica()
            .fechaCita(UPDATED_FECHA_CITA)
            .motivoCita(UPDATED_MOTIVO_CITA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .estado(UPDATED_ESTADO);
        // Add required entity
        Mascota mascota;
        if (TestUtil.findAll(em, Mascota.class).isEmpty()) {
            mascota = MascotaResourceIT.createUpdatedEntity(em);
            em.persist(mascota);
            em.flush();
        } else {
            mascota = TestUtil.findAll(em, Mascota.class).getFirst();
        }
        updatedCitaMedica.setMascota(mascota);
        // Add required entity
        Veterinario veterinario;
        if (TestUtil.findAll(em, Veterinario.class).isEmpty()) {
            veterinario = VeterinarioResourceIT.createUpdatedEntity(em);
            em.persist(veterinario);
            em.flush();
        } else {
            veterinario = TestUtil.findAll(em, Veterinario.class).getFirst();
        }
        updatedCitaMedica.setVeterinario(veterinario);
        return updatedCitaMedica;
    }

    @BeforeEach
    void initTest() {
        citaMedica = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCitaMedica != null) {
            citaMedicaRepository.delete(insertedCitaMedica);
            insertedCitaMedica = null;
        }
    }

    @Test
    @Transactional
    void createCitaMedica() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);
        var returnedCitaMedicaDTO = om.readValue(
            restCitaMedicaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CitaMedicaDTO.class
        );

        // Validate the CitaMedica in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCitaMedica = citaMedicaMapper.toEntity(returnedCitaMedicaDTO);
        assertCitaMedicaUpdatableFieldsEquals(returnedCitaMedica, getPersistedCitaMedica(returnedCitaMedica));

        insertedCitaMedica = returnedCitaMedica;
    }

    @Test
    @Transactional
    void createCitaMedicaWithExistingId() throws Exception {
        // Create the CitaMedica with an existing ID
        citaMedica.setId(1L);
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setFechaCita(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMotivoCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setMotivoCita(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setHoraInicio(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraFinIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setHoraFin(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setEstado(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCitaMedicas() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(citaMedica.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaCita").value(hasItem(DEFAULT_FECHA_CITA.toString())))
            .andExpect(jsonPath("$.[*].motivoCita").value(hasItem(DEFAULT_MOTIVO_CITA)))
            .andExpect(jsonPath("$.[*].horaInicio").value(hasItem(DEFAULT_HORA_INICIO.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].horaFin").value(hasItem(DEFAULT_HORA_FIN.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaMedicasWithEagerRelationshipsIsEnabled() throws Exception {
        when(citaMedicaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(citaMedicaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaMedicasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(citaMedicaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(citaMedicaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get the citaMedica
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL_ID, citaMedica.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(citaMedica.getId().intValue()))
            .andExpect(jsonPath("$.fechaCita").value(DEFAULT_FECHA_CITA.toString()))
            .andExpect(jsonPath("$.motivoCita").value(DEFAULT_MOTIVO_CITA))
            .andExpect(jsonPath("$.horaInicio").value(DEFAULT_HORA_INICIO.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.horaFin").value(DEFAULT_HORA_FIN.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCitaMedica() throws Exception {
        // Get the citaMedica
        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica
        CitaMedica updatedCitaMedica = citaMedicaRepository.findById(citaMedica.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCitaMedica are not directly saved in db
        em.detach(updatedCitaMedica);
        updatedCitaMedica
            .fechaCita(UPDATED_FECHA_CITA)
            .motivoCita(UPDATED_MOTIVO_CITA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .estado(UPDATED_ESTADO);
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(updatedCitaMedica);

        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCitaMedicaToMatchAllProperties(updatedCitaMedica);
    }

    @Test
    @Transactional
    void putNonExistingCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCitaMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica using partial update
        CitaMedica partialUpdatedCitaMedica = new CitaMedica();
        partialUpdatedCitaMedica.setId(citaMedica.getId());

        partialUpdatedCitaMedica.fechaCita(UPDATED_FECHA_CITA).horaFin(UPDATED_HORA_FIN).estado(UPDATED_ESTADO);

        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaMedica))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaMedicaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCitaMedica, citaMedica),
            getPersistedCitaMedica(citaMedica)
        );
    }

    @Test
    @Transactional
    void fullUpdateCitaMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica using partial update
        CitaMedica partialUpdatedCitaMedica = new CitaMedica();
        partialUpdatedCitaMedica.setId(citaMedica.getId());

        partialUpdatedCitaMedica
            .fechaCita(UPDATED_FECHA_CITA)
            .motivoCita(UPDATED_MOTIVO_CITA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .estado(UPDATED_ESTADO);

        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaMedica))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaMedicaUpdatableFieldsEquals(partialUpdatedCitaMedica, getPersistedCitaMedica(partialUpdatedCitaMedica));
    }

    @Test
    @Transactional
    void patchNonExistingCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the citaMedica
        restCitaMedicaMockMvc
            .perform(delete(ENTITY_API_URL_ID, citaMedica.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return citaMedicaRepository.count();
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

    protected CitaMedica getPersistedCitaMedica(CitaMedica citaMedica) {
        return citaMedicaRepository.findById(citaMedica.getId()).orElseThrow();
    }

    protected void assertPersistedCitaMedicaToMatchAllProperties(CitaMedica expectedCitaMedica) {
        assertCitaMedicaAllPropertiesEquals(expectedCitaMedica, getPersistedCitaMedica(expectedCitaMedica));
    }

    protected void assertPersistedCitaMedicaToMatchUpdatableProperties(CitaMedica expectedCitaMedica) {
        assertCitaMedicaAllUpdatablePropertiesEquals(expectedCitaMedica, getPersistedCitaMedica(expectedCitaMedica));
    }
}
