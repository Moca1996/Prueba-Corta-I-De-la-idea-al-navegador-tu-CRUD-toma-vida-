/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    Conexion conexion = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // LISTAR TODAS LAS MASCOTAS
    public List<Mascota> listar() {

        List<Mascota> lista = new ArrayList<>();

        String sql = "SELECT * FROM mascotas";

        try {

            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                Mascota mascota = new Mascota();

                mascota.setId(rs.getInt("id"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEspecie(rs.getString("especie"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setImagen(rs.getString("imagen"));

                lista.add(mascota);
            }

        } catch (Exception e) {

            System.out.println("Error al listar: " + e.getMessage());

        } finally {

            conexion.cerrarConexion();

        }

        return lista;
    }

    // AGREGAR MASCOTA
    public boolean agregar(Mascota mascota) {

        String sql = "INSERT INTO mascotas(nombre, especie, edad, imagen) VALUES(?,?,?,?)";

        try {

            con = conexion.conectar();
            ps = con.prepareStatement(sql);

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setInt(3, mascota.getEdad());
            ps.setString(4, mascota.getImagen());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error al agregar: " + e.getMessage());

            return false;

        } finally {

            conexion.cerrarConexion();

        }

    }

    // BUSCAR POR ID
    public Mascota buscar(int id) {

        Mascota mascota = new Mascota();

        String sql = "SELECT * FROM mascotas WHERE id=?";

        try {

            con = conexion.conectar();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            rs = ps.executeQuery();

            while (rs.next()) {

                mascota.setId(rs.getInt("id"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEspecie(rs.getString("especie"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setImagen(rs.getString("imagen"));

            }

        } catch (Exception e) {

            System.out.println("Error al buscar: " + e.getMessage());

        } finally {

            conexion.cerrarConexion();

        }

        return mascota;

    }

    // ACTUALIZAR
    public boolean actualizar(Mascota mascota) {

        String sql = "UPDATE mascotas SET nombre=?, especie=?, edad=?, imagen=? WHERE id=?";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setInt(3, mascota.getEdad());
            ps.setString(4, mascota.getImagen());
            ps.setInt(5, mascota.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error al actualizar: " + e.getMessage());

            return false;

        } finally {

            conexion.cerrarConexion();

        }

    }

    // ELIMINAR
    public boolean eliminar(int id) {

        String sql = "DELETE FROM mascotas WHERE id=?";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error al eliminar: " + e.getMessage());

            return false;

        } finally {

            conexion.cerrarConexion();

        }

    }

}
