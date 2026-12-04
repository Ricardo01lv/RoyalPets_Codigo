import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCitaServicios } from 'app/entities/cita-servicio/cita-servicio.reducer';
import { getEntities as getServicios } from 'app/entities/servicio/servicio.reducer';
import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './servicio-mascota.reducer';

export const ServicioMascotaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const servicios = useAppSelector(state => state.servicio.entities);
  const citaServicios = useAppSelector(state => state.citaServicio.entities);
  const servicioMascotaEntity = useAppSelector(state => state.servicioMascota.entity);
  const loading = useAppSelector(state => state.servicioMascota.loading);
  const updating = useAppSelector(state => state.servicioMascota.updating);
  const updateSuccess = useAppSelector(state => state.servicioMascota.updateSuccess);
  const estadoAgendaValues = Object.keys(EstadoAgenda);

  const handleClose = () => {
    navigate(`/servicio-mascota${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getServicios({}));
    dispatch(getCitaServicios({}));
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
    values.fechaServicio = convertDateTimeToServer(values.fechaServicio);

    const entity = {
      ...servicioMascotaEntity,
      ...values,
      servicio: servicios.find(it => it.id.toString() === values.servicio?.toString()),
      citaServicio: citaServicios.find(it => it.id.toString() === values.citaServicio?.toString()),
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
          fechaServicio: displayDefaultDateTime(),
        }
      : {
          estado: 'PROGRAMADA',
          ...servicioMascotaEntity,
          fechaServicio: convertDateTimeFromServer(servicioMascotaEntity.fechaServicio),
          servicio: servicioMascotaEntity?.servicio?.id,
          citaServicio: servicioMascotaEntity?.citaServicio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.servicioMascota.home.createOrEditLabel" data-cy="ServicioMascotaCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.servicioMascota.home.createOrEditLabel">Create or edit a ServicioMascota</Translate>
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
                  id="servicio-mascota-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.servicioMascota.fechaServicio')}
                id="servicio-mascota-fechaServicio"
                name="fechaServicio"
                data-cy="fechaServicio"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.servicioMascota.estado')}
                id="servicio-mascota-estado"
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
                id="servicio-mascota-servicio"
                name="servicio"
                data-cy="servicio"
                label={translate('royalPetsApp.servicioMascota.servicio')}
                type="select"
                required
              >
                <option value="" key="0" />
                {servicios
                  ? servicios.map(otherEntity => (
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
                id="servicio-mascota-citaServicio"
                name="citaServicio"
                data-cy="citaServicio"
                label={translate('royalPetsApp.servicioMascota.citaServicio')}
                type="select"
                required
              >
                <option value="" key="0" />
                {citaServicios
                  ? citaServicios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.fechaCita}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/servicio-mascota" replace variant="info">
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

export default ServicioMascotaUpdate;
