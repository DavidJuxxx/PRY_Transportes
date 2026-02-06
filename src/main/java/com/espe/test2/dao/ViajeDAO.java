package com.espe.test2.dao;

import com.espe.test2.utils.DbTransportes; // Asegúrate de que este nombre coincida con tu archivo de conexión
import com.espe.test2.model.Conductor;
import com.espe.test2.model.Vehiculo;
import com.espe.test2.model.Viaje;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViajeDAO {

    // 1. LISTAR VIAJES (Con JOIN para ver nombres y placas)
    public List<Viaje> findAll() throws SQLException {
        List<Viaje> list = new ArrayList<>();
        // Este SQL une las 3 tablas para mostrar datos legibles
        String sql = "SELECT v.id_viaje, v.origen, v.destino, v.fecha, " +
                "veh.id_vehiculo, veh.placa, " +
                "c.id_conductor, c.nombres " +
                "FROM viaje v " +
                "JOIN vehiculo veh ON v.id_vehiculo = veh.id_vehiculo " +
                "JOIN conductor c ON v.id_conductor = c.id_conductor";

        try (Connection conn = DbTransportes.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Viaje viaje = new Viaje();
                viaje.setId(rs.getInt("id_viaje"));
                viaje.setOrigen(rs.getString("origen"));
                viaje.setDestino(rs.getString("destino"));
                viaje.setFecha(rs.getDate("fecha"));
                viaje.setIdVehiculo(rs.getInt("id_vehiculo"));
                viaje.setIdConductor(rs.getInt("id_conductor"));

                // Estos son los campos extra para mostrar en la tabla
                viaje.setPlacaVehiculo(rs.getString("placa"));
                viaje.setNombreConductor(rs.getString("nombres"));

                list.add(viaje);
            }
        }
        return list;
    }

    // 2. CREAR UN NUEVO VIAJE
    public void insert(Viaje viaje) throws SQLException {
        String sql = "INSERT INTO viaje (origen, destino, fecha, id_vehiculo, id_conductor) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbTransportes.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, viaje.getOrigen());
            stmt.setString(2, viaje.getDestino());
            stmt.setDate(3, viaje.getFecha());
            stmt.setInt(4, viaje.getIdVehiculo());
            stmt.setInt(5, viaje.getIdConductor());
            stmt.executeUpdate();
        }
    }

    // 3. ELIMINAR VIAJE
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM viaje WHERE id_viaje = ?";
        try (Connection conn = DbTransportes.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // 4. BUSCAR POR ID (Para editar)
    public Viaje findById(int id) throws SQLException {
        String sql = "SELECT * FROM viaje WHERE id_viaje = ?";
        try (Connection conn = DbTransportes.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Viaje(
                            rs.getInt("id_viaje"),
                            rs.getString("origen"),
                            rs.getString("destino"),
                            rs.getDate("fecha"),
                            rs.getInt("id_vehiculo"),
                            rs.getInt("id_conductor")
                    );
                }
            }
        }
        return null;
    }

    // 5. ACTUALIZAR VIAJE
    public void update(Viaje viaje) throws SQLException {
        String sql = "UPDATE viaje SET origen=?, destino=?, fecha=?, id_vehiculo=?, id_conductor=? WHERE id_viaje=?";
        try (Connection conn = DbTransportes.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, viaje.getOrigen());
            stmt.setString(2, viaje.getDestino());
            stmt.setDate(3, viaje.getFecha());
            stmt.setInt(4, viaje.getIdVehiculo());
            stmt.setInt(5, viaje.getIdConductor());
            stmt.setInt(6, viaje.getId());
            stmt.executeUpdate();
        }
    }

    // === MÉTODOS EXTRA PARA LLENAR LOS COMBOS (SELECTS) DEL FORMULARIO ===

    public List<Vehiculo> getAllVehiculos() throws SQLException {
        List<Vehiculo> list = new ArrayList<>();
        try (Connection conn = DbTransportes.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vehiculo")) {
            while (rs.next()) {
                list.add(new Vehiculo(rs.getInt("id_vehiculo"), rs.getString("placa"), rs.getString("marca")));
            }
        }
        return list;
    }

    public List<Conductor> getAllConductores() throws SQLException {
        List<Conductor> list = new ArrayList<>();
        try (Connection conn = DbTransportes.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM conductor")) {
            while (rs.next()) {
                list.add(new Conductor(rs.getInt("id_conductor"), rs.getString("nombres"), rs.getString("licencia")));
            }
        }
        return list;
    }
}