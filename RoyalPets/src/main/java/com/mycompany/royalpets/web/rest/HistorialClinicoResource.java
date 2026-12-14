package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.HistorialClinicoRepository;
import com.mycompany.royalpets.security.AuthoritiesConstants;
import com.mycompany.royalpets.security.SecurityUtils;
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

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_CLIENTE')")
    public ResponseEntity<List<HistorialClinicoDTO>> getAllHistorialClinicos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        // Si el usuario tiene únicamente rol CLIENTE (y no es veterinario/admin), devuelve solo los historiales de sus mascotas
        if (
            SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.CLIENTE) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.ADMIN) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.VETERINARIO)
        ) {
            LOG.debug("REST request to get HistorialClinicos of current cliente");
            List<HistorialClinicoDTO> misHistoriales = historialClinicoService.findByCurrentUser();
            return ResponseEntity.ok().body(misHistoriales);
        }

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

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_CLIENTE')")
    public ResponseEntity<HistorialClinicoDTO> getHistorialClinico(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HistorialClinico : {}", id);
        Optional<HistorialClinicoDTO> historialClinicoDTO = historialClinicoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(historialClinicoDTO);
    }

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
