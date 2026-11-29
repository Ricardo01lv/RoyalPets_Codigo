package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MascotaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Mascota getMascotaSample1() {
        return new Mascota().id(1L).nombre("nombre1").especie("especie1").raza("raza1").urlFoto("urlFoto1");
    }

    public static Mascota getMascotaSample2() {
        return new Mascota().id(2L).nombre("nombre2").especie("especie2").raza("raza2").urlFoto("urlFoto2");
    }

    public static Mascota getMascotaRandomSampleGenerator() {
        return new Mascota()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .especie(UUID.randomUUID().toString())
            .raza(UUID.randomUUID().toString())
            .urlFoto(UUID.randomUUID().toString());
    }
}
