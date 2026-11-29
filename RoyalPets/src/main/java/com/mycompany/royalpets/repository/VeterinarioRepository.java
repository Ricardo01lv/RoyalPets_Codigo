package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Veterinario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Veterinario entity.
 */
@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {
    default Optional<Veterinario> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Veterinario> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Veterinario> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select veterinario from Veterinario veterinario left join fetch veterinario.perfil",
        countQuery = "select count(veterinario) from Veterinario veterinario"
    )
    Page<Veterinario> findAllWithToOneRelationships(Pageable pageable);

    @Query("select veterinario from Veterinario veterinario left join fetch veterinario.perfil")
    List<Veterinario> findAllWithToOneRelationships();

    @Query("select veterinario from Veterinario veterinario left join fetch veterinario.perfil where veterinario.id =:id")
    Optional<Veterinario> findOneWithToOneRelationships(@Param("id") Long id);
}
