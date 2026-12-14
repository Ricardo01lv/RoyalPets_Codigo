package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.HistorialClinico;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the HistorialClinico entity.
 */
@Repository
public interface HistorialClinicoRepository extends JpaRepository<HistorialClinico, Long> {
    default Optional<HistorialClinico> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HistorialClinico> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HistorialClinico> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select historialClinico from HistorialClinico historialClinico left join fetch historialClinico.mascota",
        countQuery = "select count(historialClinico) from HistorialClinico historialClinico"
    )
    Page<HistorialClinico> findAllWithToOneRelationships(Pageable pageable);

    @Query("select historialClinico from HistorialClinico historialClinico left join fetch historialClinico.mascota")
    List<HistorialClinico> findAllWithToOneRelationships();

    @Query(
        "select historialClinico from HistorialClinico historialClinico left join fetch historialClinico.mascota where historialClinico.id =:id"
    )
    Optional<HistorialClinico> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select historialClinico from HistorialClinico historialClinico left join fetch historialClinico.mascota where historialClinico.mascota.cliente.perfil.user.login = ?#{authentication.name}"
    )
    List<HistorialClinico> findByMascotaClientePerfilUserIsCurrentUser();
}
