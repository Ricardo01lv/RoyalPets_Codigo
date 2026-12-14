package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.CitaMedicaDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.CitaMedica}.
 */
public interface CitaMedicaService {
    /**
     * Save a citaMedica.
     *
     * @param citaMedicaDTO the entity to save.
     * @return the persisted entity.
     */
    CitaMedicaDTO save(CitaMedicaDTO citaMedicaDTO);

    /**
     * Updates a citaMedica.
     *
     * @param citaMedicaDTO the entity to update.
     * @return the persisted entity.
     */
    CitaMedicaDTO update(CitaMedicaDTO citaMedicaDTO);

    /**
     * Partially updates a citaMedica.
     *
     * @param citaMedicaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CitaMedicaDTO> partialUpdate(CitaMedicaDTO citaMedicaDTO);

    /**
     * Get all the citaMedicas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CitaMedicaDTO> findAll(Pageable pageable);

    /**
     * Get all the citaMedicas of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<CitaMedicaDTO> findByCurrentUser();

    /**
     * Get all the CitaMedicaDTO where Consulta is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<CitaMedicaDTO> findAllWhereConsultaIsNull();

    /**
     * Get all the citaMedicas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CitaMedicaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" citaMedica.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CitaMedicaDTO> findOne(Long id);

    /**
     * Delete the "id" citaMedica.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
