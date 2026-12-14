package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.MascotaDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.Mascota}.
 */
public interface MascotaService {
    /**
     * Save a mascota.
     *
     * @param mascotaDTO the entity to save.
     * @return the persisted entity.
     */
    MascotaDTO save(MascotaDTO mascotaDTO);

    /**
     * Updates a mascota.
     *
     * @param mascotaDTO the entity to update.
     * @return the persisted entity.
     */
    MascotaDTO update(MascotaDTO mascotaDTO);

    /**
     * Partially updates a mascota.
     *
     * @param mascotaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MascotaDTO> partialUpdate(MascotaDTO mascotaDTO);

    /**
     * Get all the mascotas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MascotaDTO> findAll(Pageable pageable);

    /**
     * Get all the mascotas of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<MascotaDTO> findByCurrentUser();

    /**
     * Get all the MascotaDTO where HistorialClinico is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<MascotaDTO> findAllWhereHistorialClinicoIsNull();

    /**
     * Get the "id" mascota.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MascotaDTO> findOne(Long id);

    /**
     * Delete the "id" mascota.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
