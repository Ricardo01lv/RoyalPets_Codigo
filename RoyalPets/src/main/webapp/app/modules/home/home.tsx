import './home.scss';

import React from 'react';
import { Card, Col, Container, Row } from 'react-bootstrap';
import { Link } from 'react-router';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';

export const Home = () => {
  const account = useAppSelector(state => state.authentication.account);
  const authorities = account?.authorities;

  const isAdmin = hasAnyAuthority(authorities, [Authority.ADMIN]);
  const isCliente = hasAnyAuthority(authorities, [Authority.CLIENTE]);
  const isEmpleado = hasAnyAuthority(authorities, [Authority.EMPLEADO]);
  const isVeterinario = hasAnyAuthority(authorities, [Authority.VETERINARIO]);

  return (
    <div className="royal-home">
      <section className="royal-hero">
        <Container>
          <Row className="align-items-center">
            <Col lg={7}>
              <span className="royal-badge">
                <FontAwesomeIcon icon="asterisk" className="me-2" />
                Clínica Veterinaria &amp; Spa de Mascotas
              </span>
              <h1 className="hero-title">
                Cuidado médico de <span className="text-gold">primer nivel</span> para tu mascota
              </h1>
              <p className="hero-subtitle">
                En <strong>RoyalPets</strong> gestionamos citas médicas, historial clínico digital y servicios estéticos de forma
                rápida y segura.
              </p>

              {account?.login ? (
                <div className="welcome-box">
                  <p className="mb-2">
                    Bienvenido, <strong className="text-gold">{account.login}</strong>
                  </p>
                  <div className="d-flex flex-wrap gap-2">
                    <Link to="/perfil" className="btn btn-royal-gold">
                      Mi Perfil
                    </Link>
                    {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
                      <Link to="/cita-medica" className="btn btn-royal-outline">
                        Citas Médicas
                      </Link>
                    )}
                    {(isAdmin || isCliente || isEmpleado || isVeterinario) && (
                      <Link to="/mascota" className="btn btn-royal-outline">
                        Mascotas
                      </Link>
                    )}
                  </div>
                </div>
              ) : (
                <div className="d-flex flex-wrap gap-3 mt-4">
                  <Link to="/login" className="btn btn-royal-gold btn-lg">
                    Iniciar Sesión
                  </Link>
                  <Link to="/account/register" className="btn btn-royal-outline btn-lg">
                    Crear Cuenta
                  </Link>
                </div>
              )}
            </Col>

            <Col lg={5} className="mt-4 mt-lg-0">
              <Card className="royal-hero-card">
                <Card.Body className="p-4">
                  <h5 className="text-white fw-bold mb-3">Servicios RoyalPets</h5>
                  <ul className="list-unstyled royal-check-list mb-0">
                    <li>✔ Consultas médicas y vacunación</li>
                    <li>✔ Historial clínico digital 24/7</li>
                    <li>✔ Peluquería, baño y spa</li>
                    <li>✔ Agendamiento de citas en línea</li>
                  </ul>
                </Card.Body>
              </Card>
            </Col>
          </Row>
        </Container>
      </section>
    </div>
  );
};

export default Home;
