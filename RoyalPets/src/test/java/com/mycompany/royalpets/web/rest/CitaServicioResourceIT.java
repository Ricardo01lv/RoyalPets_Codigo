package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.CitaServicioAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.CitaServicio;
import com.mycompany.royalpets.domain.Empleado;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import com.mycompany.royalpets.repository.CitaServicioRepository;
import com.mycompany.royalpets.service.CitaServicioService;
import com.mycompany.royalpets.service.dto.CitaServicioDTO;
import com.mycompany.royalpets.service.mapper.CitaServicioMapper;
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
 * Integration tests for the {@link CitaServicioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CitaServicioResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_FECHA_CITA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_CITA = LocalDate.parse("2023-12-08");

    private static final LocalTime DEFAULT_HORA_CITA = LocalTime.NOON;
    private static final LocalTime UPDATED_HORA_CITA = LocalTime.MAX.withNano(0);

    private static final EstadoAgenda DEFAULT_ESTADO = EstadoAgenda.PROGRAMADA;
    private static final EstadoAgenda UPDATED_ESTADO = EstadoAgenda.ATENDIDA;

    private static final String ENTITY_API_URL = "/api/cita-servicios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CitaServicioRepository citaServicioRepository;

    @Mock
    private CitaServicioRepository citaServicioRepositoryMock;

    @Autowired
    private CitaServicioMapper citaServicioMapper;

    @Mock
    private CitaServicioService citaServicioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCitaServicioMockMvc;

    private CitaServicio citaServicio;

    private CitaServicio insertedCitaServicio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaServicio createEntity(EntityManager em) {
        CitaServicio citaServicio = new CitaServicio().fechaCita(DEFAULT_FECHA_CITA).horaCita(DEFAULT_HORA_CITA).estado(DEFAULT_ESTADO);
        // Add required entity
        Mascota mascota;
        if (TestUtil.findAll(em, Mascota.class).isEmpty()) {
            mascota = MascotaResourceIT.createEntity(em);
            em.persist(mascota);
            em.flush();
        } else {
            mascota = TestUtil.findAll(em, Mascota.class).getFirst();
        }
        citaServicio.setMascota(mascota);
        // Add required entity
        Empleado empleado;
        if (TestUtil.findAll(em, Empleado.class).isEmpty()) {
            empleado = EmpleadoResourceIT.createEntity(em);
            em.persist(empleado);
            em.flush();
        } else {
            empleado = TestUtil.findAll(em, Empleado.class).getFirst();
        }
        citaServicio.setEmpleado(empleado);
        return citaServicio;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaServicio createUpdatedEntity(EntityManager em) {
        CitaServicio updatedCitaServicio = new CitaServicio()
            .fechaCita(UPDATED_FECHA_CITA)
            .horaCita(UPDATED_HORA_CITA)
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
        updatedCitaServicio.setMascota(mascota);
        // Add required entity
        Empleado empleado;
        if (TestUtil.findAll(em, Empleado.class).isEmpty()) {
            empleado = EmpleadoResourceIT.createUpdatedEntity(em);
            em.persist(empleado);
            em.flush();
        } else {
            empleado = TestUtil.findAll(em, Empleado.class).getFirst();
        }
        updatedCitaServicio.setEmpleado(empleado);
        return updatedCitaServicio;
    }

    @BeforeEach
    void initTest() {
        citaServicio = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCitaServicio != null) {
            citaServicioRepository.delete(insertedCitaServicio);
            insertedCitaServicio = null;
        }
    }

    @Test
    @Transactional
    void createCitaServicio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);
        var returnedCitaServicioDTO = om.readValue(
            restCitaServicioMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CitaServicioDTO.class
        );

        // Validate the CitaServicio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCitaServicio = citaServicioMapper.toEntity(returnedCitaServicioDTO);
        assertCitaServicioUpdatableFieldsEquals(returnedCitaServicio, getPersistedCitaServicio(returnedCitaServicio));

        insertedCitaServicio = returnedCitaServicio;
    }

    @Test
    @Transactional
    void createCitaServicioWithExistingId() throws Exception {
        // Create the CitaServicio with an existing ID
        citaServicio.setId(1L);
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCitaServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaServicio.setFechaCita(null);

        // Create the CitaServicio, which fails.
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        restCitaServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaServicio.setHoraCita(null);

        // Create the CitaServicio, which fails.
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        restCitaServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaServicio.setEstado(null);

        // Create the CitaServicio, which fails.
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        restCitaServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCitaServicios() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        // Get all the citaServicioList
        restCitaServicioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(citaServicio.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaCita").value(hasItem(DEFAULT_FECHA_CITA.toString())))
            .andExpect(jsonPath("$.[*].horaCita").value(hasItem(DEFAULT_HORA_CITA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaServiciosWithEagerRelationshipsIsEnabled() throws Exception {
        when(citaServicioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaServicioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(citaServicioServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaServiciosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(citaServicioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaServicioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(citaServicioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCitaServicio() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        // Get the citaServicio
        restCitaServicioMockMvc
            .perform(get(ENTITY_API_URL_ID, citaServicio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(citaServicio.getId().intValue()))
            .andExpect(jsonPath("$.fechaCita").value(DEFAULT_FECHA_CITA.toString()))
            .andExpect(jsonPath("$.horaCita").value(DEFAULT_HORA_CITA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCitaServicio() throws Exception {
        // Get the citaServicio
        restCitaServicioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCitaServicio() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaServicio
        CitaServicio updatedCitaServicio = citaServicioRepository.findById(citaServicio.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCitaServicio are not directly saved in db
        em.detach(updatedCitaServicio);
        updatedCitaServicio.fechaCita(UPDATED_FECHA_CITA).horaCita(UPDATED_HORA_CITA).estado(UPDATED_ESTADO);
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(updatedCitaServicio);

        restCitaServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaServicioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaServicioDTO))
            )
            .andExpect(status().isOk());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCitaServicioToMatchAllProperties(updatedCitaServicio);
    }

    @Test
    @Transactional
    void putNonExistingCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaServicioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCitaServicioWithPatch() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaServicio using partial update
        CitaServicio partialUpdatedCitaServicio = new CitaServicio();
        partialUpdatedCitaServicio.setId(citaServicio.getId());

        partialUpdatedCitaServicio.fechaCita(UPDATED_FECHA_CITA).horaCita(UPDATED_HORA_CITA);

        restCitaServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaServicio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaServicio))
            )
            .andExpect(status().isOk());

        // Validate the CitaServicio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaServicioUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCitaServicio, citaServicio),
            getPersistedCitaServicio(citaServicio)
        );
    }

    @Test
    @Transactional
    void fullUpdateCitaServicioWithPatch() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaServicio using partial update
        CitaServicio partialUpdatedCitaServicio = new CitaServicio();
        partialUpdatedCitaServicio.setId(citaServicio.getId());

        partialUpdatedCitaServicio.fechaCita(UPDATED_FECHA_CITA).horaCita(UPDATED_HORA_CITA).estado(UPDATED_ESTADO);

        restCitaServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaServicio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaServicio))
            )
            .andExpect(status().isOk());

        // Validate the CitaServicio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaServicioUpdatableFieldsEquals(partialUpdatedCitaServicio, getPersistedCitaServicio(partialUpdatedCitaServicio));
    }

    @Test
    @Transactional
    void patchNonExistingCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, citaServicioDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCitaServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaServicio.setId(longCount.incrementAndGet());

        // Create the CitaServicio
        CitaServicioDTO citaServicioDTO = citaServicioMapper.toDto(citaServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaServicioMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(citaServicioDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCitaServicio() throws Exception {
        // Initialize the database
        insertedCitaServicio = citaServicioRepository.saveAndFlush(citaServicio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the citaServicio
        restCitaServicioMockMvc
            .perform(delete(ENTITY_API_URL_ID, citaServicio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return citaServicioRepository.count();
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

    protected CitaServicio getPersistedCitaServicio(CitaServicio citaServicio) {
        return citaServicioRepository.findById(citaServicio.getId()).orElseThrow();
    }

    protected void assertPersistedCitaServicioToMatchAllProperties(CitaServicio expectedCitaServicio) {
        assertCitaServicioAllPropertiesEquals(expectedCitaServicio, getPersistedCitaServicio(expectedCitaServicio));
    }

    protected void assertPersistedCitaServicioToMatchUpdatableProperties(CitaServicio expectedCitaServicio) {
        assertCitaServicioAllUpdatablePropertiesEquals(expectedCitaServicio, getPersistedCitaServicio(expectedCitaServicio));
    }
}
