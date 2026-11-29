import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Perfil from './perfil';
import PerfilDeleteDialog from './perfil-delete-dialog';
import PerfilDetail from './perfil-detail';
import PerfilUpdate from './perfil-update';

const PerfilRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Perfil />} />
    <Route path="new" element={<PerfilUpdate />} />
    <Route path=":id">
      <Route index element={<PerfilDetail />} />
      <Route path="edit" element={<PerfilUpdate />} />
      <Route path="delete" element={<PerfilDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default PerfilRoutes;
