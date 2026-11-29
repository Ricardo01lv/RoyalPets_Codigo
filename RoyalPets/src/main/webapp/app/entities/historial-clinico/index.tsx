import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import HistorialClinico from './historial-clinico';
import HistorialClinicoDeleteDialog from './historial-clinico-delete-dialog';
import HistorialClinicoDetail from './historial-clinico-detail';
import HistorialClinicoUpdate from './historial-clinico-update';

const HistorialClinicoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<HistorialClinico />} />
    <Route path="new" element={<HistorialClinicoUpdate />} />
    <Route path=":id">
      <Route index element={<HistorialClinicoDetail />} />
      <Route path="edit" element={<HistorialClinicoUpdate />} />
      <Route path="delete" element={<HistorialClinicoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default HistorialClinicoRoutes;
