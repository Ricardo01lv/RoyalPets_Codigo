package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.PerfilTestSamples.*;
import static com.mycompany.royalpets.domain.TipoDocumentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TipoDocumentoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TipoDocumento.class);
        TipoDocumento tipoDocumento1 = getTipoDocumentoSample1();
        TipoDocumento tipoDocumento2 = new TipoDocumento();
        assertThat(tipoDocumento1).isNotEqualTo(tipoDocumento2);

        tipoDocumento2.setId(tipoDocumento1.getId());
        assertThat(tipoDocumento1).isEqualTo(tipoDocumento2);

        tipoDocumento2 = getTipoDocumentoSample2();
        assertThat(tipoDocumento1).isNotEqualTo(tipoDocumento2);
    }

    @Test
    void perfilTest() {
        TipoDocumento tipoDocumento = getTipoDocumentoRandomSampleGenerator();
        Perfil perfilBack = getPerfilRandomSampleGenerator();

        tipoDocumento.addPerfil(perfilBack);
        assertThat(tipoDocumento.getPerfils()).containsOnly(perfilBack);
        assertThat(perfilBack.getTipoDocumento()).isEqualTo(tipoDocumento);

        tipoDocumento.removePerfil(perfilBack);
        assertThat(tipoDocumento.getPerfils()).doesNotContain(perfilBack);
        assertThat(perfilBack.getTipoDocumento()).isNull();

        tipoDocumento.perfils(new HashSet<>(Set.of(perfilBack)));
        assertThat(tipoDocumento.getPerfils()).containsOnly(perfilBack);
        assertThat(perfilBack.getTipoDocumento()).isEqualTo(tipoDocumento);

        tipoDocumento.setPerfils(new HashSet<>());
        assertThat(tipoDocumento.getPerfils()).doesNotContain(perfilBack);
        assertThat(perfilBack.getTipoDocumento()).isNull();
    }
}
