import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './perfil.reducer';

export const PerfilDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const perfilEntity = useAppSelector(state => state.perfil.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="perfilDetailsHeading">Perfil</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{perfilEntity.id}</dd>
          <dt>
            <span id="telefono">Telefono</span>
          </dt>
          <dd>{perfilEntity.telefono}</dd>
          <dt>
            <span id="primerNombre">Primer Nombre</span>
          </dt>
          <dd>{perfilEntity.primerNombre}</dd>
          <dt>
            <span id="segundoNombre">Segundo Nombre</span>
          </dt>
          <dd>{perfilEntity.segundoNombre}</dd>
          <dt>
            <span id="primerApellido">Primer Apellido</span>
          </dt>
          <dd>{perfilEntity.primerApellido}</dd>
          <dt>
            <span id="segundoApellido">Segundo Apellido</span>
          </dt>
          <dd>{perfilEntity.segundoApellido}</dd>
          <dt>
            <span id="numeroDocumento">Numero Documento</span>
          </dt>
          <dd>{perfilEntity.numeroDocumento}</dd>
          <dt>User</dt>
          <dd>{perfilEntity.user ? perfilEntity.user.login : ''}</dd>
          <dt>Tipo Documento</dt>
          <dd>{perfilEntity.tipoDocumento ? perfilEntity.tipoDocumento.nombreTipo : ''}</dd>
        </dl>
        <Button as={Link as any} to="/perfil" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/perfil/${perfilEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default PerfilDetail;
