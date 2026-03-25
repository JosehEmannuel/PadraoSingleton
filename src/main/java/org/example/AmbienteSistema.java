package org.example;

public class AmbienteSistema {

    private AmbienteSistema() {}

    private static AmbienteSistema instance = new AmbienteSistema();

    public static AmbienteSistema getInstance() {
        return instance;
    }

    private String ambienteAtual;
    private String urlBase;
    private boolean modoDebug;

    public String getAmbienteAtual() {
        return ambienteAtual;
    }

    public void setAmbienteAtual(String ambienteAtual) {
        this.ambienteAtual = ambienteAtual;
    }

    public String getUrlBase() {
        return urlBase;
    }

    public void setUrlBase(String urlBase) {
        this.urlBase = urlBase;
    }

    public boolean isModoDebug() {
        return modoDebug;
    }

    public void setModoDebug(boolean modoDebug) {
        this.modoDebug = modoDebug;
    }
}