package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class VeterinarioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Veterinario getVeterinarioSample1() {
        return new Veterinario()
            .id(1L)
            .licenciaProfesional("licenciaProfesional1")
            .especialidad("especialidad1")
            .diasAtencion("diasAtencion1")
            .duracionCita(1);
    }

    public static Veterinario getVeterinarioSample2() {
        return new Veterinario()
            .id(2L)
            .licenciaProfesional("licenciaProfesional2")
            .especialidad("especialidad2")
            .diasAtencion("diasAtencion2")
            .duracionCita(2);
    }

    public static Veterinario getVeterinarioRandomSampleGenerator() {
        return new Veterinario()
            .id(longCount.incrementAndGet())
            .licenciaProfesional(UUID.randomUUID().toString())
            .especialidad(UUID.randomUUID().toString())
            .diasAtencion(UUID.randomUUID().toString())
            .duracionCita(intCount.incrementAndGet());
    }
}
