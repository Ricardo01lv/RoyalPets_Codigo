import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './consulta.reducer';

export const ConsultaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const consultaEntity = useAppSelector(state => state.consulta.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="consultaDetailsHeading">
          <Translate contentKey="royalPetsApp.consulta.detail.title">Consulta</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{consultaEntity.id}</dd>
          <dt>
            <span id="sintomas">
              <Translate contentKey="royalPetsApp.consulta.sintomas">Sintomas</Translate>
            </span>
          </dt>
          <dd>{consultaEntity.sintomas}</dd>
          <dt>
            <span id="diagnostico">
              <Translate contentKey="royalPetsApp.consulta.diagnostico">Diagnostico</Translate>
            </span>
          </dt>
          <dd>{consultaEntity.diagnostico}</dd>
          <dt>
            <span id="notas">
              <Translate contentKey="royalPetsApp.consulta.notas">Notas</Translate>
            </span>
          </dt>
          <dd>{consultaEntity.notas}</dd>
          <dt>
            <span id="fechaConsulta">
              <Translate contentKey="royalPetsApp.consulta.fechaConsulta">Fecha Consulta</Translate>
            </span>
          </dt>
          <dd>
            {consultaEntity.fechaConsulta ? <TextFormat value={consultaEntity.fechaConsulta} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <Translate contentKey="royalPetsApp.consulta.citaMedica">Cita Medica</Translate>
          </dt>
          <dd>{consultaEntity.citaMedica ? consultaEntity.citaMedica.fechaCita : ''}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.consulta.historialClinico">Historial Clinico</Translate>
          </dt>
          <dd>{consultaEntity.historialClinico ? consultaEntity.historialClinico.fechaCreacion : ''}</dd>
        </dl>
        <Button as={Link as any} to="/consulta" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/consulta/${consultaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ConsultaDetail;
