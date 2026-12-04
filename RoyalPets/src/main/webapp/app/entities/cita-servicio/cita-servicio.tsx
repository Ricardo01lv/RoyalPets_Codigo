import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, TextFormat, Translate, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './cita-servicio.reducer';

export const CitaServicio = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const citaServicioList = useAppSelector(state => state.citaServicio.entities);
  const loading = useAppSelector(state => state.citaServicio.loading);
  const totalItems = useAppSelector(state => state.citaServicio.totalItems);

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
      <h2 id="cita-servicio-heading" data-cy="CitaServicioHeading">
        <Translate contentKey="royalPetsApp.citaServicio.home.title">Cita Servicios</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="royalPetsApp.citaServicio.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/cita-servicio/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="royalPetsApp.citaServicio.home.createLabel">Create new Cita Servicio</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {citaServicioList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="royalPetsApp.citaServicio.id">ID</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('fechaCita')}>
                  <Translate contentKey="royalPetsApp.citaServicio.fechaCita">Fecha Cita</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('fechaCita')} />
                </th>
                <th className="hand" onClick={sort('horaCita')}>
                  <Translate contentKey="royalPetsApp.citaServicio.horaCita">Hora Cita</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('horaCita')} />
                </th>
                <th className="hand" onClick={sort('estado')}>
                  <Translate contentKey="royalPetsApp.citaServicio.estado">Estado</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('estado')} />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.citaServicio.mascota">Mascota</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.citaServicio.empleado">Empleado</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {citaServicioList.map(citaServicio => (
                <tr key={`entity-${citaServicio.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/cita-servicio/${citaServicio.id}`} variant="link" size="sm">
                      {citaServicio.id}
                    </Button>
                  </td>
                  <td>
                    {citaServicio.fechaCita ? (
                      <TextFormat type="date" value={citaServicio.fechaCita} format={APP_LOCAL_DATE_FORMAT} />
                    ) : null}
                  </td>
                  <td>{citaServicio.horaCita}</td>
                  <td>
                    <Translate contentKey={`royalPetsApp.EstadoAgenda.${citaServicio.estado}`} />
                  </td>
                  <td>
                    {citaServicio.mascota ? <Link to={`/mascota/${citaServicio.mascota.id}`}>{citaServicio.mascota.nombre}</Link> : ''}
                  </td>
                  <td>
                    {citaServicio.empleado ? (
                      <Link to={`/empleado/${citaServicio.empleado.id}`}>{citaServicio.empleado.codigoEmpleado}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button
                        as={Link as any}
                        to={`/cita-servicio/${citaServicio.id}`}
                        variant="info"
                        size="sm"
                        data-cy="entityDetailsButton"
                      >
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/cita-servicio/${citaServicio.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                        variant="primary"
                        size="sm"
                        data-cy="entityEditButton"
                      >
                        <FontAwesomeIcon icon="pencil-alt" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.edit">Edit</Translate>
                        </span>
                      </Button>
                      <Button
                        onClick={() =>
                          (globalThis.location.href = `/cita-servicio/${citaServicio.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
                        }
                        variant="danger"
                        size="sm"
                        data-cy="entityDeleteButton"
                      >
                        <FontAwesomeIcon icon="trash" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.delete">Delete</Translate>
                        </span>
                      </Button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && (
            <div className="alert alert-warning">
              <Translate contentKey="royalPetsApp.citaServicio.home.notFound">No Cita Servicios found</Translate>
            </div>
          )
        )}
      </div>
      {totalItems ? (
        <div className={citaServicioList && citaServicioList.length > 0 ? '' : 'd-none'}>
          <div className="justify-content-center d-flex">
            <JhiItemCount page={paginationState.activePage} total={totalItems} itemsPerPage={paginationState.itemsPerPage} i18nEnabled />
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

export default CitaServicio;
