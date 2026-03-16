package com.proyecto.heroe.model;

public class Heroe {
    private Integer id;
    private String nombre;
    private Franquicia franquicia;
    private String poder;

    public Heroe(Integer id, String nombre, Franquicia franquicia, String poder) {
        this.id = id;
        this.nombre = nombre;
        this.franquicia = franquicia;
        this.poder = poder;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Franquicia getFranquicia() {
        return franquicia;
    }

    public void setFranquicia(Franquicia franquicia) {
        this.franquicia = franquicia;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }
}
