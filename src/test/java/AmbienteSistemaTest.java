package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AmbienteSistemaTest {

    @Test
    public void deveRetornarMesmaInstancia() {
        AmbienteSistema a1 = AmbienteSistema.getInstance();
        AmbienteSistema a2 = AmbienteSistema.getInstance();

        assertSame(a1, a2);
    }

    @Test
    public void deveSetarAmbienteAtual() {
        AmbienteSistema config = AmbienteSistema.getInstance();
        config.setAmbienteAtual("PROD");

        assertEquals("PROD", config.getAmbienteAtual());
    }

    @Test
    public void deveSetarUrlBase() {
        AmbienteSistema config = AmbienteSistema.getInstance();
        config.setUrlBase("https://api.sistema.com");

        assertEquals("https://api.sistema.com", config.getUrlBase());
    }

    @Test
    public void deveSetarModoDebug() {
        AmbienteSistema config = AmbienteSistema.getInstance();
        config.setModoDebug(true);

        assertTrue(config.isModoDebug());
    }

    @Test
    public void deveCompartilharEstadoEntreInstancias() {
        AmbienteSistema a1 = AmbienteSistema.getInstance();
        AmbienteSistema a2 = AmbienteSistema.getInstance();

        a1.setAmbienteAtual("DEV");

        assertEquals("DEV", a2.getAmbienteAtual());
    }
}