import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import ServicioMascota from './servicio-mascota';
import ServicioMascotaDeleteDialog from './servicio-mascota-delete-dialog';
import ServicioMascotaDetail from './servicio-mascota-detail';
import ServicioMascotaUpdate from './servicio-mascota-update';

const ServicioMascotaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<ServicioMascota />} />
    <Route path="new" element={<ServicioMascotaUpdate />} />
    <Route path=":id">
      <Route index element={<ServicioMascotaDetail />} />
      <Route path="edit" element={<ServicioMascotaUpdate />} />
      <Route path="delete" element={<ServicioMascotaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ServicioMascotaRoutes;
