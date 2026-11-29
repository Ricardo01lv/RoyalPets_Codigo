package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.ServicioMascota;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ServicioMascota entity.
 */
@Repository
public interface ServicioMascotaRepository extends JpaRepository<ServicioMascota, Long> {
    default Optional<ServicioMascota> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ServicioMascota> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ServicioMascota> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select servicioMascota from ServicioMascota servicioMascota left join fetch servicioMascota.servicio left join fetch servicioMascota.citaServicio",
        countQuery = "select count(servicioMascota) from ServicioMascota servicioMascota"
    )
    Page<ServicioMascota> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select servicioMascota from ServicioMascota servicioMascota left join fetch servicioMascota.servicio left join fetch servicioMascota.citaServicio"
    )
    List<ServicioMascota> findAllWithToOneRelationships();

    @Query(
        "select servicioMascota from ServicioMascota servicioMascota left join fetch servicioMascota.servicio left join fetch servicioMascota.citaServicio where servicioMascota.id =:id"
    )
    Optional<ServicioMascota> findOneWithToOneRelationships(@Param("id") Long id);
}
