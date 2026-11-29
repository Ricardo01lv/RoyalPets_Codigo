import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Consulta from './consulta';
import ConsultaDeleteDialog from './consulta-delete-dialog';
import ConsultaDetail from './consulta-detail';
import ConsultaUpdate from './consulta-update';

const ConsultaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Consulta />} />
    <Route path="new" element={<ConsultaUpdate />} />
    <Route path=":id">
      <Route index element={<ConsultaDetail />} />
      <Route path="edit" element={<ConsultaUpdate />} />
      <Route path="delete" element={<ConsultaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ConsultaRoutes;
