package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDate;

public class PerfilUsuario {
    private String urlPaginaWeb;
    private String ciudad;
    private String pais;
    private LocalDate fechaNacimiento;
    private String fotografiaUrl;
    private String intereses;

    public PerfilUsuario() {
    }

    public PerfilUsuario(String urlPaginaWeb, String ciudad, String pais,
                         LocalDate fechaNacimiento, String fotografiaUrl, String intereses) {
        this.urlPaginaWeb = urlPaginaWeb;
        this.ciudad = ciudad;
        this.pais = pais;
        this.fechaNacimiento = fechaNacimiento;
        this.fotografiaUrl = fotografiaUrl;
        this.intereses = intereses;
    }

    public boolean estaCompleto() {
        return urlPaginaWeb != null && !urlPaginaWeb.isBlank()
                && ciudad != null && !ciudad.isBlank()
                && pais != null && !pais.isBlank()
                && fechaNacimiento != null
                && fotografiaUrl != null && !fotografiaUrl.isBlank()
                && intereses != null && !intereses.isBlank();
    }

    public String getUrlPaginaWeb() {
        return urlPaginaWeb;
    }

    public void setUrlPaginaWeb(String urlPaginaWeb) {
        this.urlPaginaWeb = urlPaginaWeb;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getFotografiaUrl() {
        return fotografiaUrl;
    }

    public void setFotografiaUrl(String fotografiaUrl) {
        this.fotografiaUrl = fotografiaUrl;
    }

    public String getIntereses() {
        return intereses;
    }

    public void setIntereses(String intereses) {
        this.intereses = intereses;
    }
}