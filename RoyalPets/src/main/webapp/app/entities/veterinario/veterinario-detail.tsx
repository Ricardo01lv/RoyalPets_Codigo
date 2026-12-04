import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './veterinario.reducer';

export const VeterinarioDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const veterinarioEntity = useAppSelector(state => state.veterinario.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="veterinarioDetailsHeading">
          <Translate contentKey="royalPetsApp.veterinario.detail.title">Veterinario</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.id}</dd>
          <dt>
            <span id="licenciaProfesional">
              <Translate contentKey="royalPetsApp.veterinario.licenciaProfesional">Licencia Profesional</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.licenciaProfesional}</dd>
          <dt>
            <span id="especialidad">
              <Translate contentKey="royalPetsApp.veterinario.especialidad">Especialidad</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.especialidad}</dd>
          <dt>
            <span id="estado">
              <Translate contentKey="royalPetsApp.veterinario.estado">Estado</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.estado}</dd>
          <dt>
            <span id="horaInicioJornada">
              <Translate contentKey="royalPetsApp.veterinario.horaInicioJornada">Hora Inicio Jornada</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.horaInicioJornada}</dd>
          <dt>
            <span id="horaFinJornada">
              <Translate contentKey="royalPetsApp.veterinario.horaFinJornada">Hora Fin Jornada</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.horaFinJornada}</dd>
          <dt>
            <span id="diasAtencion">
              <Translate contentKey="royalPetsApp.veterinario.diasAtencion">Dias Atencion</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.diasAtencion}</dd>
          <dt>
            <span id="duracionCita">
              <Translate contentKey="royalPetsApp.veterinario.duracionCita">Duracion Cita</Translate>
            </span>
          </dt>
          <dd>{veterinarioEntity.duracionCita}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.veterinario.perfil">Perfil</Translate>
          </dt>
          <dd>{veterinarioEntity.perfil ? veterinarioEntity.perfil.primerNombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/veterinario" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/veterinario/${veterinarioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default VeterinarioDetail;
