import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './servicio.reducer';

export const ServicioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const servicioEntity = useAppSelector(state => state.servicio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="servicioDetailsHeading">
          <Translate contentKey="royalPetsApp.servicio.detail.title">Servicio</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{servicioEntity.id}</dd>
          <dt>
            <span id="nombre">
              <Translate contentKey="royalPetsApp.servicio.nombre">Nombre</Translate>
            </span>
          </dt>
          <dd>{servicioEntity.nombre}</dd>
          <dt>
            <span id="descripcion">
              <Translate contentKey="royalPetsApp.servicio.descripcion">Descripcion</Translate>
            </span>
          </dt>
          <dd>{servicioEntity.descripcion}</dd>
          <dt>
            <span id="precio">
              <Translate contentKey="royalPetsApp.servicio.precio">Precio</Translate>
            </span>
          </dt>
          <dd>{servicioEntity.precio}</dd>
          <dt>
            <span id="estado">
              <Translate contentKey="royalPetsApp.servicio.estado">Estado</Translate>
            </span>
          </dt>
          <dd>{servicioEntity.estado}</dd>
        </dl>
        <Button as={Link as any} to="/servicio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/servicio/${servicioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ServicioDetail;
