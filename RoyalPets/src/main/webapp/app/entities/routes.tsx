import React from 'react';
import { Route } from 'react-router';

import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';
import { Authority } from 'app/shared/jhipster/constants';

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
        <Route
          path="/tipo-documento/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN]}>
              <TipoDocumento />
            </PrivateRoute>
          }
        />
        <Route
          path="/perfil/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO, Authority.VETERINARIO]}>
              <Perfil />
            </PrivateRoute>
          }
        />
        <Route
          path="/empleado/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.EMPLEADO]}>
              <Empleado />
            </PrivateRoute>
          }
        />
        <Route
          path="/veterinario/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO, Authority.VETERINARIO]}>
              <Veterinario />
            </PrivateRoute>
          }
        />
        <Route
          path="/cliente/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN]}>
              <Cliente />
            </PrivateRoute>
          }
        />
        <Route
          path="/servicio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO, Authority.VETERINARIO]}>
              <Servicio />
            </PrivateRoute>
          }
        />
        <Route
          path="/mascota/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO, Authority.VETERINARIO]}>
              <Mascota />
            </PrivateRoute>
          }
        />
        <Route
          path="/cita-medica/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO, Authority.VETERINARIO]}>
              <CitaMedica />
            </PrivateRoute>
          }
        />
        <Route
          path="/historial-clinico/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.VETERINARIO]}>
              <HistorialClinico />
            </PrivateRoute>
          }
        />
        <Route
          path="/consulta/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.VETERINARIO]}>
              <Consulta />
            </PrivateRoute>
          }
        />
        <Route
          path="/tratamiento/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.VETERINARIO]}>
              <Tratamiento />
            </PrivateRoute>
          }
        />
        <Route
          path="/cita-servicio/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO]}>
              <CitaServicio />
            </PrivateRoute>
          }
        />
        <Route
          path="/servicio-mascota/*"
          element={
            <PrivateRoute hasAnyAuthorities={[Authority.ADMIN, Authority.CLIENTE, Authority.EMPLEADO]}>
              <ServicioMascota />
            </PrivateRoute>
          }
        />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
