package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.HistorialClinico}.
 */
public interface HistorialClinicoService {
    /**
     * Save a historialClinico.
     *
     * @param historialClinicoDTO the entity to save.
     * @return the persisted entity.
     */
    HistorialClinicoDTO save(HistorialClinicoDTO historialClinicoDTO);

    /**
     * Updates a historialClinico.
     *
     * @param historialClinicoDTO the entity to update.
     * @return the persisted entity.
     */
    HistorialClinicoDTO update(HistorialClinicoDTO historialClinicoDTO);

    /**
     * Partially updates a historialClinico.
     *
     * @param historialClinicoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HistorialClinicoDTO> partialUpdate(HistorialClinicoDTO historialClinicoDTO);

    /**
     * Get all the historialClinicos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HistorialClinicoDTO> findAll(Pageable pageable);

    /**
     * Get all the historialClinicos of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<HistorialClinicoDTO> findByCurrentUser();

    /**
     * Get all the historialClinicos with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HistorialClinicoDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" historialClinico.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HistorialClinicoDTO> findOne(Long id);

    /**
     * Delete the "id" historialClinico.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
