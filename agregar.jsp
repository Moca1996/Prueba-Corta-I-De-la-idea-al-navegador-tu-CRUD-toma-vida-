<%-- 
    Document   : agregar
    Created on : 5 jul 2026, 10:50:43 p. m.
    Author     : Usuario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Agregar Mascota</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">

        <nav class="navbar navbar-dark mb-4" style="background-color:#6f42c1;">
            <div class="container">
                <span class="navbar-brand mb-0 h1"> Gestión de Mascotas</span>
            </div>
        </nav>

        <div class="container">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow-sm">
                        <div class="card-body">
                            <h4 class="card-title mb-3">Agregar Nueva Mascota</h4>

                            <form action="MascotaServlet" method="post">
                                <input type="hidden" name="action" value="agregar">

                                <div class="mb-3">
                                    <label class="form-label">Nombre</label>
                                    <input type="text" class="form-control" name="nombre" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Especie</label>
                                    <input type="text" class="form-control" name="especie" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Edad</label>
                                    <input type="number" class="form-control" name="edad" min="0" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">URL de la imagen</label>
                                    <input type="text" class="form-control" name="imagen"
                                           placeholder="https://ejemplo.com/imagen.jpg">
                                    <div class="form-text">Si se deja vacío se usará una imagen por defecto.</div>
                                </div>

                                <div class="d-flex justify-content-between">
                                    <a href="MascotaServlet" class="btn btn-secondary">Cancelar</a>
                                    <button type="submit" class="btn btn-success">Guardar</button>
                                </div>
                            </form>

                        </div>
                    </div>
                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
