import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, Translate, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './tratamiento.reducer';

export const Tratamiento = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const tratamientoList = useAppSelector(state => state.tratamiento.entities);
  const loading = useAppSelector(state => state.tratamiento.loading);
  const totalItems = useAppSelector(state => state.tratamiento.totalItems);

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
      <h2 id="tratamiento-heading" data-cy="TratamientoHeading">
        <Translate contentKey="royalPetsApp.tratamiento.home.title">Tratamientos</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="royalPetsApp.tratamiento.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/tratamiento/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="royalPetsApp.tratamiento.home.createLabel">Create new Tratamiento</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {tratamientoList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="royalPetsApp.tratamiento.id">ID</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('medicina')}>
                  <Translate contentKey="royalPetsApp.tratamiento.medicina">Medicina</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('medicina')} />
                </th>
                <th className="hand" onClick={sort('indicaciones')}>
                  <Translate contentKey="royalPetsApp.tratamiento.indicaciones">Indicaciones</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('indicaciones')} />
                </th>
                <th className="hand" onClick={sort('duracion')}>
                  <Translate contentKey="royalPetsApp.tratamiento.duracion">Duracion</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('duracion')} />
                </th>
                <th className="hand" onClick={sort('observaciones')}>
                  <Translate contentKey="royalPetsApp.tratamiento.observaciones">Observaciones</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('observaciones')} />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.tratamiento.consulta">Consulta</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {tratamientoList.map(tratamiento => (
                <tr key={`entity-${tratamiento.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/tratamiento/${tratamiento.id}`} variant="link" size="sm">
                      {tratamiento.id}
                    </Button>
                  </td>
                  <td>{tratamiento.medicina}</td>
                  <td>{tratamiento.indicaciones}</td>
                  <td>{tratamiento.duracion}</td>
                  <td>{tratamiento.observaciones}</td>
                  <td>
                    {tratamiento.consulta ? (
                      <Link to={`/consulta/${tratamiento.consulta.id}`}>{tratamiento.consulta.fechaConsulta}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/tratamiento/${tratamiento.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/tratamiento/${tratamiento.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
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
                          (globalThis.location.href = `/tratamiento/${tratamiento.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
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
              <Translate contentKey="royalPetsApp.tratamiento.home.notFound">No Tratamientos found</Translate>
            </div>
          )
        )}
      </div>
      {totalItems ? (
        <div className={tratamientoList && tratamientoList.length > 0 ? '' : 'd-none'}>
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

export default Tratamiento;
