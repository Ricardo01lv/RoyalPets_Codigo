package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class HistorialClinicoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static HistorialClinico getHistorialClinicoSample1() {
        return new HistorialClinico().id(1L);
    }

    public static HistorialClinico getHistorialClinicoSample2() {
        return new HistorialClinico().id(2L);
    }

    public static HistorialClinico getHistorialClinicoRandomSampleGenerator() {
        return new HistorialClinico().id(longCount.incrementAndGet());
    }
}
