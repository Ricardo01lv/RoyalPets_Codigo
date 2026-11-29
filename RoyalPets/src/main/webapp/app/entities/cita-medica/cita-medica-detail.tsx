import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './cita-medica.reducer';

export const CitaMedicaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const citaMedicaEntity = useAppSelector(state => state.citaMedica.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="citaMedicaDetailsHeading">Cita Medica</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{citaMedicaEntity.id}</dd>
          <dt>
            <span id="fechaCita">Fecha Cita</span>
          </dt>
          <dd>
            {citaMedicaEntity.fechaCita ? (
              <TextFormat value={citaMedicaEntity.fechaCita} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="motivoCita">Motivo Cita</span>
          </dt>
          <dd>{citaMedicaEntity.motivoCita}</dd>
          <dt>
            <span id="horaInicio">Hora Inicio</span>
          </dt>
          <dd>{citaMedicaEntity.horaInicio}</dd>
          <dt>
            <span id="horaFin">Hora Fin</span>
          </dt>
          <dd>{citaMedicaEntity.horaFin}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{citaMedicaEntity.estado}</dd>
          <dt>Mascota</dt>
          <dd>{citaMedicaEntity.mascota ? citaMedicaEntity.mascota.nombre : ''}</dd>
          <dt>Veterinario</dt>
          <dd>{citaMedicaEntity.veterinario ? citaMedicaEntity.veterinario.licenciaProfesional : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cita-medica" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/cita-medica/${citaMedicaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default CitaMedicaDetail;
