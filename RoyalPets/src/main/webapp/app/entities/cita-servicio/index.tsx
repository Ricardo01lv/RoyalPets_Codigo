import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CitaServicio from './cita-servicio';
import CitaServicioDeleteDialog from './cita-servicio-delete-dialog';
import CitaServicioDetail from './cita-servicio-detail';
import CitaServicioUpdate from './cita-servicio-update';

const CitaServicioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CitaServicio />} />
    <Route path="new" element={<CitaServicioUpdate />} />
    <Route path=":id">
      <Route index element={<CitaServicioDetail />} />
      <Route path="edit" element={<CitaServicioUpdate />} />
      <Route path="delete" element={<CitaServicioDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CitaServicioRoutes;
