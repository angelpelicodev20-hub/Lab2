/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio2;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Angel Sotoy
 */
public class UsuariosDB {

    public static ArrayList<Usuarios> obtenerUsuarios() {
        ArrayList<Usuarios> lista = new ArrayList();
        String sql = "select * from usuarios";

        try (Connection conn = ConexionDB.getConexion(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuarios u = new Usuarios(
                        rs.getString("nombre"),
                        rs.getString("nombreUsuario"),
                        rs.getString("correo"),
                        rs.getString("tipo"),
                        rs.getString("contrasena")
                );
                u.setEstado(rs.getString("estado"));
                lista.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener usuarios: " + e.getMessage());
        }
        return lista;
    }

    public static void InsertarUsuarios(Usuarios u) {
        String sql = "Insert into usuarios (nombre, nombreUsuario,correo,tipo,contrasena,estado) Values(?,?,?,?,?,?)";

        try (Connection conn = ConexionDB.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getNombreUsuario());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getTipo());
            ps.setString(5, u.getContrasena());
            ps.setString(6, u.getEstado());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public static void ActualizarUsuario(Usuarios u, String nombreOriginal) {
        String sql = "UPDATE usuarios SET nombre=?, nombreUsuario=?, correo=?, tipo=?, estado=? WHERE nombreUsuario=?";

        try (Connection conn = ConexionDB.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getNombreUsuario());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getTipo());
            ps.setString(5, u.getEstado());
            ps.setString(6, nombreOriginal);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public static void ActualizarContrasena(String nombreUsuario, String nuevaContrasena) {
        String sql = "UPDATE usuarios SET contrasena=? WHERE nombreUsuario=?";

        try (Connection conn = ConexionDB.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaContrasena);
            ps.setString(2, nombreUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar contraseña: " + e.getMessage());
        }

    }
    
    public static void EliminarUsuario(String nombreUsuario) {
        String sql = "DELETE FROM usuarios WHERE nombreUsuario=?";

        try (Connection conn = ConexionDB.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
