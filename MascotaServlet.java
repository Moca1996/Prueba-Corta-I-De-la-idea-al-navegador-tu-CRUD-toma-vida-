package controlador;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Mascota;
import modelo.MascotaDAO;

/**
 * Servlet controlador para el CRUD de Mascotas.
 * Recibe un parametro "action" que determina la operacion a realizar:
 * listar, nuevo, agregar, editar, actualizar, eliminar.
 *
 * @author Usuario
 */
@WebServlet(name = "MascotaServlet", urlPatterns = {"/MascotaServlet"})
public class MascotaServlet extends HttpServlet {

    private final MascotaDAO dao = new MascotaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    private void procesar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "listar";
        }

        try {
            switch (action) {

                case "nuevo":
                    // Muestra el formulario vacio para agregar
                    request.getRequestDispatcher("agregar.jsp").forward(request, response);
                    break;

                case "agregar":
                    agregarMascota(request);
                    response.sendRedirect("MascotaServlet?mensaje=agregado");
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Mascota mascotaEditar = dao.buscar(idEditar);
                    request.setAttribute("mascota", mascotaEditar);
                    request.getRequestDispatcher("editar.jsp").forward(request, response);
                    break;

                case "actualizar":
                    actualizarMascota(request);
                    response.sendRedirect("MascotaServlet?mensaje=actualizado");
                    break;

                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    dao.eliminar(idEliminar);
                    response.sendRedirect("MascotaServlet?mensaje=eliminado");
                    break;

                case "listar":
                default:
                    List<Mascota> lista = dao.listar();
                    request.setAttribute("listaMascotas", lista);
                    request.getRequestDispatcher("index.jsp").forward(request, response);
                    break;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El id proporcionado no es valido.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    // Valida y arma el objeto Mascota para insertarlo
    private void agregarMascota(HttpServletRequest request) {

        String nombre = request.getParameter("nombre");
        String especie = request.getParameter("especie");
        String edadStr = request.getParameter("edad");
        String imagen = request.getParameter("imagen");

        if (nombre != null && !nombre.trim().isEmpty()
                && especie != null && !especie.trim().isEmpty()
                && edadStr != null && !edadStr.trim().isEmpty()) {

            int edad = Integer.parseInt(edadStr);

            // Si no envian imagen, se deja una por defecto (placeholder)
            if (imagen == null || imagen.trim().isEmpty()) {
                imagen = "https://via.placeholder.com/300x200?text=Sin+Imagen";
            }

            Mascota mascota = new Mascota(0, nombre, especie, edad, imagen);
            dao.agregar(mascota);
        }
    }

    // Valida y arma el objeto Mascota para actualizarlo
    private void actualizarMascota(HttpServletRequest request) {

        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String especie = request.getParameter("especie");
        String edadStr = request.getParameter("edad");
        String imagen = request.getParameter("imagen");

        if (idStr != null && nombre != null && !nombre.trim().isEmpty()
                && especie != null && !especie.trim().isEmpty()
                && edadStr != null && !edadStr.trim().isEmpty()) {

            int id = Integer.parseInt(idStr);
            int edad = Integer.parseInt(edadStr);

            if (imagen == null || imagen.trim().isEmpty()) {
                imagen = "https://via.placeholder.com/300x200?text=Sin+Imagen";
            }

            Mascota mascota = new Mascota(id, nombre, especie, edad, imagen);
            dao.actualizar(mascota);
        }
    }
}
