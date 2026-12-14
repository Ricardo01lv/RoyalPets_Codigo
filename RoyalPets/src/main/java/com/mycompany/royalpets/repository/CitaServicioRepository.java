package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.CitaServicio;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CitaServicio entity.
 */
@Repository
public interface CitaServicioRepository extends JpaRepository<CitaServicio, Long> {
    default Optional<CitaServicio> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CitaServicio> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CitaServicio> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select citaServicio from CitaServicio citaServicio left join fetch citaServicio.mascota left join fetch citaServicio.empleado",
        countQuery = "select count(citaServicio) from CitaServicio citaServicio"
    )
    Page<CitaServicio> findAllWithToOneRelationships(Pageable pageable);

    @Query("select citaServicio from CitaServicio citaServicio left join fetch citaServicio.mascota left join fetch citaServicio.empleado")
    List<CitaServicio> findAllWithToOneRelationships();

    @Query(
        "select citaServicio from CitaServicio citaServicio left join fetch citaServicio.mascota left join fetch citaServicio.empleado where citaServicio.id =:id"
    )
    Optional<CitaServicio> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select citaServicio from CitaServicio citaServicio left join fetch citaServicio.mascota left join fetch citaServicio.empleado where citaServicio.mascota.cliente.perfil.user.login = ?#{authentication.name}"
    )
    List<CitaServicio> findByMascotaClientePerfilUserIsCurrentUser();
}
