package com.mycompany.royalpets.web.rest;

import com.mycompany.royalpets.repository.PerfilRepository;
import com.mycompany.royalpets.service.PerfilService;
import com.mycompany.royalpets.service.dto.PerfilDTO;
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
 * REST controller for managing {@link com.mycompany.royalpets.domain.Perfil}.
 */
@RestController
@RequestMapping("/api/perfils")
public class PerfilResource {

    private static final Logger LOG = LoggerFactory.getLogger(PerfilResource.class);

    private static final String ENTITY_NAME = "perfil";

    @Value("${jhipster.clientApp.name:royalPets}")
    private String applicationName;

    private final PerfilService perfilService;

    private final PerfilRepository perfilRepository;

    public PerfilResource(PerfilService perfilService, PerfilRepository perfilRepository) {
        this.perfilService = perfilService;
        this.perfilRepository = perfilRepository;
    }

    /**
     * {@code POST  /perfils} : Create a new perfil.
     *
     * @param perfilDTO the perfilDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new perfilDTO, or with status {@code 400 (Bad Request)} if the perfil already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE', 'ROLE_VETERINARIO')")
    public ResponseEntity<PerfilDTO> createPerfil(@Valid @RequestBody PerfilDTO perfilDTO) throws URISyntaxException {
        LOG.debug("REST request to save Perfil : {}", perfilDTO);
        if (perfilDTO.getId() != null) {
            throw new BadRequestAlertException("A new perfil cannot already have an ID", ENTITY_NAME, "idexists");
        }
        perfilDTO = perfilService.save(perfilDTO);
        return ResponseEntity.created(new URI("/api/perfils/" + perfilDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, perfilDTO.getId().toString()))
            .body(perfilDTO);
    }

    /**
     * {@code PUT  /perfils/:id} : Updates an existing perfil.
     *
     * @param id the id of the perfilDTO to save.
     * @param perfilDTO the perfilDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated perfilDTO,
     * or with status {@code 400 (Bad Request)} if the perfilDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the perfilDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE', 'ROLE_VETERINARIO')")
    public ResponseEntity<PerfilDTO> updatePerfil(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PerfilDTO perfilDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Perfil : {}, {}", id, perfilDTO);
        if (perfilDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, perfilDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!perfilRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        perfilDTO = perfilService.update(perfilDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, perfilDTO.getId().toString()))
            .body(perfilDTO);
    }

    /**
     * {@code PATCH  /perfils/:id} : Partial updates given fields of an existing perfil, field will ignore if it is null
     *
     * @param id the id of the perfilDTO to save.
     * @param perfilDTO the perfilDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated perfilDTO,
     * or with status {@code 400 (Bad Request)} if the perfilDTO is not valid,
     * or with status {@code 404 (Not Found)} if the perfilDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the perfilDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE', 'ROLE_VETERINARIO')")
    public ResponseEntity<PerfilDTO> partialUpdatePerfil(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PerfilDTO perfilDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Perfil : {}, {}", id, perfilDTO);
        if (perfilDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, perfilDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!perfilRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PerfilDTO> result = perfilService.partialUpdate(perfilDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, perfilDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /perfils} : get all the Perfils.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Perfils in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<PerfilDTO>> getAllPerfils(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("empleado-is-null".equals(filter)) {
            LOG.debug("REST request to get all Perfils where empleado is null");
            return new ResponseEntity<>(perfilService.findAllWhereEmpleadoIsNull(), HttpStatus.OK);
        }

        if ("veterinario-is-null".equals(filter)) {
            LOG.debug("REST request to get all Perfils where veterinario is null");
            return new ResponseEntity<>(perfilService.findAllWhereVeterinarioIsNull(), HttpStatus.OK);
        }

        if ("cliente-is-null".equals(filter)) {
            LOG.debug("REST request to get all Perfils where cliente is null");
            return new ResponseEntity<>(perfilService.findAllWhereClienteIsNull(), HttpStatus.OK);
        }
        LOG.debug("REST request to get a page of Perfils");
        Page<PerfilDTO> page;
        if (eagerload) {
            page = perfilService.findAllWithEagerRelationships(pageable);
        } else {
            page = perfilService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /perfils/:id} : get the "id" perfil.
     *
     * @param id the id of the perfilDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the perfilDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_EMPLEADO', 'ROLE_CLIENTE', 'ROLE_VETERINARIO')")
    public ResponseEntity<PerfilDTO> getPerfil(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Perfil : {}", id);
        Optional<PerfilDTO> perfilDTO = perfilService.findOne(id);
        return ResponseUtil.wrapOrNotFound(perfilDTO);
    }

    /**
     * {@code DELETE  /perfils/:id} : delete the "id" perfil.
     *
     * @param id the id of the perfilDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deletePerfil(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Perfil : {}", id);
        perfilService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
