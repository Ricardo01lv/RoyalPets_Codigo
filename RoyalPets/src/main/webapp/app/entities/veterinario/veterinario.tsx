import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './veterinario.reducer';

export const Veterinario = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const veterinarioList = useAppSelector(state => state.veterinario.entities);
  const loading = useAppSelector(state => state.veterinario.loading);
  const totalItems = useAppSelector(state => state.veterinario.totalItems);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        page: paginationState.activePage - 1,
        size: paginationState.itemsPerPage,
        sort: `${paginationState.sort},${paginationState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [paginationState.activePage, paginationState.order, paginationState.sort]);

  useEffect(() => {
    const params = new URLSearchParams(pageLocation.search);
    const page = params.get('page');
    const sort = params.get(SORT);
    if (page && sort) {
      const sortSplit = sort.split(',');
      setPaginationState({
        ...paginationState,
        activePage: +page,
        sort: sortSplit[0],
        order: sortSplit[1],
      });
    }
  }, [pageLocation.search]);

  const sort = p => () => {
    setPaginationState({
      ...paginationState,
      order: paginationState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handlePagination = currentPage =>
    setPaginationState({
      ...paginationState,
      activePage: currentPage,
    });

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = paginationState.sort;
    const { order } = paginationState;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="veterinario-heading" data-cy="VeterinarioHeading">
        Veterinarios
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          <Link to="/veterinario/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp; Crear nuevo Veterinario
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {veterinarioList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('licenciaProfesional')}>
                  Licencia Profesional <FontAwesomeIcon icon={getSortIconByFieldName('licenciaProfesional')} />
                </th>
                <th className="hand" onClick={sort('especialidad')}>
                  Especialidad <FontAwesomeIcon icon={getSortIconByFieldName('especialidad')} />
                </th>
                <th className="hand" onClick={sort('estado')}>
                  Estado <FontAwesomeIcon icon={getSortIconByFieldName('estado')} />
                </th>
                <th className="hand" onClick={sort('horaInicioJornada')}>
                  Hora Inicio Jornada <FontAwesomeIcon icon={getSortIconByFieldName('horaInicioJornada')} />
                </th>
                <th className="hand" onClick={sort('horaFinJornada')}>
                  Hora Fin Jornada <FontAwesomeIcon icon={getSortIconByFieldName('horaFinJornada')} />
                </th>
                <th className="hand" onClick={sort('diasAtencion')}>
                  Dias Atencion <FontAwesomeIcon icon={getSortIconByFieldName('diasAtencion')} />
                </th>
                <th className="hand" onClick={sort('duracionCita')}>
                  Duracion Cita <FontAwesomeIcon icon={getSortIconByFieldName('duracionCita')} />
                </th>
                <th>
                  Perfil <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {veterinarioList.map(veterinario => (
                <tr key={`entity-${veterinario.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/veterinario/${veterinario.id}`} variant="link" size="sm">
                      {veterinario.id}
                    </Button>
                  </td>
                  <td>{veterinario.licenciaProfesional}</td>
                  <td>{veterinario.especialidad}</td>
                  <td>{veterinario.estado}</td>
                  <td>{veterinario.horaInicioJornada}</td>
                  <td>{veterinario.horaFinJornada}</td>
                  <td>{veterinario.diasAtencion}</td>
                  <td>{veterinario.duracionCita}</td>
                  <td>
                    {veterinario.perfil ? <Link to={`/perfil/${veterinario.perfil.id}`}>{veterinario.perfil.primerNombre}</Link> : ''}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/veterinario/${veterinario.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/veterinario/${veterinario.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                      </Button>
                      <Button
                        onClick={() =>
                          (globalThis.location.href = `/veterinario/${veterinario.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
                        }
                        variant="danger"
                        size="sm"
                        data-cy="entityDeleteButton"
                      >
                        <FontAwesomeIcon icon="trash" /> <span className="d-none d-md-inline">Eliminar</span>
                      </Button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && <div className="alert alert-warning">Ningún Veterinarios encontrado</div>
        )}
      </div>
      {totalItems ? (
        <div className={veterinarioList && veterinarioList.length > 0 ? '' : 'd-none'}>
          <div className="justify-content-center d-flex">
            <JhiItemCount page={paginationState.activePage} total={totalItems} itemsPerPage={paginationState.itemsPerPage} />
          </div>
          <div className="justify-content-center d-flex">
            <JhiPagination
              activePage={paginationState.activePage}
              onSelect={handlePagination}
              maxButtons={5}
              itemsPerPage={paginationState.itemsPerPage}
              totalItems={totalItems}
            />
          </div>
        </div>
      ) : (
        ''
      )}
    </div>
  );
};

export default Veterinario;
