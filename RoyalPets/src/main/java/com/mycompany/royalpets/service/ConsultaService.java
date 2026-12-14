package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.ConsultaDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.Consulta}.
 */
public interface ConsultaService {
    /**
     * Save a consulta.
     *
     * @param consultaDTO the entity to save.
     * @return the persisted entity.
     */
    ConsultaDTO save(ConsultaDTO consultaDTO);

    /**
     * Updates a consulta.
     *
     * @param consultaDTO the entity to update.
     * @return the persisted entity.
     */
    ConsultaDTO update(ConsultaDTO consultaDTO);

    /**
     * Partially updates a consulta.
     *
     * @param consultaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ConsultaDTO> partialUpdate(ConsultaDTO consultaDTO);

    /**
     * Get all the consultas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ConsultaDTO> findAll(Pageable pageable);

    /**
     * Get all the consultas of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<ConsultaDTO> findByCurrentUser();

    /**
     * Get all the consultas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ConsultaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" consulta.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ConsultaDTO> findOne(Long id);

    /**
     * Delete the "id" consulta.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
