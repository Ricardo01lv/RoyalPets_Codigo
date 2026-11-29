import React from 'react';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EntitiesMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="asterisk" to="/tipo-documento">
        Tipo Documento
      </MenuItem>
      <MenuItem icon="asterisk" to="/perfil">
        Perfil
      </MenuItem>
      <MenuItem icon="asterisk" to="/empleado">
        Empleado
      </MenuItem>
      <MenuItem icon="asterisk" to="/veterinario">
        Veterinario
      </MenuItem>
      <MenuItem icon="asterisk" to="/cliente">
        Cliente
      </MenuItem>
      <MenuItem icon="asterisk" to="/servicio">
        Servicio
      </MenuItem>
      <MenuItem icon="asterisk" to="/mascota">
        Mascota
      </MenuItem>
      <MenuItem icon="asterisk" to="/cita-medica">
        Cita Medica
      </MenuItem>
      <MenuItem icon="asterisk" to="/historial-clinico">
        Historial Clinico
      </MenuItem>
      <MenuItem icon="asterisk" to="/consulta">
        Consulta
      </MenuItem>
      <MenuItem icon="asterisk" to="/tratamiento">
        Tratamiento
      </MenuItem>
      <MenuItem icon="asterisk" to="/cita-servicio">
        Cita Servicio
      </MenuItem>
      <MenuItem icon="asterisk" to="/servicio-mascota">
        Servicio Mascota
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
