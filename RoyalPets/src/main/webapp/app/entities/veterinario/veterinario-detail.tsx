import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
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
        <h2 data-cy="veterinarioDetailsHeading">Veterinario</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{veterinarioEntity.id}</dd>
          <dt>
            <span id="licenciaProfesional">Licencia Profesional</span>
          </dt>
          <dd>{veterinarioEntity.licenciaProfesional}</dd>
          <dt>
            <span id="especialidad">Especialidad</span>
          </dt>
          <dd>{veterinarioEntity.especialidad}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{veterinarioEntity.estado}</dd>
          <dt>
            <span id="horaInicioJornada">Hora Inicio Jornada</span>
          </dt>
          <dd>{veterinarioEntity.horaInicioJornada}</dd>
          <dt>
            <span id="horaFinJornada">Hora Fin Jornada</span>
          </dt>
          <dd>{veterinarioEntity.horaFinJornada}</dd>
          <dt>
            <span id="diasAtencion">Dias Atencion</span>
          </dt>
          <dd>{veterinarioEntity.diasAtencion}</dd>
          <dt>
            <span id="duracionCita">Duracion Cita</span>
          </dt>
          <dd>{veterinarioEntity.duracionCita}</dd>
          <dt>Perfil</dt>
          <dd>{veterinarioEntity.perfil ? veterinarioEntity.perfil.primerNombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/veterinario" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/veterinario/${veterinarioEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default VeterinarioDetail;
