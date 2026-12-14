package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.ConsultaRepository;
import com.mycompany.royalpets.security.AuthoritiesConstants;
import com.mycompany.royalpets.security.SecurityUtils;
import com.mycompany.royalpets.service.ConsultaService;
import com.mycompany.royalpets.service.dto.ConsultaDTO;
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
 * REST controller for managing {@link com.mycompany.royalpets.domain.Consulta}.
 */
@RestController
@RequestMapping("/api/consultas")
public class ConsultaResource {

    private static final Logger LOG = LoggerFactory.getLogger(ConsultaResource.class);

    private static final String ENTITY_NAME = "consulta";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final ConsultaService consultaService;

    private final ConsultaRepository consultaRepository;

    public ConsultaResource(ConsultaService consultaService, ConsultaRepository consultaRepository) {
        this.consultaService = consultaService;
        this.consultaRepository = consultaRepository;
    }

    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<ConsultaDTO> createConsulta(@Valid @RequestBody ConsultaDTO consultaDTO) throws URISyntaxException {
        LOG.debug("REST request to save Consulta : {}", consultaDTO);
        if (consultaDTO.getId() != null) {
            throw new BadRequestAlertException("A new consulta cannot already have an ID", ENTITY_NAME, "idexists");
        }
        consultaDTO = consultaService.save(consultaDTO);
        return ResponseEntity.created(new URI("/api/consultas/" + consultaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, consultaDTO.getId().toString()))
            .body(consultaDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<ConsultaDTO> updateConsulta(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ConsultaDTO consultaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Consulta : {}, {}", id, consultaDTO);
        if (consultaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, consultaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!consultaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        consultaDTO = consultaService.update(consultaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, consultaDTO.getId().toString()))
            .body(consultaDTO);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO')")
    public ResponseEntity<ConsultaDTO> partialUpdateConsulta(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ConsultaDTO consultaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Consulta : {}, {}", id, consultaDTO);
        if (consultaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, consultaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!consultaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ConsultaDTO> result = consultaService.partialUpdate(consultaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, consultaDTO.getId().toString())
        );
    }

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_CLIENTE')")
    public ResponseEntity<List<ConsultaDTO>> getAllConsultas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        // Si el usuario tiene únicamente rol CLIENTE (y no es veterinario/admin), devuelve solo las consultas de sus mascotas
        if (
            SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.CLIENTE) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.ADMIN) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.VETERINARIO)
        ) {
            LOG.debug("REST request to get Consultas of current cliente");
            List<ConsultaDTO> misConsultas = consultaService.findByCurrentUser();
            return ResponseEntity.ok().body(misConsultas);
        }

        LOG.debug("REST request to get a page of Consultas");
        Page<ConsultaDTO> page;
        if (eagerload) {
            page = consultaService.findAllWithEagerRelationships(pageable);
        } else {
            page = consultaService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VETERINARIO', 'ROLE_CLIENTE')")
    public ResponseEntity<ConsultaDTO> getConsulta(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Consulta : {}", id);
        Optional<ConsultaDTO> consultaDTO = consultaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(consultaDTO);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteConsulta(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Consulta : {}", id);
        consultaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
