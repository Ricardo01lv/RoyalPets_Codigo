package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.ServicioMascotaDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.ServicioMascota}.
 */
public interface ServicioMascotaService {
    /**
     * Save a servicioMascota.
     *
     * @param servicioMascotaDTO the entity to save.
     * @return the persisted entity.
     */
    ServicioMascotaDTO save(ServicioMascotaDTO servicioMascotaDTO);

    /**
     * Updates a servicioMascota.
     *
     * @param servicioMascotaDTO the entity to update.
     * @return the persisted entity.
     */
    ServicioMascotaDTO update(ServicioMascotaDTO servicioMascotaDTO);

    /**
     * Partially updates a servicioMascota.
     *
     * @param servicioMascotaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ServicioMascotaDTO> partialUpdate(ServicioMascotaDTO servicioMascotaDTO);

    /**
     * Get all the servicioMascotas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ServicioMascotaDTO> findAll(Pageable pageable);

    /**
     * Get all the servicioMascotas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ServicioMascotaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" servicioMascota.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ServicioMascotaDTO> findOne(Long id);

    /**
     * Delete the "id" servicioMascota.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
