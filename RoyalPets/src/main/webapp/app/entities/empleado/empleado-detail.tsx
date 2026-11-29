import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './empleado.reducer';

export const EmpleadoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const empleadoEntity = useAppSelector(state => state.empleado.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="empleadoDetailsHeading">Empleado</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{empleadoEntity.id}</dd>
          <dt>
            <span id="codigoEmpleado">Codigo Empleado</span>
          </dt>
          <dd>{empleadoEntity.codigoEmpleado}</dd>
          <dt>
            <span id="cargo">Cargo</span>
          </dt>
          <dd>{empleadoEntity.cargo}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{empleadoEntity.estado}</dd>
          <dt>Perfil</dt>
          <dd>{empleadoEntity.perfil ? empleadoEntity.perfil.primerNombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/empleado" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/empleado/${empleadoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default EmpleadoDetail;
