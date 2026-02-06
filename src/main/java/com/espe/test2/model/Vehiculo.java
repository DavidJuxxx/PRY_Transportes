package com.espe.test2.model;

public class Vehiculo {
    private int id;
    private String placa;
    private String marca;

    public Vehiculo() {}

    public Vehiculo(int id, String placa, String marca) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
}