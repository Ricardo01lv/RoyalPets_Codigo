package com.mycompany.royalpets.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TipoDocumentoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TipoDocumento getTipoDocumentoSample1() {
        return new TipoDocumento().id(1L).nombreTipo("nombreTipo1");
    }

    public static TipoDocumento getTipoDocumentoSample2() {
        return new TipoDocumento().id(2L).nombreTipo("nombreTipo2");
    }

    public static TipoDocumento getTipoDocumentoRandomSampleGenerator() {
        return new TipoDocumento().id(longCount.incrementAndGet()).nombreTipo(UUID.randomUUID().toString());
    }
}
