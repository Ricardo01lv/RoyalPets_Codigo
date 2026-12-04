import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getMascotas } from 'app/entities/mascota/mascota.reducer';
import { getEntities as getVeterinarios } from 'app/entities/veterinario/veterinario.reducer';
import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';

import { createEntity, getEntity, reset, updateEntity } from './cita-medica.reducer';

export const CitaMedicaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const mascotas = useAppSelector(state => state.mascota.entities);
  const veterinarios = useAppSelector(state => state.veterinario.entities);
  const citaMedicaEntity = useAppSelector(state => state.citaMedica.entity);
  const loading = useAppSelector(state => state.citaMedica.loading);
  const updating = useAppSelector(state => state.citaMedica.updating);
  const updateSuccess = useAppSelector(state => state.citaMedica.updateSuccess);
  const estadoAgendaValues = Object.keys(EstadoAgenda);

  const handleClose = () => {
    navigate(`/cita-medica${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getMascotas({}));
    dispatch(getVeterinarios({}));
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
      ...citaMedicaEntity,
      ...values,
      mascota: mascotas.find(it => it.id.toString() === values.mascota?.toString()),
      veterinario: veterinarios.find(it => it.id.toString() === values.veterinario?.toString()),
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
          estado: 'PROGRAMADA',
          ...citaMedicaEntity,
          mascota: citaMedicaEntity?.mascota?.id,
          veterinario: citaMedicaEntity?.veterinario?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.citaMedica.home.createOrEditLabel" data-cy="CitaMedicaCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.citaMedica.home.createOrEditLabel">Create or edit a CitaMedica</Translate>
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
                  id="cita-medica-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.citaMedica.fechaCita')}
                id="cita-medica-fechaCita"
                name="fechaCita"
                data-cy="fechaCita"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaMedica.motivoCita')}
                id="cita-medica-motivoCita"
                name="motivoCita"
                data-cy="motivoCita"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 150, message: translate('entity.validation.maxlength', { max: 150 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaMedica.horaInicio')}
                id="cita-medica-horaInicio"
                name="horaInicio"
                data-cy="horaInicio"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaMedica.horaFin')}
                id="cita-medica-horaFin"
                name="horaFin"
                data-cy="horaFin"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaMedica.estado')}
                id="cita-medica-estado"
                name="estado"
                data-cy="estado"
                type="select"
              >
                {estadoAgendaValues.map(estadoAgenda => (
                  <option value={estadoAgenda} key={estadoAgenda}>
                    {translate(`royalPetsApp.EstadoAgenda.${estadoAgenda}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                id="cita-medica-mascota"
                name="mascota"
                data-cy="mascota"
                label={translate('royalPetsApp.citaMedica.mascota')}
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
              <ValidatedField
                id="cita-medica-veterinario"
                name="veterinario"
                data-cy="veterinario"
                label={translate('royalPetsApp.citaMedica.veterinario')}
                type="select"
                required
              >
                <option value="" key="0" />
                {veterinarios
                  ? veterinarios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.licenciaProfesional}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/cita-medica" replace variant="info">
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

export default CitaMedicaUpdate;
