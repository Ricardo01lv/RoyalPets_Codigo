package com.mycompany.royalpets.repository;

import com.mycompany.royalpets.domain.Mascota;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

@SuppressWarnings("unused")
@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    @Query("select mascota from Mascota mascota where mascota.cliente.perfil.user.login = ?#{authentication.name}")
    List<Mascota> findByClientePerfilUserIsCurrentUser();
}

