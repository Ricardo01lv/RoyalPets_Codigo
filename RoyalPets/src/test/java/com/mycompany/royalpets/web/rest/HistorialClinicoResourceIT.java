package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.HistorialClinicoAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.HistorialClinico;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.repository.HistorialClinicoRepository;
import com.mycompany.royalpets.service.HistorialClinicoService;
import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
import com.mycompany.royalpets.service.mapper.HistorialClinicoMapper;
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
 * Integration tests for the {@link HistorialClinicoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HistorialClinicoResourceIT {

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1702067316053L);

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/historial-clinicos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HistorialClinicoRepository historialClinicoRepository;

    @Mock
    private HistorialClinicoRepository historialClinicoRepositoryMock;

    @Autowired
    private HistorialClinicoMapper historialClinicoMapper;

    @Mock
    private HistorialClinicoService historialClinicoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHistorialClinicoMockMvc;

    private HistorialClinico historialClinico;

    private HistorialClinico insertedHistorialClinico;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HistorialClinico createEntity(EntityManager em) {
        HistorialClinico historialClinico = new HistorialClinico()
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .observaciones(DEFAULT_OBSERVACIONES);
        // Add required entity
        Mascota mascota;
        if (TestUtil.findAll(em, Mascota.class).isEmpty()) {
            mascota = MascotaResourceIT.createEntity(em);
            em.persist(mascota);
            em.flush();
        } else {
            mascota = TestUtil.findAll(em, Mascota.class).getFirst();
        }
        historialClinico.setMascota(mascota);
        return historialClinico;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HistorialClinico createUpdatedEntity(EntityManager em) {
        HistorialClinico updatedHistorialClinico = new HistorialClinico()
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .observaciones(UPDATED_OBSERVACIONES);
        // Add required entity
        Mascota mascota;
        if (TestUtil.findAll(em, Mascota.class).isEmpty()) {
            mascota = MascotaResourceIT.createUpdatedEntity(em);
            em.persist(mascota);
            em.flush();
        } else {
            mascota = TestUtil.findAll(em, Mascota.class).getFirst();
        }
        updatedHistorialClinico.setMascota(mascota);
        return updatedHistorialClinico;
    }

    @BeforeEach
    void initTest() {
        historialClinico = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHistorialClinico != null) {
            historialClinicoRepository.delete(insertedHistorialClinico);
            insertedHistorialClinico = null;
        }
    }

    @Test
    @Transactional
    void createHistorialClinico() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);
        var returnedHistorialClinicoDTO = om.readValue(
            restHistorialClinicoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialClinicoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HistorialClinicoDTO.class
        );

        // Validate the HistorialClinico in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHistorialClinico = historialClinicoMapper.toEntity(returnedHistorialClinicoDTO);
        assertHistorialClinicoUpdatableFieldsEquals(returnedHistorialClinico, getPersistedHistorialClinico(returnedHistorialClinico));

        insertedHistorialClinico = returnedHistorialClinico;
    }

    @Test
    @Transactional
    void createHistorialClinicoWithExistingId() throws Exception {
        // Create the HistorialClinico with an existing ID
        historialClinico.setId(1L);
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHistorialClinicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialClinicoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaCreacionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        historialClinico.setFechaCreacion(null);

        // Create the HistorialClinico, which fails.
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        restHistorialClinicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialClinicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHistorialClinicos() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        // Get all the historialClinicoList
        restHistorialClinicoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(historialClinico.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialClinicosWithEagerRelationshipsIsEnabled() throws Exception {
        when(historialClinicoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHistorialClinicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(historialClinicoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialClinicosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(historialClinicoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHistorialClinicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(historialClinicoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHistorialClinico() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        // Get the historialClinico
        restHistorialClinicoMockMvc
            .perform(get(ENTITY_API_URL_ID, historialClinico.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(historialClinico.getId().intValue()))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES));
    }

    @Test
    @Transactional
    void getNonExistingHistorialClinico() throws Exception {
        // Get the historialClinico
        restHistorialClinicoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHistorialClinico() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialClinico
        HistorialClinico updatedHistorialClinico = historialClinicoRepository.findById(historialClinico.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHistorialClinico are not directly saved in db
        em.detach(updatedHistorialClinico);
        updatedHistorialClinico.fechaCreacion(UPDATED_FECHA_CREACION).observaciones(UPDATED_OBSERVACIONES);
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(updatedHistorialClinico);

        restHistorialClinicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, historialClinicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialClinicoDTO))
            )
            .andExpect(status().isOk());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHistorialClinicoToMatchAllProperties(updatedHistorialClinico);
    }

    @Test
    @Transactional
    void putNonExistingHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, historialClinicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialClinicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialClinicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialClinicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHistorialClinicoWithPatch() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialClinico using partial update
        HistorialClinico partialUpdatedHistorialClinico = new HistorialClinico();
        partialUpdatedHistorialClinico.setId(historialClinico.getId());

        partialUpdatedHistorialClinico.observaciones(UPDATED_OBSERVACIONES);

        restHistorialClinicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorialClinico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorialClinico))
            )
            .andExpect(status().isOk());

        // Validate the HistorialClinico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialClinicoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHistorialClinico, historialClinico),
            getPersistedHistorialClinico(historialClinico)
        );
    }

    @Test
    @Transactional
    void fullUpdateHistorialClinicoWithPatch() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialClinico using partial update
        HistorialClinico partialUpdatedHistorialClinico = new HistorialClinico();
        partialUpdatedHistorialClinico.setId(historialClinico.getId());

        partialUpdatedHistorialClinico.fechaCreacion(UPDATED_FECHA_CREACION).observaciones(UPDATED_OBSERVACIONES);

        restHistorialClinicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorialClinico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorialClinico))
            )
            .andExpect(status().isOk());

        // Validate the HistorialClinico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialClinicoUpdatableFieldsEquals(
            partialUpdatedHistorialClinico,
            getPersistedHistorialClinico(partialUpdatedHistorialClinico)
        );
    }

    @Test
    @Transactional
    void patchNonExistingHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, historialClinicoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historialClinicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historialClinicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHistorialClinico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialClinico.setId(longCount.incrementAndGet());

        // Create the HistorialClinico
        HistorialClinicoDTO historialClinicoDTO = historialClinicoMapper.toDto(historialClinico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialClinicoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(historialClinicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HistorialClinico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHistorialClinico() throws Exception {
        // Initialize the database
        insertedHistorialClinico = historialClinicoRepository.saveAndFlush(historialClinico);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the historialClinico
        restHistorialClinicoMockMvc
            .perform(delete(ENTITY_API_URL_ID, historialClinico.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return historialClinicoRepository.count();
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

    protected HistorialClinico getPersistedHistorialClinico(HistorialClinico historialClinico) {
        return historialClinicoRepository.findById(historialClinico.getId()).orElseThrow();
    }

    protected void assertPersistedHistorialClinicoToMatchAllProperties(HistorialClinico expectedHistorialClinico) {
        assertHistorialClinicoAllPropertiesEquals(expectedHistorialClinico, getPersistedHistorialClinico(expectedHistorialClinico));
    }

    protected void assertPersistedHistorialClinicoToMatchUpdatableProperties(HistorialClinico expectedHistorialClinico) {
        assertHistorialClinicoAllUpdatablePropertiesEquals(
            expectedHistorialClinico,
            getPersistedHistorialClinico(expectedHistorialClinico)
        );
    }
}
