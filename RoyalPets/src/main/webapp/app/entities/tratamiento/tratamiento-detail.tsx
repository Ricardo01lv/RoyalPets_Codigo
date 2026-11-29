import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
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
        <h2 data-cy="tratamientoDetailsHeading">Tratamiento</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{tratamientoEntity.id}</dd>
          <dt>
            <span id="medicina">Medicina</span>
          </dt>
          <dd>{tratamientoEntity.medicina}</dd>
          <dt>
            <span id="indicaciones">Indicaciones</span>
          </dt>
          <dd>{tratamientoEntity.indicaciones}</dd>
          <dt>
            <span id="duracion">Duracion</span>
          </dt>
          <dd>{tratamientoEntity.duracion}</dd>
          <dt>
            <span id="observaciones">Observaciones</span>
          </dt>
          <dd>{tratamientoEntity.observaciones}</dd>
          <dt>Consulta</dt>
          <dd>{tratamientoEntity.consulta ? tratamientoEntity.consulta.fechaConsulta : ''}</dd>
        </dl>
        <Button as={Link as any} to="/tratamiento" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tratamiento/${tratamientoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default TratamientoDetail;
