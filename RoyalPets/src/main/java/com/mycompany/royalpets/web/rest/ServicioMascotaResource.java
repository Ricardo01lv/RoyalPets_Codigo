package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.ServicioMascotaRepository;
import com.mycompany.royalpets.service.ServicioMascotaService;
import com.mycompany.royalpets.service.dto.ServicioMascotaDTO;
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
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.royalpets.domain.ServicioMascota}.
 */
@RestController
@RequestMapping("/api/servicio-mascotas")
public class ServicioMascotaResource {

    private static final Logger LOG = LoggerFactory.getLogger(ServicioMascotaResource.class);

    private static final String ENTITY_NAME = "servicioMascota";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final ServicioMascotaService servicioMascotaService;

    private final ServicioMascotaRepository servicioMascotaRepository;

    public ServicioMascotaResource(ServicioMascotaService servicioMascotaService, ServicioMascotaRepository servicioMascotaRepository) {
        this.servicioMascotaService = servicioMascotaService;
        this.servicioMascotaRepository = servicioMascotaRepository;
    }

    /**
     * {@code POST  /servicio-mascotas} : Create a new servicioMascota.
     *
     * @param servicioMascotaDTO the servicioMascotaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new servicioMascotaDTO, or with status {@code 400 (Bad Request)} if the servicioMascota already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<ServicioMascotaDTO> createServicioMascota(@Valid @RequestBody ServicioMascotaDTO servicioMascotaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ServicioMascota : {}", servicioMascotaDTO);
        if (servicioMascotaDTO.getId() != null) {
            throw new BadRequestAlertException("A new servicioMascota cannot already have an ID", ENTITY_NAME, "idexists");
        }
        servicioMascotaDTO = servicioMascotaService.save(servicioMascotaDTO);
        return ResponseEntity.created(new URI("/api/servicio-mascotas/" + servicioMascotaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, servicioMascotaDTO.getId().toString()))
            .body(servicioMascotaDTO);
    }

    /**
     * {@code PUT  /servicio-mascotas/:id} : Updates an existing servicioMascota.
     *
     * @param id the id of the servicioMascotaDTO to save.
     * @param servicioMascotaDTO the servicioMascotaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated servicioMascotaDTO,
     * or with status {@code 400 (Bad Request)} if the servicioMascotaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the servicioMascotaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO')")
    public ResponseEntity<ServicioMascotaDTO> updateServicioMascota(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ServicioMascotaDTO servicioMascotaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ServicioMascota : {}, {}", id, servicioMascotaDTO);
        if (servicioMascotaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, servicioMascotaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!servicioMascotaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        servicioMascotaDTO = servicioMascotaService.update(servicioMascotaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, servicioMascotaDTO.getId().toString()))
            .body(servicioMascotaDTO);
    }

    /**
     * {@code PATCH  /servicio-mascotas/:id} : Partial updates given fields of an existing servicioMascota, field will ignore if it is null
     *
     * @param id the id of the servicioMascotaDTO to save.
     * @param servicioMascotaDTO the servicioMascotaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated servicioMascotaDTO,
     * or with status {@code 400 (Bad Request)} if the servicioMascotaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the servicioMascotaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the servicioMascotaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO')")
    public ResponseEntity<ServicioMascotaDTO> partialUpdateServicioMascota(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ServicioMascotaDTO servicioMascotaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ServicioMascota : {}, {}", id, servicioMascotaDTO);
        if (servicioMascotaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, servicioMascotaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!servicioMascotaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ServicioMascotaDTO> result = servicioMascotaService.partialUpdate(servicioMascotaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, servicioMascotaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /servicio-mascotas} : get all the Servicio Mascotas.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Servicio Mascotas in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO')")
    public ResponseEntity<List<ServicioMascotaDTO>> getAllServicioMascotas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ServicioMascotas");
        Page<ServicioMascotaDTO> page;
        if (eagerload) {
            page = servicioMascotaService.findAllWithEagerRelationships(pageable);
        } else {
            page = servicioMascotaService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /servicio-mascotas/:id} : get the "id" servicioMascota.
     *
     * @param id the id of the servicioMascotaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the servicioMascotaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<ServicioMascotaDTO> getServicioMascota(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ServicioMascota : {}", id);
        Optional<ServicioMascotaDTO> servicioMascotaDTO = servicioMascotaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(servicioMascotaDTO);
    }

    /**
     * {@code DELETE  /servicio-mascotas/:id} : delete the "id" servicioMascota.
     *
     * @param id the id of the servicioMascotaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteServicioMascota(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ServicioMascota : {}", id);
        servicioMascotaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
