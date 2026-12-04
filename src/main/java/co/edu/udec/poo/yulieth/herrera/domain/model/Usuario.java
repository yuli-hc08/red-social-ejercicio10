package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nick;
    private String contrasena;
    private String correoElectronico;
    private String telefonoMovil;
    private boolean correoVerificado;
    private boolean activo;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimoInicioSesion;
    private PerfilUsuario perfil;
    private List<Usuario> contactos;
    private List<Grupo> gruposSuscritos;
    private List<Articulo> marcadores;

    public Usuario() {
        this.contactos = new ArrayList<>();
        this.gruposSuscritos = new ArrayList<>();
        this.marcadores = new ArrayList<>();
        this.activo = true;
        this.fechaRegistro = LocalDateTime.now();
    }

    public Usuario(String nick, String contrasena, String correoElectronico, String telefonoMovil) {
        this();
        this.nick = nick;
        this.contrasena = contrasena;
        this.correoElectronico = correoElectronico;
        this.telefonoMovil = telefonoMovil;
    }

    public void agregarContacto(Usuario contacto) {
        if (contacto != null && !contacto.equals(this) && !contactos.contains(contacto)) {
            contactos.add(contacto);
        }
    }

    public void agregarMarcador(Articulo articulo) {
        if (articulo != null && !marcadores.contains(articulo)) {
            marcadores.add(articulo);
        }
    }

    public String getNick() {
        return nick;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public boolean isCorreoVerificado() {
        return correoVerificado;
    }

    public void setCorreoVerificado(boolean correoVerificado) {
        this.correoVerificado = correoVerificado;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDateTime getUltimoInicioSesion() {
        return ultimoInicioSesion;
    }

    public void setUltimoInicioSesion(LocalDateTime ultimoInicioSesion) {
        this.ultimoInicioSesion = ultimoInicioSesion;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    public List<Usuario> getContactos() {
        return contactos;
    }

    public List<Grupo> getGruposSuscritos() {
        return gruposSuscritos;
    }

    public List<Articulo> getMarcadores() {
        return marcadores;
    }
}