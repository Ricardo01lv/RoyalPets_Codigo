package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.TratamientoDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.Tratamiento}.
 */
public interface TratamientoService {
    /**
     * Save a tratamiento.
     *
     * @param tratamientoDTO the entity to save.
     * @return the persisted entity.
     */
    TratamientoDTO save(TratamientoDTO tratamientoDTO);

    /**
     * Updates a tratamiento.
     *
     * @param tratamientoDTO the entity to update.
     * @return the persisted entity.
     */
    TratamientoDTO update(TratamientoDTO tratamientoDTO);

    /**
     * Partially updates a tratamiento.
     *
     * @param tratamientoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TratamientoDTO> partialUpdate(TratamientoDTO tratamientoDTO);

    /**
     * Get all the tratamientos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TratamientoDTO> findAll(Pageable pageable);

    /**
     * Get all the tratamientos of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<TratamientoDTO> findByCurrentUser();

    /**
     * Get all the tratamientos with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TratamientoDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tratamiento.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TratamientoDTO> findOne(Long id);

    /**
     * Delete the "id" tratamiento.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
