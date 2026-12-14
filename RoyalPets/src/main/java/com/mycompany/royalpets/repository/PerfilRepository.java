package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Perfil;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Perfil entity.
 */
@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {
    default Optional<Perfil> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Perfil> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Perfil> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select perfil from Perfil perfil left join fetch perfil.user left join fetch perfil.tipoDocumento",
        countQuery = "select count(perfil) from Perfil perfil"
    )
    Page<Perfil> findAllWithToOneRelationships(Pageable pageable);

    @Query("select perfil from Perfil perfil left join fetch perfil.user left join fetch perfil.tipoDocumento")
    List<Perfil> findAllWithToOneRelationships();

    @Query("select perfil from Perfil perfil left join fetch perfil.user left join fetch perfil.tipoDocumento where perfil.id =:id")
    Optional<Perfil> findOneWithToOneRelationships(@Param("id") Long id);

    @Query("select perfil from Perfil perfil left join fetch perfil.user left join fetch perfil.tipoDocumento where perfil.user.login = ?#{authentication.name}")
    List<Perfil> findByUserIsCurrentUser();
}
