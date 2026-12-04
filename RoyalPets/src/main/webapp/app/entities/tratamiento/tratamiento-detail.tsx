import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tratamiento.reducer';

export const TratamientoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tratamientoEntity = useAppSelector(state => state.tratamiento.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tratamientoDetailsHeading">
          <Translate contentKey="royalPetsApp.tratamiento.detail.title">Tratamiento</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{tratamientoEntity.id}</dd>
          <dt>
            <span id="medicina">
              <Translate contentKey="royalPetsApp.tratamiento.medicina">Medicina</Translate>
            </span>
          </dt>
          <dd>{tratamientoEntity.medicina}</dd>
          <dt>
            <span id="indicaciones">
              <Translate contentKey="royalPetsApp.tratamiento.indicaciones">Indicaciones</Translate>
            </span>
          </dt>
          <dd>{tratamientoEntity.indicaciones}</dd>
          <dt>
            <span id="duracion">
              <Translate contentKey="royalPetsApp.tratamiento.duracion">Duracion</Translate>
            </span>
          </dt>
          <dd>{tratamientoEntity.duracion}</dd>
          <dt>
            <span id="observaciones">
              <Translate contentKey="royalPetsApp.tratamiento.observaciones">Observaciones</Translate>
            </span>
          </dt>
          <dd>{tratamientoEntity.observaciones}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.tratamiento.consulta">Consulta</Translate>
          </dt>
          <dd>{tratamientoEntity.consulta ? tratamientoEntity.consulta.fechaConsulta : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tratamiento" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tratamiento/${tratamientoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default TratamientoDetail;
