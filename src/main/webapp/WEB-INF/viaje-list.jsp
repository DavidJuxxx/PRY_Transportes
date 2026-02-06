<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestión de Transportes</title>
    <style>
        body { font-family: "Segoe UI", sans-serif; background-color: #f4f4f9; margin: 40px; }
        h1 { color: #333; }
        .container { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }

        /* Botón verde para nuevo viaje */
        .btn-new { background-color: #28a745; color: white; padding: 10px 15px; text-decoration: none; border-radius: 5px; font-weight: bold; }
        .btn-new:hover { background-color: #218838; }

        /* Tabla moderna */
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background-color: #007bff; color: white; }
        tr:hover { background-color: #f1f1f1; }

        /* Enlaces de acción */
        .actions a { text-decoration: none; margin-right: 10px; font-weight: bold; }
        .edit { color: #ffc107; } /* Amarillo */
        .delete { color: #dc3545; } /* Rojo */
    </style>
</head>
<body>
<div class="container">
    <h1>🚍 Lista de Viajes</h1>
    <br>
    <a href="viajes?action=new" class="btn-new">+ Nuevo Viaje</a>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Origen</th>
            <th>Destino</th>
            <th>Fecha</th>
            <th>Vehículo (Placa)</th>
            <th>Conductor</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="v" items="${listViajes}">
            <tr>
                <td><c:out value="${v.id}" /></td>
                <td><c:out value="${v.origen}" /></td>
                <td><c:out value="${v.destino}" /></td>
                <td><c:out value="${v.fecha}" /></td>
                <td><c:out value="${v.placaVehiculo}" /></td>
                <td><c:out value="${v.nombreConductor}" /></td>
                <td class="actions">
                    <a href="viajes?action=edit&id=${v.id}" class="edit">Editar</a>
                    <a href="viajes?action=delete&id=${v.id}" class="delete" onclick="return confirm('¿Seguro que deseas eliminar este viaje?');">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>