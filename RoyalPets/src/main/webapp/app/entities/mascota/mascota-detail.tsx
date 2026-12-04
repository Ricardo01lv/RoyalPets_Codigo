import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './mascota.reducer';

export const MascotaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const mascotaEntity = useAppSelector(state => state.mascota.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="mascotaDetailsHeading">
          <Translate contentKey="royalPetsApp.mascota.detail.title">Mascota</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.id}</dd>
          <dt>
            <span id="nombre">
              <Translate contentKey="royalPetsApp.mascota.nombre">Nombre</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.nombre}</dd>
          <dt>
            <span id="especie">
              <Translate contentKey="royalPetsApp.mascota.especie">Especie</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.especie}</dd>
          <dt>
            <span id="raza">
              <Translate contentKey="royalPetsApp.mascota.raza">Raza</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.raza}</dd>
          <dt>
            <span id="peso">
              <Translate contentKey="royalPetsApp.mascota.peso">Peso</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.peso}</dd>
          <dt>
            <span id="urlFoto">
              <Translate contentKey="royalPetsApp.mascota.urlFoto">Url Foto</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.urlFoto}</dd>
          <dt>
            <span id="fechaNacimiento">
              <Translate contentKey="royalPetsApp.mascota.fechaNacimiento">Fecha Nacimiento</Translate>
            </span>
          </dt>
          <dd>
            {mascotaEntity.fechaNacimiento ? (
              <TextFormat value={mascotaEntity.fechaNacimiento} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="genero">
              <Translate contentKey="royalPetsApp.mascota.genero">Genero</Translate>
            </span>
          </dt>
          <dd>{mascotaEntity.genero}</dd>
          <dt>
            <Translate contentKey="royalPetsApp.mascota.cliente">Cliente</Translate>
          </dt>
          <dd>{mascotaEntity.cliente ? mascotaEntity.cliente.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/mascota" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/mascota/${mascotaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default MascotaDetail;
