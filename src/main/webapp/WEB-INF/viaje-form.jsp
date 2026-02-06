<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${viaje != null ? "Editar Viaje" : "Nuevo Viaje"}</title>
    <style>
        body { font-family: "Segoe UI", sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; height: 100vh; }
        .card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); width: 400px; }
        h2 { text-align: center; color: #333; }

        label { display: block; margin-top: 10px; font-weight: bold; color: #555; }
        input, select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }

        button { width: 100%; background-color: #007bff; color: white; padding: 10px; margin-top: 20px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }
        button:hover { background-color: #0056b3; }
        .cancel { display: block; text-align: center; margin-top: 10px; color: #666; text-decoration: none; }
    </style>
</head>
<body>
<div class="card">
    <h2>${viaje != null ? "Editar Viaje" : "Nuevo Viaje"}</h2>

    <form action="viajes" method="post">
        <input type="hidden" name="action" value="${viaje != null ? 'update' : 'insert'}" />
        <c:if test="${viaje != null}">
            <input type="hidden" name="id" value="${viaje.id}" />
        </c:if>

        <label>Origen:</label>
        <input type="text" name="origen" value="${viaje.origen}" required />

        <label>Destino:</label>
        <input type="text" name="destino" value="${viaje.destino}" required />

        <label>Fecha (YYYY-MM-DD):</label>
        <input type="date" name="fecha" value="${viaje.fecha}" required />

        <label>Vehículo:</label>
        <select name="idVehiculo" required>
            <option value="">-- Seleccione un Vehículo --</option>
            <c:forEach var="veh" items="${listVehiculos}">
                <option value="${veh.id}" <c:if test="${viaje.idVehiculo == veh.id}">selected</c:if>>
                        ${veh.marca} - ${veh.placa}
                </option>
            </c:forEach>
        </select>

        <label>Conductor:</label>
        <select name="idConductor" required>
            <option value="">-- Seleccione un Conductor --</option>
            <c:forEach var="con" items="${listConductores}">
                <option value="${con.id}" <c:if test="${viaje.idConductor == con.id}">selected</c:if>>
                        ${con.nombres} (Lic: ${con.licencia})
                </option>
            </c:forEach>
        </select>

        <button type="submit">Guardar Viaje</button>
        <a href="viajes" class="cancel">Cancelar</a>
    </form>
</div>
</body>
</html>