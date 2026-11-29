package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.TratamientoAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.Consulta;
import com.mycompany.royalpets.domain.Tratamiento;
import com.mycompany.royalpets.repository.TratamientoRepository;
import com.mycompany.royalpets.service.TratamientoService;
import com.mycompany.royalpets.service.dto.TratamientoDTO;
import com.mycompany.royalpets.service.mapper.TratamientoMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link TratamientoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TratamientoResourceIT {

    private static final String DEFAULT_MEDICINA = "AAAAAAAAAA";
    private static final String UPDATED_MEDICINA = "BBBBBBBBBB";

    private static final String DEFAULT_INDICACIONES = "AAAAAAAAAA";
    private static final String UPDATED_INDICACIONES = "BBBBBBBBBB";

    private static final String DEFAULT_DURACION = "AAAAAAAAAA";
    private static final String UPDATED_DURACION = "BBBBBBBBBB";

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/tratamientos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TratamientoRepository tratamientoRepository;

    @Mock
    private TratamientoRepository tratamientoRepositoryMock;

    @Autowired
    private TratamientoMapper tratamientoMapper;

    @Mock
    private TratamientoService tratamientoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTratamientoMockMvc;

    private Tratamiento tratamiento;

    private Tratamiento insertedTratamiento;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tratamiento createEntity(EntityManager em) {
        Tratamiento tratamiento = new Tratamiento()
            .medicina(DEFAULT_MEDICINA)
            .indicaciones(DEFAULT_INDICACIONES)
            .duracion(DEFAULT_DURACION)
            .observaciones(DEFAULT_OBSERVACIONES);
        // Add required entity
        Consulta consulta;
        if (TestUtil.findAll(em, Consulta.class).isEmpty()) {
            consulta = ConsultaResourceIT.createEntity(em);
            em.persist(consulta);
            em.flush();
        } else {
            consulta = TestUtil.findAll(em, Consulta.class).getFirst();
        }
        tratamiento.setConsulta(consulta);
        return tratamiento;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tratamiento createUpdatedEntity(EntityManager em) {
        Tratamiento updatedTratamiento = new Tratamiento()
            .medicina(UPDATED_MEDICINA)
            .indicaciones(UPDATED_INDICACIONES)
            .duracion(UPDATED_DURACION)
            .observaciones(UPDATED_OBSERVACIONES);
        // Add required entity
        Consulta consulta;
        if (TestUtil.findAll(em, Consulta.class).isEmpty()) {
            consulta = ConsultaResourceIT.createUpdatedEntity(em);
            em.persist(consulta);
            em.flush();
        } else {
            consulta = TestUtil.findAll(em, Consulta.class).getFirst();
        }
        updatedTratamiento.setConsulta(consulta);
        return updatedTratamiento;
    }

    @BeforeEach
    void initTest() {
        tratamiento = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTratamiento != null) {
            tratamientoRepository.delete(insertedTratamiento);
            insertedTratamiento = null;
        }
    }

    @Test
    @Transactional
    void createTratamiento() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);
        var returnedTratamientoDTO = om.readValue(
            restTratamientoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TratamientoDTO.class
        );

        // Validate the Tratamiento in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTratamiento = tratamientoMapper.toEntity(returnedTratamientoDTO);
        assertTratamientoUpdatableFieldsEquals(returnedTratamiento, getPersistedTratamiento(returnedTratamiento));

        insertedTratamiento = returnedTratamiento;
    }

    @Test
    @Transactional
    void createTratamientoWithExistingId() throws Exception {
        // Create the Tratamiento with an existing ID
        tratamiento.setId(1L);
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTratamientoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMedicinaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tratamiento.setMedicina(null);

        // Create the Tratamiento, which fails.
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        restTratamientoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIndicacionesIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tratamiento.setIndicaciones(null);

        // Create the Tratamiento, which fails.
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        restTratamientoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tratamiento.setDuracion(null);

        // Create the Tratamiento, which fails.
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        restTratamientoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTratamientos() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        // Get all the tratamientoList
        restTratamientoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tratamiento.getId().intValue())))
            .andExpect(jsonPath("$.[*].medicina").value(hasItem(DEFAULT_MEDICINA)))
            .andExpect(jsonPath("$.[*].indicaciones").value(hasItem(DEFAULT_INDICACIONES)))
            .andExpect(jsonPath("$.[*].duracion").value(hasItem(DEFAULT_DURACION)))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTratamientosWithEagerRelationshipsIsEnabled() throws Exception {
        when(tratamientoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTratamientoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tratamientoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTratamientosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tratamientoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTratamientoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tratamientoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTratamiento() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        // Get the tratamiento
        restTratamientoMockMvc
            .perform(get(ENTITY_API_URL_ID, tratamiento.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tratamiento.getId().intValue()))
            .andExpect(jsonPath("$.medicina").value(DEFAULT_MEDICINA))
            .andExpect(jsonPath("$.indicaciones").value(DEFAULT_INDICACIONES))
            .andExpect(jsonPath("$.duracion").value(DEFAULT_DURACION))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES));
    }

    @Test
    @Transactional
    void getNonExistingTratamiento() throws Exception {
        // Get the tratamiento
        restTratamientoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTratamiento() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tratamiento
        Tratamiento updatedTratamiento = tratamientoRepository.findById(tratamiento.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTratamiento are not directly saved in db
        em.detach(updatedTratamiento);
        updatedTratamiento
            .medicina(UPDATED_MEDICINA)
            .indicaciones(UPDATED_INDICACIONES)
            .duracion(UPDATED_DURACION)
            .observaciones(UPDATED_OBSERVACIONES);
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(updatedTratamiento);

        restTratamientoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tratamientoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tratamientoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTratamientoToMatchAllProperties(updatedTratamiento);
    }

    @Test
    @Transactional
    void putNonExistingTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tratamientoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tratamientoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tratamientoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTratamientoWithPatch() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tratamiento using partial update
        Tratamiento partialUpdatedTratamiento = new Tratamiento();
        partialUpdatedTratamiento.setId(tratamiento.getId());

        partialUpdatedTratamiento
            .medicina(UPDATED_MEDICINA)
            .indicaciones(UPDATED_INDICACIONES)
            .duracion(UPDATED_DURACION)
            .observaciones(UPDATED_OBSERVACIONES);

        restTratamientoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTratamiento.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTratamiento))
            )
            .andExpect(status().isOk());

        // Validate the Tratamiento in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTratamientoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTratamiento, tratamiento),
            getPersistedTratamiento(tratamiento)
        );
    }

    @Test
    @Transactional
    void fullUpdateTratamientoWithPatch() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tratamiento using partial update
        Tratamiento partialUpdatedTratamiento = new Tratamiento();
        partialUpdatedTratamiento.setId(tratamiento.getId());

        partialUpdatedTratamiento
            .medicina(UPDATED_MEDICINA)
            .indicaciones(UPDATED_INDICACIONES)
            .duracion(UPDATED_DURACION)
            .observaciones(UPDATED_OBSERVACIONES);

        restTratamientoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTratamiento.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTratamiento))
            )
            .andExpect(status().isOk());

        // Validate the Tratamiento in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTratamientoUpdatableFieldsEquals(partialUpdatedTratamiento, getPersistedTratamiento(partialUpdatedTratamiento));
    }

    @Test
    @Transactional
    void patchNonExistingTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tratamientoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tratamientoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tratamientoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTratamiento() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tratamiento.setId(longCount.incrementAndGet());

        // Create the Tratamiento
        TratamientoDTO tratamientoDTO = tratamientoMapper.toDto(tratamiento);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTratamientoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tratamientoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tratamiento in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTratamiento() throws Exception {
        // Initialize the database
        insertedTratamiento = tratamientoRepository.saveAndFlush(tratamiento);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tratamiento
        restTratamientoMockMvc
            .perform(delete(ENTITY_API_URL_ID, tratamiento.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tratamientoRepository.count();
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

    protected Tratamiento getPersistedTratamiento(Tratamiento tratamiento) {
        return tratamientoRepository.findById(tratamiento.getId()).orElseThrow();
    }

    protected void assertPersistedTratamientoToMatchAllProperties(Tratamiento expectedTratamiento) {
        assertTratamientoAllPropertiesEquals(expectedTratamiento, getPersistedTratamiento(expectedTratamiento));
    }

    protected void assertPersistedTratamientoToMatchUpdatableProperties(Tratamiento expectedTratamiento) {
        assertTratamientoAllUpdatablePropertiesEquals(expectedTratamiento, getPersistedTratamiento(expectedTratamiento));
    }
}
