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

import { getEntities } from './mascota.reducer';

export const Mascota = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const mascotaList = useAppSelector(state => state.mascota.entities);
  const loading = useAppSelector(state => state.mascota.loading);
  const totalItems = useAppSelector(state => state.mascota.totalItems);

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
      <h2 id="mascota-heading" data-cy="MascotaHeading">
        <Translate contentKey="royalPetsApp.mascota.home.title">Mascotas</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="royalPetsApp.mascota.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/mascota/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="royalPetsApp.mascota.home.createLabel">Create new Mascota</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {mascotaList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="royalPetsApp.mascota.id">ID</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('nombre')}>
                  <Translate contentKey="royalPetsApp.mascota.nombre">Nombre</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('nombre')} />
                </th>
                <th className="hand" onClick={sort('especie')}>
                  <Translate contentKey="royalPetsApp.mascota.especie">Especie</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('especie')} />
                </th>
                <th className="hand" onClick={sort('raza')}>
                  <Translate contentKey="royalPetsApp.mascota.raza">Raza</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('raza')} />
                </th>
                <th className="hand" onClick={sort('peso')}>
                  <Translate contentKey="royalPetsApp.mascota.peso">Peso</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('peso')} />
                </th>
                <th className="hand" onClick={sort('urlFoto')}>
                  <Translate contentKey="royalPetsApp.mascota.urlFoto">Url Foto</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('urlFoto')} />
                </th>
                <th className="hand" onClick={sort('fechaNacimiento')}>
                  <Translate contentKey="royalPetsApp.mascota.fechaNacimiento">Fecha Nacimiento</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('fechaNacimiento')} />
                </th>
                <th className="hand" onClick={sort('genero')}>
                  <Translate contentKey="royalPetsApp.mascota.genero">Genero</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('genero')} />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.mascota.cliente">Cliente</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {mascotaList.map(mascota => (
                <tr key={`entity-${mascota.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/mascota/${mascota.id}`} variant="link" size="sm">
                      {mascota.id}
                    </Button>
                  </td>
                  <td>{mascota.nombre}</td>
                  <td>{mascota.especie}</td>
                  <td>{mascota.raza}</td>
                  <td>{mascota.peso}</td>
                  <td>{mascota.urlFoto}</td>
                  <td>
                    {mascota.fechaNacimiento ? (
                      <TextFormat type="date" value={mascota.fechaNacimiento} format={APP_LOCAL_DATE_FORMAT} />
                    ) : null}
                  </td>
                  <td>
                    <Translate contentKey={`royalPetsApp.Genero.${mascota.genero}`} />
                  </td>
                  <td>{mascota.cliente ? <Link to={`/cliente/${mascota.cliente.id}`}>{mascota.cliente.id}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/mascota/${mascota.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/mascota/${mascota.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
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
                          (globalThis.location.href = `/mascota/${mascota.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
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
              <Translate contentKey="royalPetsApp.mascota.home.notFound">No Mascotas found</Translate>
            </div>
          )
        )}
      </div>
      {totalItems ? (
        <div className={mascotaList && mascotaList.length > 0 ? '' : 'd-none'}>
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

export default Mascota;
