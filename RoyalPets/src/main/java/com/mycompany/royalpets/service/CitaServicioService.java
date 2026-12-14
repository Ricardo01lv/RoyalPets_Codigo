package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.CitaServicioDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.CitaServicio}.
 */
public interface CitaServicioService {
    /**
     * Save a citaServicio.
     *
     * @param citaServicioDTO the entity to save.
     * @return the persisted entity.
     */
    CitaServicioDTO save(CitaServicioDTO citaServicioDTO);

    /**
     * Updates a citaServicio.
     *
     * @param citaServicioDTO the entity to update.
     * @return the persisted entity.
     */
    CitaServicioDTO update(CitaServicioDTO citaServicioDTO);

    /**
     * Partially updates a citaServicio.
     *
     * @param citaServicioDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CitaServicioDTO> partialUpdate(CitaServicioDTO citaServicioDTO);

    /**
     * Get all the citaServicios.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CitaServicioDTO> findAll(Pageable pageable);

    /**
     * Get all the citaServicios of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<CitaServicioDTO> findByCurrentUser();

    /**
     * Get all the citaServicios with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CitaServicioDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" citaServicio.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CitaServicioDTO> findOne(Long id);

    /**
     * Delete the "id" citaServicio.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
