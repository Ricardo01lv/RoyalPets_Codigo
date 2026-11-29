package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Mascota;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Mascota entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {}
