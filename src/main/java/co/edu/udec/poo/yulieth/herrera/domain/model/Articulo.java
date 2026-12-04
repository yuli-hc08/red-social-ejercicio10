package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;

public class Articulo {
    private String titulo;
    private String contenido;
    private LocalDateTime fechaPublicacion;
    private Usuario autor;
    private Grupo grupo;
    private EstadoEditorial estadoEditorial;
    private EstadoModeracionNoticia estadoModeracion;

    public Articulo() {
        this.fechaPublicacion = LocalDateTime.now();
    }

    public Articulo(String titulo, String contenido, Usuario autor, Grupo grupo) {
        this();
        this.titulo = titulo;
        this.contenido = contenido;
        this.autor = autor;
        this.grupo = grupo;
        if (grupo != null) {
            grupo.agregarArticulo(this);
        }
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

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public EstadoEditorial getEstadoEditorial() {
        return estadoEditorial;
    }

    public void setEstadoEditorial(EstadoEditorial estadoEditorial) {
        this.estadoEditorial = estadoEditorial;
    }

    public EstadoModeracionNoticia getEstadoModeracion() {
        return estadoModeracion;
    }

    public void setEstadoModeracion(EstadoModeracionNoticia estadoModeracion) {
        this.estadoModeracion = estadoModeracion;
    }
}