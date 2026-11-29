import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getPerfils } from 'app/entities/perfil/perfil.reducer';
import { Estado } from 'app/shared/model/enumerations/estado.model';

import { createEntity, getEntity, reset, updateEntity } from './veterinario.reducer';

export const VeterinarioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const perfils = useAppSelector(state => state.perfil.entities);
  const veterinarioEntity = useAppSelector(state => state.veterinario.entity);
  const loading = useAppSelector(state => state.veterinario.loading);
  const updating = useAppSelector(state => state.veterinario.updating);
  const updateSuccess = useAppSelector(state => state.veterinario.updateSuccess);
  const estadoValues = Object.keys(Estado);

  const handleClose = () => {
    navigate(`/veterinario${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getPerfils({}));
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
    if (values.duracionCita !== undefined && typeof values.duracionCita !== 'number') {
      values.duracionCita = Number(values.duracionCita);
    }

    const entity = {
      ...veterinarioEntity,
      ...values,
      perfil: perfils.find(it => it.id.toString() === values.perfil?.toString()),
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
          estado: 'ACTIVO',
          ...veterinarioEntity,
          perfil: veterinarioEntity?.perfil?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.veterinario.home.createOrEditLabel" data-cy="VeterinarioCreateUpdateHeading">
            Crear o editar Veterinario
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="veterinario-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Licencia Profesional"
                id="veterinario-licenciaProfesional"
                name="licenciaProfesional"
                data-cy="licenciaProfesional"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Especialidad"
                id="veterinario-especialidad"
                name="especialidad"
                data-cy="especialidad"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField label="Estado" id="veterinario-estado" name="estado" data-cy="estado" type="select">
                {estadoValues.map(estado => (
                  <option value={estado} key={estado}>
                    {estado}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label="Hora Inicio Jornada"
                id="veterinario-horaInicioJornada"
                name="horaInicioJornada"
                data-cy="horaInicioJornada"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Hora Fin Jornada"
                id="veterinario-horaFinJornada"
                name="horaFinJornada"
                data-cy="horaFinJornada"
                type="time"
                placeholder="HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField
                label="Dias Atencion"
                id="veterinario-diasAtencion"
                name="diasAtencion"
                data-cy="diasAtencion"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 50, message: 'Este campo no puede superar más de 50 caracteres.' },
                }}
              />
              <ValidatedField
                label="Duracion Cita"
                id="veterinario-duracionCita"
                name="duracionCita"
                data-cy="duracionCita"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField id="veterinario-perfil" name="perfil" data-cy="perfil" label="Perfil" type="select" required>
                <option value="" key="0" />
                {perfils
                  ? perfils.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.primerNombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/veterinario" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default VeterinarioUpdate;
