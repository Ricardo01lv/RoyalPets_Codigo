import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getConsultas } from 'app/entities/consulta/consulta.reducer';

import { createEntity, getEntity, reset, updateEntity } from './tratamiento.reducer';

export const TratamientoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const consultas = useAppSelector(state => state.consulta.entities);
  const tratamientoEntity = useAppSelector(state => state.tratamiento.entity);
  const loading = useAppSelector(state => state.tratamiento.loading);
  const updating = useAppSelector(state => state.tratamiento.updating);
  const updateSuccess = useAppSelector(state => state.tratamiento.updateSuccess);

  const handleClose = () => {
    navigate(`/tratamiento${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getConsultas({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }

    const entity = {
      ...tratamientoEntity,
      ...values,
      consulta: consultas.find(it => it.id.toString() === values.consulta?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          ...tratamientoEntity,
          consulta: tratamientoEntity?.consulta?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.tratamiento.home.createOrEditLabel" data-cy="TratamientoCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.tratamiento.home.createOrEditLabel">Create or edit a Tratamiento</Translate>
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField
                  name="id"
                  required
                  readOnly
                  id="tratamiento-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.tratamiento.medicina')}
                id="tratamiento-medicina"
                name="medicina"
                data-cy="medicina"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 150, message: translate('entity.validation.maxlength', { max: 150 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.tratamiento.indicaciones')}
                id="tratamiento-indicaciones"
                name="indicaciones"
                data-cy="indicaciones"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 200, message: translate('entity.validation.maxlength', { max: 200 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.tratamiento.duracion')}
                id="tratamiento-duracion"
                name="duracion"
                data-cy="duracion"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 100, message: translate('entity.validation.maxlength', { max: 100 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.tratamiento.observaciones')}
                id="tratamiento-observaciones"
                name="observaciones"
                data-cy="observaciones"
                type="textarea"
              />
              <ValidatedField
                id="tratamiento-consulta"
                name="consulta"
                data-cy="consulta"
                label={translate('royalPetsApp.tratamiento.consulta')}
                type="select"
                required
              >
                <option value="" key="0" />
                {consultas
                  ? consultas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.fechaConsulta}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/tratamiento" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">
                  <Translate contentKey="entity.action.back">Back</Translate>
                </span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp;
                <Translate contentKey="entity.action.save">Save</Translate>
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default TratamientoUpdate;
