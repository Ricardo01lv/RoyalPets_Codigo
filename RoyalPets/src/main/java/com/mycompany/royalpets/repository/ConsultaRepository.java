package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Consulta;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Consulta entity.
 */
@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    default Optional<Consulta> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Consulta> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Consulta> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select consulta from Consulta consulta left join fetch consulta.citaMedica left join fetch consulta.historialClinico",
        countQuery = "select count(consulta) from Consulta consulta"
    )
    Page<Consulta> findAllWithToOneRelationships(Pageable pageable);

    @Query("select consulta from Consulta consulta left join fetch consulta.citaMedica left join fetch consulta.historialClinico")
    List<Consulta> findAllWithToOneRelationships();

    @Query(
        "select consulta from Consulta consulta left join fetch consulta.citaMedica left join fetch consulta.historialClinico where consulta.id =:id"
    )
    Optional<Consulta> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select consulta from Consulta consulta left join fetch consulta.citaMedica left join fetch consulta.historialClinico where consulta.historialClinico.mascota.cliente.perfil.user.login = ?#{authentication.name}"
    )
    List<Consulta> findByHistorialClinicoMascotaClientePerfilUserIsCurrentUser();
}
