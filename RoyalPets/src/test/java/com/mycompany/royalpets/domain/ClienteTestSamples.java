package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class ClienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Cliente getClienteSample1() {
        return new Cliente().id(1L);
    }

    public static Cliente getClienteSample2() {
        return new Cliente().id(2L);
    }

    public static Cliente getClienteRandomSampleGenerator() {
        return new Cliente().id(longCount.incrementAndGet());
    }
}
