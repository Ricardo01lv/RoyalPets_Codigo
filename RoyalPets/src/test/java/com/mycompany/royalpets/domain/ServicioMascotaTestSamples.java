package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class ServicioMascotaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ServicioMascota getServicioMascotaSample1() {
        return new ServicioMascota().id(1L);
    }

    public static ServicioMascota getServicioMascotaSample2() {
        return new ServicioMascota().id(2L);
    }

    public static ServicioMascota getServicioMascotaRandomSampleGenerator() {
        return new ServicioMascota().id(longCount.incrementAndGet());
    }
}
