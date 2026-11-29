package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ConsultaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Consulta getConsultaSample1() {
        return new Consulta().id(1L).sintomas("sintomas1").diagnostico("diagnostico1").notas("notas1");
    }

    public static Consulta getConsultaSample2() {
        return new Consulta().id(2L).sintomas("sintomas2").diagnostico("diagnostico2").notas("notas2");
    }

    public static Consulta getConsultaRandomSampleGenerator() {
        return new Consulta()
            .id(longCount.incrementAndGet())
            .sintomas(UUID.randomUUID().toString())
            .diagnostico(UUID.randomUUID().toString())
            .notas(UUID.randomUUID().toString());
    }
}
