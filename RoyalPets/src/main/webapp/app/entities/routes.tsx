import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import CitaMedica from './cita-medica';
import CitaServicio from './cita-servicio';
import Cliente from './cliente';
import Consulta from './consulta';
import Empleado from './empleado';
import HistorialClinico from './historial-clinico';
import Mascota from './mascota';
import Perfil from './perfil';
import Servicio from './servicio';
import ServicioMascota from './servicio-mascota';
import TipoDocumento from './tipo-documento';
import Tratamiento from './tratamiento';
import Veterinario from './veterinario';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={<TipoDocumento />} />
        <Route path="/perfil/*" element={<Perfil />} />
        <Route path="/empleado/*" element={<Empleado />} />
        <Route path="/veterinario/*" element={<Veterinario />} />
        <Route path="/cliente/*" element={<Cliente />} />
        <Route path="/servicio/*" element={<Servicio />} />
        <Route path="/mascota/*" element={<Mascota />} />
        <Route path="/cita-medica/*" element={<CitaMedica />} />
        <Route path="/historial-clinico/*" element={<HistorialClinico />} />
        <Route path="/consulta/*" element={<Consulta />} />
        <Route path="/tratamiento/*" element={<Tratamiento />} />
        <Route path="/cita-servicio/*" element={<CitaServicio />} />
        <Route path="/servicio-mascota/*" element={<ServicioMascota />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
