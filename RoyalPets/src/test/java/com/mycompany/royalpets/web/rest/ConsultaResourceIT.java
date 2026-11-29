package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.ConsultaAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.CitaMedica;
import com.mycompany.royalpets.domain.Consulta;
import com.mycompany.royalpets.domain.HistorialClinico;
import com.mycompany.royalpets.repository.ConsultaRepository;
import com.mycompany.royalpets.service.ConsultaService;
import com.mycompany.royalpets.service.dto.ConsultaDTO;
import com.mycompany.royalpets.service.mapper.ConsultaMapper;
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
 * Integration tests for the {@link ConsultaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ConsultaResourceIT {

    private static final String DEFAULT_SINTOMAS = "AAAAAAAAAA";
    private static final String UPDATED_SINTOMAS = "BBBBBBBBBB";

    private static final String DEFAULT_DIAGNOSTICO = "AAAAAAAAAA";
    private static final String UPDATED_DIAGNOSTICO = "BBBBBBBBBB";

    private static final String DEFAULT_NOTAS = "AAAAAAAAAA";
    private static final String UPDATED_NOTAS = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CONSULTA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CONSULTA = Instant.ofEpochMilli(1702067316053L);

    private static final String ENTITY_API_URL = "/api/consultas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ConsultaRepository consultaRepository;

    @Mock
    private ConsultaRepository consultaRepositoryMock;

    @Autowired
    private ConsultaMapper consultaMapper;

    @Mock
    private ConsultaService consultaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restConsultaMockMvc;

    private Consulta consulta;

    private Consulta insertedConsulta;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Consulta createEntity(EntityManager em) {
        Consulta consulta = new Consulta()
            .sintomas(DEFAULT_SINTOMAS)
            .diagnostico(DEFAULT_DIAGNOSTICO)
            .notas(DEFAULT_NOTAS)
            .fechaConsulta(DEFAULT_FECHA_CONSULTA);
        // Add required entity
        CitaMedica citaMedica;
        if (TestUtil.findAll(em, CitaMedica.class).isEmpty()) {
            citaMedica = CitaMedicaResourceIT.createEntity(em);
            em.persist(citaMedica);
            em.flush();
        } else {
            citaMedica = TestUtil.findAll(em, CitaMedica.class).getFirst();
        }
        consulta.setCitaMedica(citaMedica);
        // Add required entity
        HistorialClinico historialClinico;
        if (TestUtil.findAll(em, HistorialClinico.class).isEmpty()) {
            historialClinico = HistorialClinicoResourceIT.createEntity(em);
            em.persist(historialClinico);
            em.flush();
        } else {
            historialClinico = TestUtil.findAll(em, HistorialClinico.class).getFirst();
        }
        consulta.setHistorialClinico(historialClinico);
        return consulta;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Consulta createUpdatedEntity(EntityManager em) {
        Consulta updatedConsulta = new Consulta()
            .sintomas(UPDATED_SINTOMAS)
            .diagnostico(UPDATED_DIAGNOSTICO)
            .notas(UPDATED_NOTAS)
            .fechaConsulta(UPDATED_FECHA_CONSULTA);
        // Add required entity
        CitaMedica citaMedica;
        if (TestUtil.findAll(em, CitaMedica.class).isEmpty()) {
            citaMedica = CitaMedicaResourceIT.createUpdatedEntity(em);
            em.persist(citaMedica);
            em.flush();
        } else {
            citaMedica = TestUtil.findAll(em, CitaMedica.class).getFirst();
        }
        updatedConsulta.setCitaMedica(citaMedica);
        // Add required entity
        HistorialClinico historialClinico;
        if (TestUtil.findAll(em, HistorialClinico.class).isEmpty()) {
            historialClinico = HistorialClinicoResourceIT.createUpdatedEntity(em);
            em.persist(historialClinico);
            em.flush();
        } else {
            historialClinico = TestUtil.findAll(em, HistorialClinico.class).getFirst();
        }
        updatedConsulta.setHistorialClinico(historialClinico);
        return updatedConsulta;
    }

    @BeforeEach
    void initTest() {
        consulta = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedConsulta != null) {
            consultaRepository.delete(insertedConsulta);
            insertedConsulta = null;
        }
    }

    @Test
    @Transactional
    void createConsulta() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);
        var returnedConsultaDTO = om.readValue(
            restConsultaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ConsultaDTO.class
        );

        // Validate the Consulta in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedConsulta = consultaMapper.toEntity(returnedConsultaDTO);
        assertConsultaUpdatableFieldsEquals(returnedConsulta, getPersistedConsulta(returnedConsulta));

        insertedConsulta = returnedConsulta;
    }

    @Test
    @Transactional
    void createConsultaWithExistingId() throws Exception {
        // Create the Consulta with an existing ID
        consulta.setId(1L);
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restConsultaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSintomasIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        consulta.setSintomas(null);

        // Create the Consulta, which fails.
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        restConsultaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDiagnosticoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        consulta.setDiagnostico(null);

        // Create the Consulta, which fails.
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        restConsultaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNotasIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        consulta.setNotas(null);

        // Create the Consulta, which fails.
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        restConsultaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaConsultaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        consulta.setFechaConsulta(null);

        // Create the Consulta, which fails.
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        restConsultaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllConsultas() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        // Get all the consultaList
        restConsultaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(consulta.getId().intValue())))
            .andExpect(jsonPath("$.[*].sintomas").value(hasItem(DEFAULT_SINTOMAS)))
            .andExpect(jsonPath("$.[*].diagnostico").value(hasItem(DEFAULT_DIAGNOSTICO)))
            .andExpect(jsonPath("$.[*].notas").value(hasItem(DEFAULT_NOTAS)))
            .andExpect(jsonPath("$.[*].fechaConsulta").value(hasItem(DEFAULT_FECHA_CONSULTA.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllConsultasWithEagerRelationshipsIsEnabled() throws Exception {
        when(consultaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restConsultaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(consultaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllConsultasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(consultaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restConsultaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(consultaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getConsulta() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        // Get the consulta
        restConsultaMockMvc
            .perform(get(ENTITY_API_URL_ID, consulta.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(consulta.getId().intValue()))
            .andExpect(jsonPath("$.sintomas").value(DEFAULT_SINTOMAS))
            .andExpect(jsonPath("$.diagnostico").value(DEFAULT_DIAGNOSTICO))
            .andExpect(jsonPath("$.notas").value(DEFAULT_NOTAS))
            .andExpect(jsonPath("$.fechaConsulta").value(DEFAULT_FECHA_CONSULTA.toString()));
    }

    @Test
    @Transactional
    void getNonExistingConsulta() throws Exception {
        // Get the consulta
        restConsultaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingConsulta() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consulta
        Consulta updatedConsulta = consultaRepository.findById(consulta.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedConsulta are not directly saved in db
        em.detach(updatedConsulta);
        updatedConsulta
            .sintomas(UPDATED_SINTOMAS)
            .diagnostico(UPDATED_DIAGNOSTICO)
            .notas(UPDATED_NOTAS)
            .fechaConsulta(UPDATED_FECHA_CONSULTA);
        ConsultaDTO consultaDTO = consultaMapper.toDto(updatedConsulta);

        restConsultaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, consultaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(consultaDTO))
            )
            .andExpect(status().isOk());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedConsultaToMatchAllProperties(updatedConsulta);
    }

    @Test
    @Transactional
    void putNonExistingConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, consultaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(consultaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(consultaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateConsultaWithPatch() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consulta using partial update
        Consulta partialUpdatedConsulta = new Consulta();
        partialUpdatedConsulta.setId(consulta.getId());

        partialUpdatedConsulta.sintomas(UPDATED_SINTOMAS);

        restConsultaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConsulta.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConsulta))
            )
            .andExpect(status().isOk());

        // Validate the Consulta in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConsultaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedConsulta, consulta), getPersistedConsulta(consulta));
    }

    @Test
    @Transactional
    void fullUpdateConsultaWithPatch() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the consulta using partial update
        Consulta partialUpdatedConsulta = new Consulta();
        partialUpdatedConsulta.setId(consulta.getId());

        partialUpdatedConsulta
            .sintomas(UPDATED_SINTOMAS)
            .diagnostico(UPDATED_DIAGNOSTICO)
            .notas(UPDATED_NOTAS)
            .fechaConsulta(UPDATED_FECHA_CONSULTA);

        restConsultaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConsulta.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConsulta))
            )
            .andExpect(status().isOk());

        // Validate the Consulta in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConsultaUpdatableFieldsEquals(partialUpdatedConsulta, getPersistedConsulta(partialUpdatedConsulta));
    }

    @Test
    @Transactional
    void patchNonExistingConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, consultaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(consultaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(consultaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamConsulta() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        consulta.setId(longCount.incrementAndGet());

        // Create the Consulta
        ConsultaDTO consultaDTO = consultaMapper.toDto(consulta);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConsultaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(consultaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Consulta in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteConsulta() throws Exception {
        // Initialize the database
        insertedConsulta = consultaRepository.saveAndFlush(consulta);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the consulta
        restConsultaMockMvc
            .perform(delete(ENTITY_API_URL_ID, consulta.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return consultaRepository.count();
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

    protected Consulta getPersistedConsulta(Consulta consulta) {
        return consultaRepository.findById(consulta.getId()).orElseThrow();
    }

    protected void assertPersistedConsultaToMatchAllProperties(Consulta expectedConsulta) {
        assertConsultaAllPropertiesEquals(expectedConsulta, getPersistedConsulta(expectedConsulta));
    }

    protected void assertPersistedConsultaToMatchUpdatableProperties(Consulta expectedConsulta) {
        assertConsultaAllUpdatablePropertiesEquals(expectedConsulta, getPersistedConsulta(expectedConsulta));
    }
}
