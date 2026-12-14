import './footer.scss';

import React from 'react';
import { Col, Container, Row } from 'react-bootstrap';
import { Link } from 'react-router';

const Footer = () => (
  <footer className="royal-footer">
    <Container>
      <Row className="gy-4 align-items-center">
        <Col md={4} className="text-center text-md-start">
          <h5 className="footer-brand mb-1">
            Royal<span className="text-gold">Pets</span>
          </h5>
          <p className="footer-desc mb-0">
            Clínica Veterinaria &amp; Spa de Mascotas. Cuidado integral con amor y tecnología.
          </p>
        </Col>

        <Col md={4} className="text-center">
          <ul className="list-inline mb-0 footer-links">
            <li className="list-inline-item mx-2">
              <Link to="/">Inicio</Link>
            </li>
            <li className="list-inline-item mx-2">
              <Link to="/servicio">Servicios</Link>
            </li>
            <li className="list-inline-item mx-2">
              <Link to="/cita-medica">Citas</Link>
            </li>
          </ul>
        </Col>

        <Col md={4} className="text-center text-md-end">
          <p className="mb-1 small text-light opacity-75">Bogotá, Colombia • Atención 24/7</p>
          <p className="mb-0 small text-gold fw-semibold">© 2026 RoyalPets. Todos los derechos reservados.</p>
        </Col>
      </Row>
    </Container>
  </footer>
);

export default Footer;
