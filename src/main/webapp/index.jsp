<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sistema de Transporte</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        /* Estilos personalizados sobre Bootstrap */
        body {
            background-color: #f8f9fa;
        }
        .hero-section {
            background: linear-gradient(135deg, #0061f2 0%, #00ba88 100%); /* Degradado Azul-Verde */
            color: white;
            padding: 80px 0;
            margin-bottom: 40px;
            border-radius: 0 0 50px 50px; /* Curva moderna abajo */
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        .feature-card {
            border: none;
            transition: transform 0.3s;
            box-shadow: 0 5px 15px rgba(0,0,0,0.05);
        }
        .feature-card:hover {
            transform: translateY(-10px); /* Efecto de levitación al pasar el mouse */
            box-shadow: 0 15px 30px rgba(0,0,0,0.1);
        }
        .icon-box {
            font-size: 3rem;
            color: #0061f2;
            margin-bottom: 15px;
        }
        .btn-ingresar {
            background-color: white;
            color: #0061f2;
            font-weight: bold;
            padding: 12px 30px;
            border-radius: 30px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }
        .btn-ingresar:hover {
            background-color: #f1f1f1;
            color: #004bb5;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="#">
            <i class="fa-solid fa-truck-fast"></i> TransLogística
        </a>
    </div>
</nav>

<header class="hero-section text-center">
    <div class="container">
        <h1 class="display-4 fw-bold">Gestión Inteligente de Transportes</h1>
        <p class="lead mb-4">Administra vehículos, conductores y rutas de forma centralizada y eficiente.</p>

        <a href="viajes" class="btn btn-ingresar btn-lg">
            <i class="fa-solid fa-right-to-bracket"></i> Ingresar al Sistema
        </a>
    </div>
</header>

<div class="container mb-5">
    <div class="row text-center">

        <div class="col-md-4 mb-4">
            <div class="card feature-card h-100 p-4">
                <div class="card-body">
                    <div class="icon-box"><i class="fa-solid fa-bus"></i></div>
                    <h4 class="card-title">Flota Vehicular</h4>
                    <p class="card-text text-muted">Control total sobre las unidades de transporte, marcas y placas registradas.</p>
                </div>
            </div>
        </div>

        <div class="col-md-4 mb-4">
            <div class="card feature-card h-100 p-4">
                <div class="card-body">
                    <div class="icon-box"><i class="fa-solid fa-id-card"></i></div>
                    <h4 class="card-title">Conductores</h4>
                    <p class="card-text text-muted">Gestión de personal calificado y validación de licencias profesionales.</p>
                </div>
            </div>
        </div>

        <div class="col-md-4 mb-4">
            <div class="card feature-card h-100 p-4">
                <div class="card-body">
                    <div class="icon-box"><i class="fa-solid fa-map-location-dot"></i></div>
                    <h4 class="card-title">Logística de Viajes</h4>
                    <p class="card-text text-muted">Asignación eficiente de rutas, orígenes y destinos en tiempo real.</p>
                </div>
            </div>
        </div>

    </div>
</div>

<footer class="text-center py-4 text-muted border-top mt-auto">
    <div class="container">
        <small>&copy; 2026 TransLogística S.A. - Desarrollado para Programación Web</small>
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>