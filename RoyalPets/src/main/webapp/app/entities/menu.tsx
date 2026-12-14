import React from 'react';
import { Translate } from 'react-jhipster';

import MenuItem from 'app/shared/layout/menus/menu-item';
import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';

const EntitiesMenu = () => {
  const authorities = useAppSelector(state => state.authentication.account.authorities);

  const isAdmin = hasAnyAuthority(authorities, [Authority.ADMIN]);
  const isCliente = hasAnyAuthority(authorities, [Authority.CLIENTE]);
  const isEmpleado = hasAnyAuthority(authorities, [Authority.EMPLEADO]);
  const isVeterinario = hasAnyAuthority(authorities, [Authority.VETERINARIO]);

  return (
    <>
      {/* prettier-ignore */}
      {isAdmin && (
        <MenuItem icon="asterisk" to="/tipo-documento">
          <Translate contentKey="global.menu.entities.tipoDocumento" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
        <MenuItem icon="asterisk" to="/perfil">
          <Translate contentKey="global.menu.entities.perfil" />
        </MenuItem>
      )}
      {(isAdmin || isEmpleado) && (
        <MenuItem icon="asterisk" to="/empleado">
          <Translate contentKey="global.menu.entities.empleado" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
        <MenuItem icon="asterisk" to="/veterinario">
          <Translate contentKey="global.menu.entities.veterinario" />
        </MenuItem>
      )}
      {isAdmin && (
        <MenuItem icon="asterisk" to="/cliente">
          <Translate contentKey="global.menu.entities.cliente" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
        <MenuItem icon="asterisk" to="/servicio">
          <Translate contentKey="global.menu.entities.servicio" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
        <MenuItem icon="asterisk" to="/mascota">
          <Translate contentKey="global.menu.entities.mascota" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
        <MenuItem icon="asterisk" to="/cita-medica">
          <Translate contentKey="global.menu.entities.citaMedica" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isVeterinario) && (
        <MenuItem icon="asterisk" to="/historial-clinico">
          <Translate contentKey="global.menu.entities.historialClinico" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isVeterinario) && (
        <MenuItem icon="asterisk" to="/consulta">
          <Translate contentKey="global.menu.entities.consulta" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isVeterinario) && (
        <MenuItem icon="asterisk" to="/tratamiento">
          <Translate contentKey="global.menu.entities.tratamiento" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado) && (
        <MenuItem icon="asterisk" to="/cita-servicio">
          <Translate contentKey="global.menu.entities.citaServicio" />
        </MenuItem>
      )}
      {(isAdmin || isCliente || isEmpleado) && (
        <MenuItem icon="asterisk" to="/servicio-mascota">
          <Translate contentKey="global.menu.entities.servicioMascota" />
        </MenuItem>
      )}
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
