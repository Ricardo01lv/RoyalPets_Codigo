import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tipo-documento.reducer';

export const TipoDocumentoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const tipoDocumentoEntity = useAppSelector(state => state.tipoDocumento.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tipoDocumentoDetailsHeading">
          <Translate contentKey="royalPetsApp.tipoDocumento.detail.title">TipoDocumento</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{tipoDocumentoEntity.id}</dd>
          <dt>
            <span id="nombreTipo">
              <Translate contentKey="royalPetsApp.tipoDocumento.nombreTipo">Nombre Tipo</Translate>
            </span>
          </dt>
          <dd>{tipoDocumentoEntity.nombreTipo}</dd>
        </dl>
        <Button as={Link as any} to="/tipo-documento" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tipo-documento/${tipoDocumentoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default TipoDocumentoDetail;
