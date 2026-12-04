package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private String nombre;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private Usuario creador;
    private List<Usuario> miembros;
    private List<Articulo> articulos;

    public Grupo() {
        this.miembros = new ArrayList<>();
        this.articulos = new ArrayList<>();
        this.fechaCreacion = LocalDateTime.now();
    }

    public Grupo(String nombre, String descripcion, Usuario creador) {
        this();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creador = creador;
        if (creador != null) {
            agregarMiembro(creador);
        }
    }

    public void agregarMiembro(Usuario usuario) {
        if (usuario != null && !miembros.contains(usuario)) {
            miembros.add(usuario);
            if (!usuario.getGruposSuscritos().contains(this)) {
                usuario.getGruposSuscritos().add(this);
            }
        }
    }

    public void agregarArticulo(Articulo articulo) {
        if (articulo != null && !articulos.contains(articulo)) {
            articulos.add(articulo);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Usuario getCreador() {
        return creador;
    }

    public void setCreador(Usuario creador) {
        this.creador = creador;
    }

    public List<Usuario> getMiembros() {
        return miembros;
    }

    public List<Articulo> getArticulos() {
        return articulos;
    }
}