package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;

public class Comentario {
    private String texto;
    private LocalDateTime fecha;
    private Usuario autor;
    private Articulo articulo;
    private EstadoEditorial estadoEditorial;

    public Comentario() {
        this.fecha = LocalDateTime.now();
        this.estadoEditorial = EstadoEditorial.ENVIADO;
    }

    public Comentario(String texto, Usuario autor, Articulo articulo) {
        this();
        this.texto = texto;
        this.autor = autor;
        this.articulo = articulo;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public EstadoEditorial getEstadoEditorial() {
        return estadoEditorial;
    }

    public void setEstadoEditorial(EstadoEditorial estadoEditorial) {
        this.estadoEditorial = estadoEditorial;
    }
}