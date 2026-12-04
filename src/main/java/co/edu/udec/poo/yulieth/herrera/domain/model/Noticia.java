package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;

public class Noticia {
    private String titulo;
    private String contenido;
    private LocalDateTime fechaPublicacion;
    private LocalDateTime fechaCaducidad;
    private Usuario autor;
    private EstadoModeracionNoticia estadoModeracion;

    public Noticia() {
        this.fechaPublicacion = LocalDateTime.now();
        this.fechaCaducidad = this.fechaPublicacion.plusDays(7);
        this.estadoModeracion = EstadoModeracionNoticia.PENDIENTE;
    }

    public Noticia(String titulo, String contenido, Usuario autor) {
        this();
        this.titulo = titulo;
        this.contenido = contenido;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDateTime getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDateTime fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public EstadoModeracionNoticia getEstadoModeracion() {
        return estadoModeracion;
    }

    public void setEstadoModeracion(EstadoModeracionNoticia estadoModeracion) {
        this.estadoModeracion = estadoModeracion;
    }
}