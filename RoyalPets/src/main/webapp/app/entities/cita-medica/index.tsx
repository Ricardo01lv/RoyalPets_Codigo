import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import CitaMedica from './cita-medica';
import CitaMedicaDeleteDialog from './cita-medica-delete-dialog';
import CitaMedicaDetail from './cita-medica-detail';
import CitaMedicaUpdate from './cita-medica-update';

const CitaMedicaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<CitaMedica />} />
    <Route path="new" element={<CitaMedicaUpdate />} />
    <Route path=":id">
      <Route index element={<CitaMedicaDetail />} />
      <Route path="edit" element={<CitaMedicaUpdate />} />
      <Route path="delete" element={<CitaMedicaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CitaMedicaRoutes;
