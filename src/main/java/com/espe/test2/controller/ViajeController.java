package com.espe.test2.controller;

import com.espe.test2.dao.ViajeDAO;
import com.espe.test2.model.Conductor;
import com.espe.test2.model.Vehiculo;
import com.espe.test2.model.Viaje;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/viajes") // Esta es la URL que pondremos en el navegador
public class ViajeController extends HttpServlet {

    private ViajeDAO viajeDAO;

    public void init() {
        viajeDAO = new ViajeDAO();
    }

    // doGet maneja la navegación (clics en enlaces)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertViaje(request, response);
                    break;
                case "delete":
                    deleteViaje(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateViaje(request, response);
                    break;
                default:
                    listViajes(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    // doPost maneja el envío de datos de formularios
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private void listViajes(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<Viaje> listViajes = viajeDAO.findAll();
        request.setAttribute("listViajes", listViajes);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/viaje-list.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        // Cargar listas para los COMBOS (Selects)
        List<Vehiculo> vehiculos = viajeDAO.getAllVehiculos();
        List<Conductor> conductores = viajeDAO.getAllConductores();

        request.setAttribute("listVehiculos", vehiculos);
        request.setAttribute("listConductores", conductores);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/viaje-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Viaje existingViaje = viajeDAO.findById(id);

        // Cargar listas para los COMBOS también al editar
        List<Vehiculo> vehiculos = viajeDAO.getAllVehiculos();
        List<Conductor> conductores = viajeDAO.getAllConductores();

        request.setAttribute("viaje", existingViaje);
        request.setAttribute("listVehiculos", vehiculos);
        request.setAttribute("listConductores", conductores);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/viaje-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertViaje(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String origen = request.getParameter("origen");
        String destino = request.getParameter("destino");
        Date fecha = Date.valueOf(request.getParameter("fecha")); // Formato YYYY-MM-DD
        int idVehiculo = Integer.parseInt(request.getParameter("idVehiculo"));
        int idConductor = Integer.parseInt(request.getParameter("idConductor"));

        Viaje newViaje = new Viaje(0, origen, destino, fecha, idVehiculo, idConductor);
        viajeDAO.insert(newViaje);
        response.sendRedirect("viajes"); // Volver a la lista
    }

    private void updateViaje(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String origen = request.getParameter("origen");
        String destino = request.getParameter("destino");
        Date fecha = Date.valueOf(request.getParameter("fecha"));
        int idVehiculo = Integer.parseInt(request.getParameter("idVehiculo"));
        int idConductor = Integer.parseInt(request.getParameter("idConductor"));

        Viaje viaje = new Viaje(id, origen, destino, fecha, idVehiculo, idConductor);
        viajeDAO.update(viaje);
        response.sendRedirect("viajes");
    }

    private void deleteViaje(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        viajeDAO.delete(id);
        response.sendRedirect("viajes");
    }
}