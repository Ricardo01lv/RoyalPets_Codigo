package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TratamientoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Tratamiento getTratamientoSample1() {
        return new Tratamiento().id(1L).medicina("medicina1").indicaciones("indicaciones1").duracion("duracion1");
    }

    public static Tratamiento getTratamientoSample2() {
        return new Tratamiento().id(2L).medicina("medicina2").indicaciones("indicaciones2").duracion("duracion2");
    }

    public static Tratamiento getTratamientoRandomSampleGenerator() {
        return new Tratamiento()
            .id(longCount.incrementAndGet())
            .medicina(UUID.randomUUID().toString())
            .indicaciones(UUID.randomUUID().toString())
            .duracion(UUID.randomUUID().toString());
    }
}
