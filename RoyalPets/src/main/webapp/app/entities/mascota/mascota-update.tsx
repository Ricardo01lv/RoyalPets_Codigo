import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, isNumber, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getClientes } from 'app/entities/cliente/cliente.reducer';
import { Genero } from 'app/shared/model/enumerations/genero.model';

import { createEntity, getEntity, reset, updateEntity } from './mascota.reducer';

export const MascotaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const clientes = useAppSelector(state => state.cliente.entities);
  const mascotaEntity = useAppSelector(state => state.mascota.entity);
  const loading = useAppSelector(state => state.mascota.loading);
  const updating = useAppSelector(state => state.mascota.updating);
  const updateSuccess = useAppSelector(state => state.mascota.updateSuccess);
  const generoValues = Object.keys(Genero);

  const handleClose = () => {
    navigate(`/mascota${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getClientes({}));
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
    if (values.peso !== undefined && typeof values.peso !== 'number') {
      values.peso = Number(values.peso);
    }

    const entity = {
      ...mascotaEntity,
      ...values,
      cliente: clientes.find(it => it.id.toString() === values.cliente?.toString()),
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
          genero: 'MACHO',
          ...mascotaEntity,
          cliente: mascotaEntity?.cliente?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="royalPetsApp.mascota.home.createOrEditLabel" data-cy="MascotaCreateUpdateHeading">
            <Translate contentKey="royalPetsApp.mascota.home.createOrEditLabel">Create or edit a Mascota</Translate>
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
                  id="mascota-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('royalPetsApp.mascota.nombre')}
                id="mascota-nombre"
                name="nombre"
                data-cy="nombre"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 20, message: translate('entity.validation.maxlength', { max: 20 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.especie')}
                id="mascota-especie"
                name="especie"
                data-cy="especie"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 20, message: translate('entity.validation.maxlength', { max: 20 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.raza')}
                id="mascota-raza"
                name="raza"
                data-cy="raza"
                type="text"
                validate={{
                  maxLength: { value: 50, message: translate('entity.validation.maxlength', { max: 50 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.peso')}
                id="mascota-peso"
                name="peso"
                data-cy="peso"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.urlFoto')}
                id="mascota-urlFoto"
                name="urlFoto"
                data-cy="urlFoto"
                type="text"
                validate={{
                  maxLength: { value: 150, message: translate('entity.validation.maxlength', { max: 150 }) },
                }}
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.fechaNacimiento')}
                id="mascota-fechaNacimiento"
                name="fechaNacimiento"
                data-cy="fechaNacimiento"
                type="date"
              />
              <ValidatedField
                label={translate('royalPetsApp.mascota.genero')}
                id="mascota-genero"
                name="genero"
                data-cy="genero"
                type="select"
              >
                {generoValues.map(genero => (
                  <option value={genero} key={genero}>
                    {translate(`royalPetsApp.Genero.${genero}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                id="mascota-cliente"
                name="cliente"
                data-cy="cliente"
                label={translate('royalPetsApp.mascota.cliente')}
                type="select"
                required
              >
                <option value="" key="0" />
                {clientes
                  ? clientes.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/mascota" replace variant="info">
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

export default MascotaUpdate;
