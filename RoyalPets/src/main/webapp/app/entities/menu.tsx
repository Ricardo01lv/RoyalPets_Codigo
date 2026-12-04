import React from 'react';
import { Translate } from 'react-jhipster';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EntitiesMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="asterisk" to="/tipo-documento">
        <Translate contentKey="global.menu.entities.tipoDocumento" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/perfil">
        <Translate contentKey="global.menu.entities.perfil" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/empleado">
        <Translate contentKey="global.menu.entities.empleado" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/veterinario">
        <Translate contentKey="global.menu.entities.veterinario" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/cliente">
        <Translate contentKey="global.menu.entities.cliente" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/servicio">
        <Translate contentKey="global.menu.entities.servicio" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/mascota">
        <Translate contentKey="global.menu.entities.mascota" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/cita-medica">
        <Translate contentKey="global.menu.entities.citaMedica" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/historial-clinico">
        <Translate contentKey="global.menu.entities.historialClinico" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/consulta">
        <Translate contentKey="global.menu.entities.consulta" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/tratamiento">
        <Translate contentKey="global.menu.entities.tratamiento" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/cita-servicio">
        <Translate contentKey="global.menu.entities.citaServicio" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/servicio-mascota">
        <Translate contentKey="global.menu.entities.servicioMascota" />
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
