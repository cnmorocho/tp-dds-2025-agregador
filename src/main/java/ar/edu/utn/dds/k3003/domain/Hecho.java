package ar.edu.utn.dds.k3003.domain;

import lombok.Getter;


@Getter
public class Hecho {
    private final String id;
    private final String titulo;
    private final String descripcion;
    private final String categoria;
    private final String contenidoMultimedia;
    private final String ubicacion;
    private final String fecha;
    private Fuente fuente;

    public Hecho(String id, String titulo, String descripcion, String categoria, String contenidoMultimedia, String ubicacion, String fecha) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.contenidoMultimedia = contenidoMultimedia;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
    }
}
