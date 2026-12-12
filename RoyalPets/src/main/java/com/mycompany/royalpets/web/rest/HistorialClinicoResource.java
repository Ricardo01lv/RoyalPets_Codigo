package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.HistorialClinicoRepository;
import com.mycompany.royalpets.service.HistorialClinicoService;
import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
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
 * REST controller for managing {@link com.mycompany.royalpets.domain.HistorialClinico}.
 */
@RestController
@RequestMapping("/api/historial-clinicos")
public class HistorialClinicoResource {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialClinicoResource.class);

    private static final String ENTITY_NAME = "historialClinico";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final HistorialClinicoService historialClinicoService;

    private final HistorialClinicoRepository historialClinicoRepository;

    public HistorialClinicoResource(
        HistorialClinicoService historialClinicoService,
        HistorialClinicoRepository historialClinicoRepository
    ) {
        this.historialClinicoService = historialClinicoService;
        this.historialClinicoRepository = historialClinicoRepository;
    }

    /**
     * {@code POST  /historial-clinicos} : Create a new historialClinico.
     *
     * @param historialClinicoDTO the historialClinicoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new historialClinicoDTO, or with status {@code 400 (Bad Request)} if the historialClinico already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<HistorialClinicoDTO> createHistorialClinico(@Valid @RequestBody HistorialClinicoDTO historialClinicoDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save HistorialClinico : {}", historialClinicoDTO);
        if (historialClinicoDTO.getId() != null) {
            throw new BadRequestAlertException("A new historialClinico cannot already have an ID", ENTITY_NAME, "idexists");
        }
        historialClinicoDTO = historialClinicoService.save(historialClinicoDTO);
        return ResponseEntity.created(new URI("/api/historial-clinicos/" + historialClinicoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, historialClinicoDTO.getId().toString()))
            .body(historialClinicoDTO);
    }

    /**
     * {@code PUT  /historial-clinicos/:id} : Updates an existing historialClinico.
     *
     * @param id the id of the historialClinicoDTO to save.
     * @param historialClinicoDTO the historialClinicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historialClinicoDTO,
     * or with status {@code 400 (Bad Request)} if the historialClinicoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the historialClinicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<HistorialClinicoDTO> updateHistorialClinico(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HistorialClinicoDTO historialClinicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HistorialClinico : {}, {}", id, historialClinicoDTO);
        if (historialClinicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historialClinicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialClinicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        historialClinicoDTO = historialClinicoService.update(historialClinicoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, historialClinicoDTO.getId().toString()))
            .body(historialClinicoDTO);
    }

    /**
     * {@code PATCH  /historial-clinicos/:id} : Partial updates given fields of an existing historialClinico, field will ignore if it is null
     *
     * @param id the id of the historialClinicoDTO to save.
     * @param historialClinicoDTO the historialClinicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historialClinicoDTO,
     * or with status {@code 400 (Bad Request)} if the historialClinicoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the historialClinicoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the historialClinicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<HistorialClinicoDTO> partialUpdateHistorialClinico(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HistorialClinicoDTO historialClinicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update HistorialClinico : {}, {}", id, historialClinicoDTO);
        if (historialClinicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historialClinicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialClinicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HistorialClinicoDTO> result = historialClinicoService.partialUpdate(historialClinicoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, historialClinicoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /historial-clinicos} : get all the Historial Clinicos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Historial Clinicos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<List<HistorialClinicoDTO>> getAllHistorialClinicos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of HistorialClinicos");
        Page<HistorialClinicoDTO> page;
        if (eagerload) {
            page = historialClinicoService.findAllWithEagerRelationships(pageable);
        } else {
            page = historialClinicoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /historial-clinicos/:id} : get the "id" historialClinico.
     *
     * @param id the id of the historialClinicoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the historialClinicoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_CLIENTE')")
    public ResponseEntity<HistorialClinicoDTO> getHistorialClinico(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HistorialClinico : {}", id);
        Optional<HistorialClinicoDTO> historialClinicoDTO = historialClinicoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(historialClinicoDTO);
    }

    /**
     * {@code DELETE  /historial-clinicos/:id} : delete the "id" historialClinico.
     *
     * @param id the id of the historialClinicoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteHistorialClinico(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HistorialClinico : {}", id);
        historialClinicoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
