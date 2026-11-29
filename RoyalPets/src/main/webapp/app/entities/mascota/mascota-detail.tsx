import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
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
        <h2 data-cy="mascotaDetailsHeading">Mascota</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{mascotaEntity.id}</dd>
          <dt>
            <span id="nombre">Nombre</span>
          </dt>
          <dd>{mascotaEntity.nombre}</dd>
          <dt>
            <span id="especie">Especie</span>
          </dt>
          <dd>{mascotaEntity.especie}</dd>
          <dt>
            <span id="raza">Raza</span>
          </dt>
          <dd>{mascotaEntity.raza}</dd>
          <dt>
            <span id="peso">Peso</span>
          </dt>
          <dd>{mascotaEntity.peso}</dd>
          <dt>
            <span id="urlFoto">Url Foto</span>
          </dt>
          <dd>{mascotaEntity.urlFoto}</dd>
          <dt>
            <span id="fechaNacimiento">Fecha Nacimiento</span>
          </dt>
          <dd>
            {mascotaEntity.fechaNacimiento ? (
              <TextFormat value={mascotaEntity.fechaNacimiento} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="genero">Genero</span>
          </dt>
          <dd>{mascotaEntity.genero}</dd>
          <dt>Cliente</dt>
          <dd>{mascotaEntity.cliente ? mascotaEntity.cliente.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/mascota" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/mascota/${mascotaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default MascotaDetail;
