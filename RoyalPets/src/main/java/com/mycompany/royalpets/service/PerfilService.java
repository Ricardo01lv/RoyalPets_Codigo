package com.mycompany.royalpets.service;

import com.mycompany.royalpets.service.dto.PerfilDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.royalpets.domain.Perfil}.
 */
public interface PerfilService {
    /**
     * Save a perfil.
     *
     * @param perfilDTO the entity to save.
     * @return the persisted entity.
     */
    PerfilDTO save(PerfilDTO perfilDTO);

    /**
     * Updates a perfil.
     *
     * @param perfilDTO the entity to update.
     * @return the persisted entity.
     */
    PerfilDTO update(PerfilDTO perfilDTO);

    /**
     * Partially updates a perfil.
     *
     * @param perfilDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PerfilDTO> partialUpdate(PerfilDTO perfilDTO);

    /**
     * Get all the perfils.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PerfilDTO> findAll(Pageable pageable);

    /**
     * Get the perfil of the currently logged-in user.
     *
     * @return the list of entities.
     */
    List<PerfilDTO> findByCurrentUser();

    /**
     * Get all the PerfilDTO where Empleado is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PerfilDTO> findAllWhereEmpleadoIsNull();
    /**
     * Get all the PerfilDTO where Veterinario is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PerfilDTO> findAllWhereVeterinarioIsNull();
    /**
     * Get all the PerfilDTO where Cliente is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PerfilDTO> findAllWhereClienteIsNull();

    /**
     * Get all the perfils with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PerfilDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" perfil.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PerfilDTO> findOne(Long id);

    /**
     * Delete the "id" perfil.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
