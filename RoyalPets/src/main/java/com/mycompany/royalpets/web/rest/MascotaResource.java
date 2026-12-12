package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.MascotaRepository;
import com.mycompany.royalpets.service.MascotaService;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import com.mycompany.royalpets.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.royalpets.domain.Mascota}.
 */
@RestController
@RequestMapping("/api/mascotas")
public class MascotaResource {

    private static final Logger LOG = LoggerFactory.getLogger(MascotaResource.class);

    private static final String ENTITY_NAME = "mascota";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final MascotaService mascotaService;

    private final MascotaRepository mascotaRepository;

    public MascotaResource(MascotaService mascotaService, MascotaRepository mascotaRepository) {
        this.mascotaService = mascotaService;
        this.mascotaRepository = mascotaRepository;
    }

    /**
     * {@code POST  /mascotas} : Create a new mascota.
     *
     * @param mascotaDTO the mascotaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mascotaDTO, or with status {@code 400 (Bad Request)} if the mascota already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLIENTE')")
    public ResponseEntity<MascotaDTO> createMascota(@Valid @RequestBody MascotaDTO mascotaDTO) throws URISyntaxException {
        LOG.debug("REST request to save Mascota : {}", mascotaDTO);
        if (mascotaDTO.getId() != null) {
            throw new BadRequestAlertException("A new mascota cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mascotaDTO = mascotaService.save(mascotaDTO);
        return ResponseEntity.created(new URI("/api/mascotas/" + mascotaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, mascotaDTO.getId().toString()))
            .body(mascotaDTO);
    }

    /**
     * {@code PUT  /mascotas/:id} : Updates an existing mascota.
     *
     * @param id the id of the mascotaDTO to save.
     * @param mascotaDTO the mascotaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mascotaDTO,
     * or with status {@code 400 (Bad Request)} if the mascotaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mascotaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<MascotaDTO> updateMascota(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MascotaDTO mascotaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Mascota : {}, {}", id, mascotaDTO);
        if (mascotaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mascotaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mascotaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mascotaDTO = mascotaService.update(mascotaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, mascotaDTO.getId().toString()))
            .body(mascotaDTO);
    }

    /**
     * {@code PATCH  /mascotas/:id} : Partial updates given fields of an existing mascota, field will ignore if it is null
     *
     * @param id the id of the mascotaDTO to save.
     * @param mascotaDTO the mascotaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mascotaDTO,
     * or with status {@code 400 (Bad Request)} if the mascotaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mascotaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mascotaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")

    public ResponseEntity<MascotaDTO> partialUpdateMascota(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MascotaDTO mascotaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Mascota : {}, {}", id, mascotaDTO);
        if (mascotaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mascotaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mascotaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MascotaDTO> result = mascotaService.partialUpdate(mascotaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, mascotaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /mascotas} : get all the Mascotas.
     *
     * @param pageable the pagination information.
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Mascotas in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_EMPLEADO')")
    public ResponseEntity<List<MascotaDTO>> getAllMascotas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("historialclinico-is-null".equals(filter)) {
            LOG.debug("REST request to get all Mascotas where historialClinico is null");
            return new ResponseEntity<>(mascotaService.findAllWhereHistorialClinicoIsNull(), HttpStatus.OK);
        }
        LOG.debug("REST request to get a page of Mascotas");
        Page<MascotaDTO> page = mascotaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /mascotas/:id} : get the "id" mascota.
     *
     * @param id the id of the mascotaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mascotaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<MascotaDTO> getMascota(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Mascota : {}", id);
        Optional<MascotaDTO> mascotaDTO = mascotaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mascotaDTO);
    }

    /**
     * {@code DELETE  /mascotas/:id} : delete the "id" mascota.
     *
     * @param id the id of the mascotaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteMascota(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Mascota : {}", id);
        mascotaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
