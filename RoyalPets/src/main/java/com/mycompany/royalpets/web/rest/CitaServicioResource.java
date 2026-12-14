package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.CitaServicioRepository;
import com.mycompany.royalpets.security.AuthoritiesConstants;
import com.mycompany.royalpets.security.SecurityUtils;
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

    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<List<CitaServicioDTO>> getAllCitaServicios(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        // Si el usuario tiene únicamente rol CLIENTE (y no es empleado/admin), devuelve solo las citas de servicio de sus mascotas
        if (
            SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.CLIENTE) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.ADMIN) &&
                !SecurityUtils.hasCurrentUserThisAuthority(AuthoritiesConstants.EMPLEADO)
        ) {
            LOG.debug("REST request to get CitaServicios of current cliente");
            List<CitaServicioDTO> misCitasServicios = citaServicioService.findByCurrentUser();
            return ResponseEntity.ok().body(misCitasServicios);
        }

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

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE')")
    public ResponseEntity<CitaServicioDTO> getCitaServicio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CitaServicio : {}", id);
        Optional<CitaServicioDTO> citaServicioDTO = citaServicioService.findOne(id);
        return ResponseUtil.wrapOrNotFound(citaServicioDTO);
    }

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
