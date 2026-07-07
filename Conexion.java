/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos de la base de datos
    private String url = "jdbc:mysql://localhost:3306/MascotasDB";
    private String usuario = "root";
    private String password = "Admin$1234";

    // Variable de conexión
    private Connection conexion;

    // Método para conectar
    public Connection conectar() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexión exitosa a MySQL");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

        }

        return conexion;
    }

    // Método para cerrar la conexión
    public void cerrarConexion() {

        try {

            if (conexion != null) {
                conexion.close();
            }

        } catch (SQLException e) {

            System.out.println("Error al cerrar la conexión");

        }

    }

}
