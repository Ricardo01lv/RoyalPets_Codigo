package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Tratamiento;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Tratamiento entity.
 */
@Repository
public interface TratamientoRepository extends JpaRepository<Tratamiento, Long> {
    default Optional<Tratamiento> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Tratamiento> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Tratamiento> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tratamiento from Tratamiento tratamiento left join fetch tratamiento.consulta",
        countQuery = "select count(tratamiento) from Tratamiento tratamiento"
    )
    Page<Tratamiento> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tratamiento from Tratamiento tratamiento left join fetch tratamiento.consulta")
    List<Tratamiento> findAllWithToOneRelationships();

    @Query("select tratamiento from Tratamiento tratamiento left join fetch tratamiento.consulta where tratamiento.id =:id")
    Optional<Tratamiento> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select tratamiento from Tratamiento tratamiento left join fetch tratamiento.consulta where tratamiento.consulta.historialClinico.mascota.cliente.perfil.user.login = ?#{authentication.name}"
    )
    List<Tratamiento> findByConsultaHistorialClinicoMascotaClientePerfilUserIsCurrentUser();
}
