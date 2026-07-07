<%-- 
    Document   : index
    Created on : 5 jul 2026, 10:50:18 p. m.
    Author     : Usuario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Mascota"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Gestión de Mascotas</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">

        <nav class="navbar navbar-dark mb-4" style="background-color:#6f42c1;">
            <div class="container">
                <span class="navbar-brand mb-0 h1">Gestión de Mascotas</span>
            </div>
        </nav>

        <div class="container">

            <%-- Mensajes de confirmacion segun la accion realizada --%>
            <%
                String mensaje = request.getParameter("mensaje");
                if (mensaje != null) {
                    String texto = "";
                    if (mensaje.equals("agregado")) {
                        texto = "Mascota agregada correctamente.";
                    } else if (mensaje.equals("actualizado")) {
                        texto = "Mascota actualizada correctamente.";
                    } else if (mensaje.equals("eliminado")) {
                        texto = "Mascota eliminada correctamente.";
                    }
                    if (!texto.isEmpty()) {
            %>
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <%= texto %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <%
                    }
                }

                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
            <div class="alert alert-danger" role="alert">
                <%= error %>
            </div>
            <%
                }
            %>

            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Listado de Mascotas</h3>
                <a href="MascotaServlet?action=nuevo" class="btn btn-success">+ Agregar Mascota</a>
            </div>

            <div class="row g-4">
                <%
                    List<Mascota> lista = (List<Mascota>) request.getAttribute("listaMascotas");

                    if (lista == null || lista.isEmpty()) {
                %>
                <div class="col-12">
                    <div class="alert alert-info">No hay mascotas registradas todavía.</div>
                </div>
                <%
                    } else {
                        for (Mascota m : lista) {
                %>
                <div class="col-md-4">
                    <div class="card h-100 shadow-sm">
                        <img src="<%= m.getImagen() %>" class="card-img-top" alt="<%= m.getNombre() %>" style="height:200px; object-fit:cover;">
                        <div class="card-body">
                            <h5 class="card-title"><%= m.getNombre() %></h5>
                            <p class="card-text">
                                Especie: <%= m.getEspecie() %><br>
                                Edad: <%= m.getEdad() %> años
                            </p>
                        </div>
                        <div class="card-footer d-flex justify-content-between bg-white border-top-0">
                            <a href="MascotaServlet?action=editar&id=<%= m.getId() %>" class="btn btn-primary btn-sm">Editar</a>
                            <a href="MascotaServlet?action=eliminar&id=<%= m.getId() %>"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Seguro que desea eliminar esta mascota?');">Eliminar</a>
                        </div>
                    </div>
                </div>
                <%
                        }
                    }
                %>
            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
