import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, Translate, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './perfil.reducer';

export const Perfil = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const perfilList = useAppSelector(state => state.perfil.entities);
  const loading = useAppSelector(state => state.perfil.loading);
  const totalItems = useAppSelector(state => state.perfil.totalItems);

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
      <h2 id="perfil-heading" data-cy="PerfilHeading">
        <Translate contentKey="royalPetsApp.perfil.home.title">Perfils</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="royalPetsApp.perfil.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/perfil/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="royalPetsApp.perfil.home.createLabel">Create new Perfil</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {perfilList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="royalPetsApp.perfil.id">ID</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('telefono')}>
                  <Translate contentKey="royalPetsApp.perfil.telefono">Telefono</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('telefono')} />
                </th>
                <th className="hand" onClick={sort('primerNombre')}>
                  <Translate contentKey="royalPetsApp.perfil.primerNombre">Primer Nombre</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('primerNombre')} />
                </th>
                <th className="hand" onClick={sort('segundoNombre')}>
                  <Translate contentKey="royalPetsApp.perfil.segundoNombre">Segundo Nombre</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('segundoNombre')} />
                </th>
                <th className="hand" onClick={sort('primerApellido')}>
                  <Translate contentKey="royalPetsApp.perfil.primerApellido">Primer Apellido</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('primerApellido')} />
                </th>
                <th className="hand" onClick={sort('segundoApellido')}>
                  <Translate contentKey="royalPetsApp.perfil.segundoApellido">Segundo Apellido</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('segundoApellido')} />
                </th>
                <th className="hand" onClick={sort('numeroDocumento')}>
                  <Translate contentKey="royalPetsApp.perfil.numeroDocumento">Numero Documento</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('numeroDocumento')} />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.perfil.user">User</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  <Translate contentKey="royalPetsApp.perfil.tipoDocumento">Tipo Documento</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {perfilList.map(perfil => (
                <tr key={`entity-${perfil.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/perfil/${perfil.id}`} variant="link" size="sm">
                      {perfil.id}
                    </Button>
                  </td>
                  <td>{perfil.telefono}</td>
                  <td>{perfil.primerNombre}</td>
                  <td>{perfil.segundoNombre}</td>
                  <td>{perfil.primerApellido}</td>
                  <td>{perfil.segundoApellido}</td>
                  <td>{perfil.numeroDocumento}</td>
                  <td>{perfil.user ? perfil.user.login : ''}</td>
                  <td>
                    {perfil.tipoDocumento ? (
                      <Link to={`/tipo-documento/${perfil.tipoDocumento.id}`}>{perfil.tipoDocumento.nombreTipo}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/perfil/${perfil.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button
                        as={Link as any}
                        to={`/perfil/${perfil.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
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
                          (globalThis.location.href = `/perfil/${perfil.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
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
              <Translate contentKey="royalPetsApp.perfil.home.notFound">No Perfils found</Translate>
            </div>
          )
        )}
      </div>
      {totalItems ? (
        <div className={perfilList && perfilList.length > 0 ? '' : 'd-none'}>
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

export default Perfil;
