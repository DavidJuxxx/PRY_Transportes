package com.espe.test2.model;

import java.sql.Date;

public class Viaje {
    private int id;
    private String origen;
    private String destino;
    private Date fecha;
    private int idVehiculo;   // FK
    private int idConductor;  // FK

    // Campos extra solo para mostrar nombres en la tabla (no se guardan en BD directo)
    private String nombreConductor;
    private String placaVehiculo;

    public Viaje() {}

    public Viaje(int id, String origen, String destino, Date fecha, int idVehiculo, int idConductor) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.fecha = fecha;
        this.idVehiculo = idVehiculo;
        this.idConductor = idConductor;
    }

    // Getters y Setters normales
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }
    public int getIdConductor() { return idConductor; }
    public void setIdConductor(int idConductor) { this.idConductor = idConductor; }

    // Getters y Setters para los nombres (visualización)
    public String getNombreConductor() { return nombreConductor; }
    public void setNombreConductor(String nombreConductor) { this.nombreConductor = nombreConductor; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }
}