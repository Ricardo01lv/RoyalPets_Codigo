import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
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
        <h2 data-cy="citaMedicaDetailsHeading">
          <Translate contentKey="royalPetsApp.citaMedica.detail.title">CitaMedica</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{citaMedicaEntity.id}</dd>
          <dt>
            <span id="fechaCita">
              <Translate contentKey="royalPetsApp.citaMedica.fechaCita">Fecha Cita</Translate>
            </span>
          </dt>
          <dd>
            {citaMedicaEntity.fechaCita ? (
              <TextFormat value={citaMedicaEntity.fechaCita} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="motivoCita">
              <Translate contentKey="royalPetsApp.citaMedica.motivoCita">Motivo Cita</Translate>
            </span>
          </dt>
          <dd>{citaMedicaEntity.motivoCita}</dd>
          <dt>
            <span id="horaInicio">
              <Translate contentKey="royalPetsApp.citaMedica.horaInicio">Hora Inicio</Translate>
            </span>
          </dt>
          <dd>{citaMedicaEntity.horaInicio}</dd>
          <dt>
            <span id="horaFin">
              <Translate contentKey="royalPetsApp.citaMedica.horaFin">Hora Fin</Translate>
            </span>
          </dt>
          <dd>{citaMedicaEntity.horaFin}</dd>
          <dt>
            <span id="estado">
              <Translate contentKey="royalPetsApp.citaMedica.estado">Estado</Translate>
            </span>
          </dt>
          <dd>{citaMedicaEntity.estado}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.citaMedica.mascota">Mascota</Translate>
          </dt>
          <dd>{citaMedicaEntity.mascota ? citaMedicaEntity.mascota.nombre : ''}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.citaMedica.veterinario">Veterinario</Translate>
          </dt>
          <dd>{citaMedicaEntity.veterinario ? citaMedicaEntity.veterinario.licenciaProfesional : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cita-medica" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/cita-medica/${citaMedicaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default CitaMedicaDetail;
