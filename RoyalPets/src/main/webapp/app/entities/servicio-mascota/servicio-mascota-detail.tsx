import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './servicio-mascota.reducer';

export const ServicioMascotaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const servicioMascotaEntity = useAppSelector(state => state.servicioMascota.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="servicioMascotaDetailsHeading">
          <Translate contentKey="royalPetsApp.servicioMascota.detail.title">ServicioMascota</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{servicioMascotaEntity.id}</dd>
          <dt>
            <span id="fechaServicio">
              <Translate contentKey="royalPetsApp.servicioMascota.fechaServicio">Fecha Servicio</Translate>
            </span>
          </dt>
          <dd>
            {servicioMascotaEntity.fechaServicio ? (
              <TextFormat value={servicioMascotaEntity.fechaServicio} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="estado">
              <Translate contentKey="royalPetsApp.servicioMascota.estado">Estado</Translate>
            </span>
          </dt>
          <dd>{servicioMascotaEntity.estado}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.servicioMascota.servicio">Servicio</Translate>
          </dt>
          <dd>{servicioMascotaEntity.servicio ? servicioMascotaEntity.servicio.nombre : ''}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.servicioMascota.citaServicio">Cita Servicio</Translate>
          </dt>
          <dd>{servicioMascotaEntity.citaServicio ? servicioMascotaEntity.citaServicio.fechaCita : ''}</dd>
        </dl>
        <Button as={Link as any} to="/servicio-mascota" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/servicio-mascota/${servicioMascotaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ServicioMascotaDetail;
