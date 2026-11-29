package com.mycompany.royalpets.web.rest;

import static com.mycompany.royalpets.domain.MascotaAsserts.*;
import static com.mycompany.royalpets.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.royalpets.IntegrationTest;
import com.mycompany.royalpets.domain.Cliente;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.domain.enumeration.Genero;
import com.mycompany.royalpets.repository.MascotaRepository;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import com.mycompany.royalpets.service.mapper.MascotaMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link MascotaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MascotaResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_ESPECIE = "AAAAAAAAAA";
    private static final String UPDATED_ESPECIE = "BBBBBBBBBB";

    private static final String DEFAULT_RAZA = "AAAAAAAAAA";
    private static final String UPDATED_RAZA = "BBBBBBBBBB";

    private static final Float DEFAULT_PESO = 1F;
    private static final Float UPDATED_PESO = 2F;

    private static final String DEFAULT_URL_FOTO = "AAAAAAAAAA";
    private static final String UPDATED_URL_FOTO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_FECHA_NACIMIENTO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_NACIMIENTO = LocalDate.parse("2023-12-08");

    private static final Genero DEFAULT_GENERO = Genero.MACHO;
    private static final Genero UPDATED_GENERO = Genero.HEMBRA;

    private static final String ENTITY_API_URL = "/api/mascotas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private MascotaMapper mascotaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMascotaMockMvc;

    private Mascota mascota;

    private Mascota insertedMascota;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mascota createEntity(EntityManager em) {
        Mascota mascota = new Mascota()
            .nombre(DEFAULT_NOMBRE)
            .especie(DEFAULT_ESPECIE)
            .raza(DEFAULT_RAZA)
            .peso(DEFAULT_PESO)
            .urlFoto(DEFAULT_URL_FOTO)
            .fechaNacimiento(DEFAULT_FECHA_NACIMIENTO)
            .genero(DEFAULT_GENERO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        mascota.setCliente(cliente);
        return mascota;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mascota createUpdatedEntity(EntityManager em) {
        Mascota updatedMascota = new Mascota()
            .nombre(UPDATED_NOMBRE)
            .especie(UPDATED_ESPECIE)
            .raza(UPDATED_RAZA)
            .peso(UPDATED_PESO)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaNacimiento(UPDATED_FECHA_NACIMIENTO)
            .genero(UPDATED_GENERO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedMascota.setCliente(cliente);
        return updatedMascota;
    }

    @BeforeEach
    void initTest() {
        mascota = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMascota != null) {
            mascotaRepository.delete(insertedMascota);
            insertedMascota = null;
        }
    }

    @Test
    @Transactional
    void createMascota() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);
        var returnedMascotaDTO = om.readValue(
            restMascotaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MascotaDTO.class
        );

        // Validate the Mascota in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMascota = mascotaMapper.toEntity(returnedMascotaDTO);
        assertMascotaUpdatableFieldsEquals(returnedMascota, getPersistedMascota(returnedMascota));

        insertedMascota = returnedMascota;
    }

    @Test
    @Transactional
    void createMascotaWithExistingId() throws Exception {
        // Create the Mascota with an existing ID
        mascota.setId(1L);
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mascota.setNombre(null);

        // Create the Mascota, which fails.
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        restMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEspecieIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mascota.setEspecie(null);

        // Create the Mascota, which fails.
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        restMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mascota.setPeso(null);

        // Create the Mascota, which fails.
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        restMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGeneroIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mascota.setGenero(null);

        // Create the Mascota, which fails.
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        restMascotaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMascotas() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        // Get all the mascotaList
        restMascotaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mascota.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].especie").value(hasItem(DEFAULT_ESPECIE)))
            .andExpect(jsonPath("$.[*].raza").value(hasItem(DEFAULT_RAZA)))
            .andExpect(jsonPath("$.[*].peso").value(hasItem(DEFAULT_PESO.doubleValue())))
            .andExpect(jsonPath("$.[*].urlFoto").value(hasItem(DEFAULT_URL_FOTO)))
            .andExpect(jsonPath("$.[*].fechaNacimiento").value(hasItem(DEFAULT_FECHA_NACIMIENTO.toString())))
            .andExpect(jsonPath("$.[*].genero").value(hasItem(DEFAULT_GENERO.toString())));
    }

    @Test
    @Transactional
    void getMascota() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        // Get the mascota
        restMascotaMockMvc
            .perform(get(ENTITY_API_URL_ID, mascota.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mascota.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.especie").value(DEFAULT_ESPECIE))
            .andExpect(jsonPath("$.raza").value(DEFAULT_RAZA))
            .andExpect(jsonPath("$.peso").value(DEFAULT_PESO.doubleValue()))
            .andExpect(jsonPath("$.urlFoto").value(DEFAULT_URL_FOTO))
            .andExpect(jsonPath("$.fechaNacimiento").value(DEFAULT_FECHA_NACIMIENTO.toString()))
            .andExpect(jsonPath("$.genero").value(DEFAULT_GENERO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMascota() throws Exception {
        // Get the mascota
        restMascotaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMascota() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mascota
        Mascota updatedMascota = mascotaRepository.findById(mascota.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMascota are not directly saved in db
        em.detach(updatedMascota);
        updatedMascota
            .nombre(UPDATED_NOMBRE)
            .especie(UPDATED_ESPECIE)
            .raza(UPDATED_RAZA)
            .peso(UPDATED_PESO)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaNacimiento(UPDATED_FECHA_NACIMIENTO)
            .genero(UPDATED_GENERO);
        MascotaDTO mascotaDTO = mascotaMapper.toDto(updatedMascota);

        restMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mascotaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO))
            )
            .andExpect(status().isOk());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMascotaToMatchAllProperties(updatedMascota);
    }

    @Test
    @Transactional
    void putNonExistingMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mascotaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMascotaWithPatch() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mascota using partial update
        Mascota partialUpdatedMascota = new Mascota();
        partialUpdatedMascota.setId(mascota.getId());

        partialUpdatedMascota
            .nombre(UPDATED_NOMBRE)
            .especie(UPDATED_ESPECIE)
            .raza(UPDATED_RAZA)
            .urlFoto(UPDATED_URL_FOTO)
            .genero(UPDATED_GENERO);

        restMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMascota.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMascota))
            )
            .andExpect(status().isOk());

        // Validate the Mascota in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMascotaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedMascota, mascota), getPersistedMascota(mascota));
    }

    @Test
    @Transactional
    void fullUpdateMascotaWithPatch() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mascota using partial update
        Mascota partialUpdatedMascota = new Mascota();
        partialUpdatedMascota.setId(mascota.getId());

        partialUpdatedMascota
            .nombre(UPDATED_NOMBRE)
            .especie(UPDATED_ESPECIE)
            .raza(UPDATED_RAZA)
            .peso(UPDATED_PESO)
            .urlFoto(UPDATED_URL_FOTO)
            .fechaNacimiento(UPDATED_FECHA_NACIMIENTO)
            .genero(UPDATED_GENERO);

        restMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMascota.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMascota))
            )
            .andExpect(status().isOk());

        // Validate the Mascota in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMascotaUpdatableFieldsEquals(partialUpdatedMascota, getPersistedMascota(partialUpdatedMascota));
    }

    @Test
    @Transactional
    void patchNonExistingMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mascotaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mascotaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMascota() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mascota.setId(longCount.incrementAndGet());

        // Create the Mascota
        MascotaDTO mascotaDTO = mascotaMapper.toDto(mascota);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMascotaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mascotaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mascota in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMascota() throws Exception {
        // Initialize the database
        insertedMascota = mascotaRepository.saveAndFlush(mascota);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mascota
        restMascotaMockMvc
            .perform(delete(ENTITY_API_URL_ID, mascota.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mascotaRepository.count();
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

    protected Mascota getPersistedMascota(Mascota mascota) {
        return mascotaRepository.findById(mascota.getId()).orElseThrow();
    }

    protected void assertPersistedMascotaToMatchAllProperties(Mascota expectedMascota) {
        assertMascotaAllPropertiesEquals(expectedMascota, getPersistedMascota(expectedMascota));
    }

    protected void assertPersistedMascotaToMatchUpdatableProperties(Mascota expectedMascota) {
        assertMascotaAllUpdatablePropertiesEquals(expectedMascota, getPersistedMascota(expectedMascota));
    }
}
