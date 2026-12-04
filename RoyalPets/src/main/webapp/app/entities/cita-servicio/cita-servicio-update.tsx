import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getEmpleados } from 'app/entities/empleado/empleado.reducer';
import { getEntities as getMascotas } from 'app/entities/mascota/mascota.reducer';
import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';

import { createEntity, getEntity, reset, updateEntity } from './cita-servicio.reducer';

export const CitaServicioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const mascotas = useAppSelector(state => state.mascota.entities);
  const empleados = useAppSelector(state => state.empleado.entities);
  const citaServicioEntity = useAppSelector(state => state.citaServicio.entity);
  const loading = useAppSelector(state => state.citaServicio.loading);
  const updating = useAppSelector(state => state.citaServicio.updating);
  const updateSuccess = useAppSelector(state => state.citaServicio.updateSuccess);
  const estadoAgendaValues = Object.keys(EstadoAgenda);

  const handleClose = () => {
    navigate(`/cita-servicio${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getMascotas({}));
    dispatch(getEmpleados({}));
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
      ...citaServicioEntity,
      ...values,
      mascota: mascotas.find(it => it.id.toString() === values.mascota?.toString()),
      empleado: empleados.find(it => it.id.toString() === values.empleado?.toString()),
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
          ...citaServicioEntity,
          mascota: citaServicioEntity?.mascota?.id,
          empleado: citaServicioEntity?.empleado?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.citaServicio.home.createOrEditLabel" data-cy="CitaServicioCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.citaServicio.home.createOrEditLabel">Create or edit a CitaServicio</Translate>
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
                  id="cita-servicio-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.citaServicio.fechaCita')}
                id="cita-servicio-fechaCita"
                name="fechaCita"
                data-cy="fechaCita"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaServicio.horaCita')}
                id="cita-servicio-horaCita"
                name="horaCita"
                data-cy="horaCita"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.citaServicio.estado')}
                id="cita-servicio-estado"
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
                id="cita-servicio-mascota"
                name="mascota"
                data-cy="mascota"
                label={translate('royalPetsApp.citaServicio.mascota')}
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
                id="cita-servicio-empleado"
                name="empleado"
                data-cy="empleado"
                label={translate('royalPetsApp.citaServicio.empleado')}
                type="select"
                required
              >
                <option value="" key="0" />
                {empleados
                  ? empleados.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.codigoEmpleado}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/cita-servicio" replace variant="info">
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

export default CitaServicioUpdate;
