package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.ServicioMascotaAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.CitaServicio;
import com.mycompany.royalpets.domain.Servicio;
import com.mycompany.royalpets.domain.ServicioMascota;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import com.mycompany.royalpets.repository.ServicioMascotaRepository;
import com.mycompany.royalpets.service.ServicioMascotaService;
import com.mycompany.royalpets.service.dto.ServicioMascotaDTO;
import com.mycompany.royalpets.service.mapper.ServicioMascotaMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link ServicioMascotaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ServicioMascotaResourceIT {

    private static final Instant DEFAULT_FECHA_SERVICIO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_SERVICIO = Instant.ofEpochMilli(1702067316053L);

    private static final EstadoAgenda DEFAULT_ESTADO = EstadoAgenda.PROGRAMADA;
    private static final EstadoAgenda UPDATED_ESTADO = EstadoAgenda.ATENDIDA;

    private static final String ENTITY_API_URL = "/api/servicio-mascotas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ServicioMascotaRepository servicioMascotaRepository;

    @Mock
    private ServicioMascotaRepository servicioMascotaRepositoryMock;

    @Autowired
    private ServicioMascotaMapper servicioMascotaMapper;

    @Mock
    private ServicioMascotaService servicioMascotaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restServicioMascotaMockMvc;

    private ServicioMascota servicioMascota;

    private ServicioMascota insertedServicioMascota;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ServicioMascota createEntity(EntityManager em) {
        ServicioMascota servicioMascota = new ServicioMascota().fechaServicio(DEFAULT_FECHA_SERVICIO).estado(DEFAULT_ESTADO);
        // Add required entity
        Servicio servicio;
        if (TestUtil.findAll(em, Servicio.class).isEmpty()) {
            servicio = ServicioResourceIT.createEntity();
            em.persist(servicio);
            em.flush();
        } else {
            servicio = TestUtil.findAll(em, Servicio.class).getFirst();
        }
        servicioMascota.setServicio(servicio);
        // Add required entity
        CitaServicio citaServicio;
        if (TestUtil.findAll(em, CitaServicio.class).isEmpty()) {
            citaServicio = CitaServicioResourceIT.createEntity(em);
            em.persist(citaServicio);
            em.flush();
        } else {
            citaServicio = TestUtil.findAll(em, CitaServicio.class).getFirst();
        }
        servicioMascota.setCitaServicio(citaServicio);
        return servicioMascota;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ServicioMascota createUpdatedEntity(EntityManager em) {
        ServicioMascota updatedServicioMascota = new ServicioMascota().fechaServicio(UPDATED_FECHA_SERVICIO).estado(UPDATED_ESTADO);
        // Add required entity
        Servicio servicio;
        if (TestUtil.findAll(em, Servicio.class).isEmpty()) {
            servicio = ServicioResourceIT.createUpdatedEntity();
            em.persist(servicio);
            em.flush();
        } else {
            servicio = TestUtil.findAll(em, Servicio.class).getFirst();
        }
        updatedServicioMascota.setServicio(servicio);
        // Add required entity
        CitaServicio citaServicio;
        if (TestUtil.findAll(em, CitaServicio.class).isEmpty()) {
            citaServicio = CitaServicioResourceIT.createUpdatedEntity(em);
            em.persist(citaServicio);
            em.flush();
        } else {
            citaServicio = TestUtil.findAll(em, CitaServicio.class).getFirst();
        }
        updatedServicioMascota.setCitaServicio(citaServicio);
        return updatedServicioMascota;
    }

    @BeforeEach
    void initTest() {
        servicioMascota = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedServicioMascota != null) {
            servicioMascotaRepository.delete(insertedServicioMascota);
            insertedServicioMascota = null;
        }
    }

    @Test
    @Transactional
    void createServicioMascota() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);
        var returnedServicioMascotaDTO = om.readValue(
            restServicioMascotaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(servicioMascotaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ServicioMascotaDTO.class
        );

        // Validate the ServicioMascota in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedServicioMascota = servicioMascotaMapper.toEntity(returnedServicioMascotaDTO);
        assertServicioMascotaUpdatableFieldsEquals(returnedServicioMascota, getPersistedServicioMascota(returnedServicioMascota));

        insertedServicioMascota = returnedServicioMascota;
    }

    @Test
    @Transactional
    void createServicioMascotaWithExistingId() throws Exception {
        // Create the ServicioMascota with an existing ID
        servicioMascota.setId(1L);
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restServicioMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(servicioMascotaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaServicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        servicioMascota.setFechaServicio(null);

        // Create the ServicioMascota, which fails.
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        restServicioMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(servicioMascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        servicioMascota.setEstado(null);

        // Create the ServicioMascota, which fails.
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        restServicioMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(servicioMascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllServicioMascotas() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        // Get all the servicioMascotaList
        restServicioMascotaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(servicioMascota.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaServicio").value(hasItem(DEFAULT_FECHA_SERVICIO.toString())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllServicioMascotasWithEagerRelationshipsIsEnabled() throws Exception {
        when(servicioMascotaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restServicioMascotaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(servicioMascotaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllServicioMascotasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(servicioMascotaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restServicioMascotaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(servicioMascotaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getServicioMascota() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        // Get the servicioMascota
        restServicioMascotaMockMvc
            .perform(get(ENTITY_API_URL_ID, servicioMascota.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(servicioMascota.getId().intValue()))
            .andExpect(jsonPath("$.fechaServicio").value(DEFAULT_FECHA_SERVICIO.toString()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingServicioMascota() throws Exception {
        // Get the servicioMascota
        restServicioMascotaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingServicioMascota() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the servicioMascota
        ServicioMascota updatedServicioMascota = servicioMascotaRepository.findById(servicioMascota.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedServicioMascota are not directly saved in db
        em.detach(updatedServicioMascota);
        updatedServicioMascota.fechaServicio(UPDATED_FECHA_SERVICIO).estado(UPDATED_ESTADO);
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(updatedServicioMascota);

        restServicioMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, servicioMascotaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(servicioMascotaDTO))
            )
            .andExpect(status().isOk());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedServicioMascotaToMatchAllProperties(updatedServicioMascota);
    }

    @Test
    @Transactional
    void putNonExistingServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, servicioMascotaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(servicioMascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(servicioMascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(servicioMascotaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateServicioMascotaWithPatch() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the servicioMascota using partial update
        ServicioMascota partialUpdatedServicioMascota = new ServicioMascota();
        partialUpdatedServicioMascota.setId(servicioMascota.getId());

        partialUpdatedServicioMascota.fechaServicio(UPDATED_FECHA_SERVICIO).estado(UPDATED_ESTADO);

        restServicioMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedServicioMascota.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedServicioMascota))
            )
            .andExpect(status().isOk());

        // Validate the ServicioMascota in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertServicioMascotaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedServicioMascota, servicioMascota),
            getPersistedServicioMascota(servicioMascota)
        );
    }

    @Test
    @Transactional
    void fullUpdateServicioMascotaWithPatch() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the servicioMascota using partial update
        ServicioMascota partialUpdatedServicioMascota = new ServicioMascota();
        partialUpdatedServicioMascota.setId(servicioMascota.getId());

        partialUpdatedServicioMascota.fechaServicio(UPDATED_FECHA_SERVICIO).estado(UPDATED_ESTADO);

        restServicioMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedServicioMascota.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedServicioMascota))
            )
            .andExpect(status().isOk());

        // Validate the ServicioMascota in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertServicioMascotaUpdatableFieldsEquals(
            partialUpdatedServicioMascota,
            getPersistedServicioMascota(partialUpdatedServicioMascota)
        );
    }

    @Test
    @Transactional
    void patchNonExistingServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, servicioMascotaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(servicioMascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(servicioMascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamServicioMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        servicioMascota.setId(longCount.incrementAndGet());

        // Create the ServicioMascota
        ServicioMascotaDTO servicioMascotaDTO = servicioMascotaMapper.toDto(servicioMascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restServicioMascotaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(servicioMascotaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ServicioMascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteServicioMascota() throws Exception {
        // Initialize the database
        insertedServicioMascota = servicioMascotaRepository.saveAndFlush(servicioMascota);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the servicioMascota
        restServicioMascotaMockMvc
            .perform(delete(ENTITY_API_URL_ID, servicioMascota.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return servicioMascotaRepository.count();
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

    protected ServicioMascota getPersistedServicioMascota(ServicioMascota servicioMascota) {
        return servicioMascotaRepository.findById(servicioMascota.getId()).orElseThrow();
    }

    protected void assertPersistedServicioMascotaToMatchAllProperties(ServicioMascota expectedServicioMascota) {
        assertServicioMascotaAllPropertiesEquals(expectedServicioMascota, getPersistedServicioMascota(expectedServicioMascota));
    }

    protected void assertPersistedServicioMascotaToMatchUpdatableProperties(ServicioMascota expectedServicioMascota) {
        assertServicioMascotaAllUpdatablePropertiesEquals(expectedServicioMascota, getPersistedServicioMascota(expectedServicioMascota));
    }
}
