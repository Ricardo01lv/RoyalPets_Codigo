package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.CitaServicioRepository;
import com.mycompany.royalpets.service.CitaServicioService;
import com.mycompany.royalpets.service.dto.CitaServicioDTO;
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
 * REST controller for managing {@link com.mycompany.royalpets.domain.CitaServicio}.
 */
@RestController
@RequestMapping("/api/cita-servicios")
public class CitaServicioResource {

    private static final Logger LOG = LoggerFactory.getLogger(CitaServicioResource.class);

    private static final String ENTITY_NAME = "citaServicio";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final CitaServicioService citaServicioService;

    private final CitaServicioRepository citaServicioRepository;

    public CitaServicioResource(CitaServicioService citaServicioService, CitaServicioRepository citaServicioRepository) {
        this.citaServicioService = citaServicioService;
        this.citaServicioRepository = citaServicioRepository;
    }

    /**
     * {@code POST  /cita-servicios} : Create a new citaServicio.
     *
     * @param citaServicioDTO the citaServicioDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new citaServicioDTO, or with status {@code 400 (Bad Request)} if the citaServicio already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<CitaServicioDTO> createCitaServicio(@Valid @RequestBody CitaServicioDTO citaServicioDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save CitaServicio : {}", citaServicioDTO);
        if (citaServicioDTO.getId() != null) {
            throw new BadRequestAlertException("A new citaServicio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        citaServicioDTO = citaServicioService.save(citaServicioDTO);
        return ResponseEntity.created(new URI("/api/cita-servicios/" + citaServicioDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, citaServicioDTO.getId().toString()))
            .body(citaServicioDTO);
    }

    /**
     * {@code PUT  /cita-servicios/:id} : Updates an existing citaServicio.
     *
     * @param id the id of the citaServicioDTO to save.
     * @param citaServicioDTO the citaServicioDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated citaServicioDTO,
     * or with status {@code 400 (Bad Request)} if the citaServicioDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the citaServicioDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<CitaServicioDTO> updateCitaServicio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CitaServicioDTO citaServicioDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CitaServicio : {}, {}", id, citaServicioDTO);
        if (citaServicioDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, citaServicioDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!citaServicioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        citaServicioDTO = citaServicioService.update(citaServicioDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, citaServicioDTO.getId().toString()))
            .body(citaServicioDTO);
    }

    /**
     * {@code PATCH  /cita-servicios/:id} : Partial updates given fields of an existing citaServicio, field will ignore if it is null
     *
     * @param id the id of the citaServicioDTO to save.
     * @param citaServicioDTO the citaServicioDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated citaServicioDTO,
     * or with status {@code 400 (Bad Request)} if the citaServicioDTO is not valid,
     * or with status {@code 404 (Not Found)} if the citaServicioDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the citaServicioDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<CitaServicioDTO> partialUpdateCitaServicio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CitaServicioDTO citaServicioDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CitaServicio : {}, {}", id, citaServicioDTO);
        if (citaServicioDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, citaServicioDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!citaServicioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CitaServicioDTO> result = citaServicioService.partialUpdate(citaServicioDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, citaServicioDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /cita-servicios} : get all the Cita Servicios.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Cita Servicios in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO')")
    public ResponseEntity<List<CitaServicioDTO>> getAllCitaServicios(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of CitaServicios");
        Page<CitaServicioDTO> page;
        if (eagerload) {
            page = citaServicioService.findAllWithEagerRelationships(pageable);
        } else {
            page = citaServicioService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cita-servicios/:id} : get the "id" citaServicio.
     *
     * @param id the id of the citaServicioDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the citaServicioDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<CitaServicioDTO> getCitaServicio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CitaServicio : {}", id);
        Optional<CitaServicioDTO> citaServicioDTO = citaServicioService.findOne(id);
        return ResponseUtil.wrapOrNotFound(citaServicioDTO);
    }

    /**
     * {@code DELETE  /cita-servicios/:id} : delete the "id" citaServicio.
     *
     * @param id the id of the citaServicioDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCitaServicio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CitaServicio : {}", id);
        citaServicioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
