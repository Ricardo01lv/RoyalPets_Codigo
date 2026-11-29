import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './cita-servicio.reducer';

export const CitaServicioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const citaServicioEntity = useAppSelector(state => state.citaServicio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="citaServicioDetailsHeading">Cita Servicio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{citaServicioEntity.id}</dd>
          <dt>
            <span id="fechaCita">Fecha Cita</span>
          </dt>
          <dd>
            {citaServicioEntity.fechaCita ? (
              <TextFormat value={citaServicioEntity.fechaCita} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="horaCita">Hora Cita</span>
          </dt>
          <dd>{citaServicioEntity.horaCita}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{citaServicioEntity.estado}</dd>
          <dt>Mascota</dt>
          <dd>{citaServicioEntity.mascota ? citaServicioEntity.mascota.nombre : ''}</dd>
          <dt>Empleado</dt>
          <dd>{citaServicioEntity.empleado ? citaServicioEntity.empleado.codigoEmpleado : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cita-servicio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/cita-servicio/${citaServicioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CitaServicioDetail;
