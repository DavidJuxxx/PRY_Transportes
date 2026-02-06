package com.espe.test2.model;

public class Conductor {
    private int id;
    private String nombres;
    private String licencia;

    public Conductor() {}

    public Conductor(int id, String nombres, String licencia) {
        this.id = id;
        this.nombres = nombres;
        this.licencia = licencia;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getLicencia() { return licencia; }
    public void setLicencia(String licencia) { this.licencia = licencia; }
}