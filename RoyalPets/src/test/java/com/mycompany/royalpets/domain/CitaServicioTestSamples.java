package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class CitaServicioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static CitaServicio getCitaServicioSample1() {
        return new CitaServicio().id(1L);
    }

    public static CitaServicio getCitaServicioSample2() {
        return new CitaServicio().id(2L);
    }

    public static CitaServicio getCitaServicioRandomSampleGenerator() {
        return new CitaServicio().id(longCount.incrementAndGet());
    }
}
