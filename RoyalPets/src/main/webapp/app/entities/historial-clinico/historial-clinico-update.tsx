import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getMascotas } from 'app/entities/mascota/mascota.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './historial-clinico.reducer';

export const HistorialClinicoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const mascotas = useAppSelector(state => state.mascota.entities);
  const historialClinicoEntity = useAppSelector(state => state.historialClinico.entity);
  const loading = useAppSelector(state => state.historialClinico.loading);
  const updating = useAppSelector(state => state.historialClinico.updating);
  const updateSuccess = useAppSelector(state => state.historialClinico.updateSuccess);

  const handleClose = () => {
    navigate(`/historial-clinico${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getMascotas({}));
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
    values.fechaCreacion = convertDateTimeToServer(values.fechaCreacion);

    const entity = {
      ...historialClinicoEntity,
      ...values,
      mascota: mascotas.find(it => it.id.toString() === values.mascota?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {
          fechaCreacion: displayDefaultDateTime(),
        }
      : {
          ...historialClinicoEntity,
          fechaCreacion: convertDateTimeFromServer(historialClinicoEntity.fechaCreacion),
          mascota: historialClinicoEntity?.mascota?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.historialClinico.home.createOrEditLabel" data-cy="HistorialClinicoCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.historialClinico.home.createOrEditLabel">Create or edit a HistorialClinico</Translate>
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
                  id="historial-clinico-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.historialClinico.fechaCreacion')}
                id="historial-clinico-fechaCreacion"
                name="fechaCreacion"
                data-cy="fechaCreacion"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.historialClinico.observaciones')}
                id="historial-clinico-observaciones"
                name="observaciones"
                data-cy="observaciones"
                type="textarea"
              />
              <ValidatedField
                id="historial-clinico-mascota"
                name="mascota"
                data-cy="mascota"
                label={translate('royalPetsApp.historialClinico.mascota')}
                type="select"
                required
              >
                <option value="" key="0" />
                {mascotas
                  ? mascotas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/historial-clinico" replace variant="info">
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

export default HistorialClinicoUpdate;
