import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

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
        <h2 data-cy="perfilDetailsHeading">
          <Translate contentKey="royalPetsApp.perfil.detail.title">Perfil</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.id}</dd>
          <dt>
            <span id="telefono">
              <Translate contentKey="royalPetsApp.perfil.telefono">Telefono</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.telefono}</dd>
          <dt>
            <span id="primerNombre">
              <Translate contentKey="royalPetsApp.perfil.primerNombre">Primer Nombre</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.primerNombre}</dd>
          <dt>
            <span id="segundoNombre">
              <Translate contentKey="royalPetsApp.perfil.segundoNombre">Segundo Nombre</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.segundoNombre}</dd>
          <dt>
            <span id="primerApellido">
              <Translate contentKey="royalPetsApp.perfil.primerApellido">Primer Apellido</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.primerApellido}</dd>
          <dt>
            <span id="segundoApellido">
              <Translate contentKey="royalPetsApp.perfil.segundoApellido">Segundo Apellido</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.segundoApellido}</dd>
          <dt>
            <span id="numeroDocumento">
              <Translate contentKey="royalPetsApp.perfil.numeroDocumento">Numero Documento</Translate>
            </span>
          </dt>
          <dd>{perfilEntity.numeroDocumento}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.perfil.user">User</Translate>
          </dt>
          <dd>{perfilEntity.user ? perfilEntity.user.login : ''}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.perfil.tipoDocumento">Tipo Documento</Translate>
          </dt>
          <dd>{perfilEntity.tipoDocumento ? perfilEntity.tipoDocumento.nombreTipo : ''}</dd>
        </dl>
        <Button as={Link as any} to="/perfil" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/perfil/${perfilEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default PerfilDetail;
