import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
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
        <h2 data-cy="historialClinicoDetailsHeading">
          <Translate contentKey="royalPetsApp.historialClinico.detail.title">HistorialClinico</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{historialClinicoEntity.id}</dd>
          <dt>
            <span id="fechaCreacion">
              <Translate contentKey="royalPetsApp.historialClinico.fechaCreacion">Fecha Creacion</Translate>
            </span>
          </dt>
          <dd>
            {historialClinicoEntity.fechaCreacion ? (
              <TextFormat value={historialClinicoEntity.fechaCreacion} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="observaciones">
              <Translate contentKey="royalPetsApp.historialClinico.observaciones">Observaciones</Translate>
            </span>
          </dt>
          <dd>{historialClinicoEntity.observaciones}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.historialClinico.mascota">Mascota</Translate>
          </dt>
          <dd>{historialClinicoEntity.mascota ? historialClinicoEntity.mascota.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/historial-clinico" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/historial-clinico/${historialClinicoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default HistorialClinicoDetail;
