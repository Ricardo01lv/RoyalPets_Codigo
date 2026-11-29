package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PerfilTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Perfil getPerfilSample1() {
        return new Perfil()
            .id(1L)
            .telefono("telefono1")
            .primerNombre("primerNombre1")
            .segundoNombre("segundoNombre1")
            .primerApellido("primerApellido1")
            .segundoApellido("segundoApellido1")
            .numeroDocumento("numeroDocumento1");
    }

    public static Perfil getPerfilSample2() {
        return new Perfil()
            .id(2L)
            .telefono("telefono2")
            .primerNombre("primerNombre2")
            .segundoNombre("segundoNombre2")
            .primerApellido("primerApellido2")
            .segundoApellido("segundoApellido2")
            .numeroDocumento("numeroDocumento2");
    }

    public static Perfil getPerfilRandomSampleGenerator() {
        return new Perfil()
            .id(longCount.incrementAndGet())
            .telefono(UUID.randomUUID().toString())
            .primerNombre(UUID.randomUUID().toString())
            .segundoNombre(UUID.randomUUID().toString())
            .primerApellido(UUID.randomUUID().toString())
            .segundoApellido(UUID.randomUUID().toString())
            .numeroDocumento(UUID.randomUUID().toString());
    }
}
