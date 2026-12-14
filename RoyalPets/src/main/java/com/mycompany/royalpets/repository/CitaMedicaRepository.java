package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.CitaMedica;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CitaMedica entity.
 */
@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {
    default Optional<CitaMedica> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CitaMedica> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CitaMedica> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.mascota left join fetch citaMedica.veterinario",
        countQuery = "select count(citaMedica) from CitaMedica citaMedica"
    )
    Page<CitaMedica> findAllWithToOneRelationships(Pageable pageable);

    @Query("select citaMedica from CitaMedica citaMedica left join fetch citaMedica.mascota left join fetch citaMedica.veterinario")
    List<CitaMedica> findAllWithToOneRelationships();

    @Query(
        "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.mascota left join fetch citaMedica.veterinario where citaMedica.id =:id"
    )
    Optional<CitaMedica> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.mascota left join fetch citaMedica.veterinario where citaMedica.mascota.cliente.perfil.user.login = ?#{authentication.name}"
    )
    List<CitaMedica> findByMascotaClientePerfilUserIsCurrentUser();
}
