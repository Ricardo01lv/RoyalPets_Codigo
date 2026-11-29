import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './historial-clinico.reducer';

export const HistorialClinicoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const historialClinicoEntity = useAppSelector(state => state.historialClinico.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="historialClinicoDetailsHeading">Historial Clinico</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{historialClinicoEntity.id}</dd>
          <dt>
            <span id="fechaCreacion">Fecha Creacion</span>
          </dt>
          <dd>
            {historialClinicoEntity.fechaCreacion ? (
              <TextFormat value={historialClinicoEntity.fechaCreacion} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="observaciones">Observaciones</span>
          </dt>
          <dd>{historialClinicoEntity.observaciones}</dd>
          <dt>Mascota</dt>
          <dd>{historialClinicoEntity.mascota ? historialClinicoEntity.mascota.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/historial-clinico" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/historial-clinico/${historialClinicoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default HistorialClinicoDetail;
