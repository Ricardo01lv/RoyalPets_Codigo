import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCitaMedicas } from 'app/entities/cita-medica/cita-medica.reducer';
import { getEntities as getHistorialClinicos } from 'app/entities/historial-clinico/historial-clinico.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './consulta.reducer';

export const ConsultaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const citaMedicas = useAppSelector(state => state.citaMedica.entities);
  const historialClinicos = useAppSelector(state => state.historialClinico.entities);
  const consultaEntity = useAppSelector(state => state.consulta.entity);
  const loading = useAppSelector(state => state.consulta.loading);
  const updating = useAppSelector(state => state.consulta.updating);
  const updateSuccess = useAppSelector(state => state.consulta.updateSuccess);

  const handleClose = () => {
    navigate(`/consulta${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getCitaMedicas({}));
    dispatch(getHistorialClinicos({}));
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
    values.fechaConsulta = convertDateTimeToServer(values.fechaConsulta);

    const entity = {
      ...consultaEntity,
      ...values,
      citaMedica: citaMedicas.find(it => it.id.toString() === values.citaMedica?.toString()),
      historialClinico: historialClinicos.find(it => it.id.toString() === values.historialClinico?.toString()),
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
          fechaConsulta: displayDefaultDateTime(),
        }
      : {
          ...consultaEntity,
          fechaConsulta: convertDateTimeFromServer(consultaEntity.fechaConsulta),
          citaMedica: consultaEntity?.citaMedica?.id,
          historialClinico: consultaEntity?.historialClinico?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.consulta.home.createOrEditLabel" data-cy="ConsultaCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.consulta.home.createOrEditLabel">Create or edit a Consulta</Translate>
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
                  id="consulta-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.consulta.sintomas')}
                id="consulta-sintomas"
                name="sintomas"
                data-cy="sintomas"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 200, message: translate('entity.validation.maxlength', { max: 200 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.consulta.diagnostico')}
                id="consulta-diagnostico"
                name="diagnostico"
                data-cy="diagnostico"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 250, message: translate('entity.validation.maxlength', { max: 250 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.consulta.notas')}
                id="consulta-notas"
                name="notas"
                data-cy="notas"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 100, message: translate('entity.validation.maxlength', { max: 100 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.consulta.fechaConsulta')}
                id="consulta-fechaConsulta"
                name="fechaConsulta"
                data-cy="fechaConsulta"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                id="consulta-citaMedica"
                name="citaMedica"
                data-cy="citaMedica"
                label={translate('royalPetsApp.consulta.citaMedica')}
                type="select"
                required
              >
                <option value="" key="0" />
                {citaMedicas
                  ? citaMedicas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.fechaCita}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <ValidatedField
                id="consulta-historialClinico"
                name="historialClinico"
                data-cy="historialClinico"
                label={translate('royalPetsApp.consulta.historialClinico')}
                type="select"
                required
              >
                <option value="" key="0" />
                {historialClinicos
                  ? historialClinicos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.fechaCreacion}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/consulta" replace variant="info">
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

export default ConsultaUpdate;
