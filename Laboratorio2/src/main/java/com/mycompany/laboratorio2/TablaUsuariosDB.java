/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio2;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author Angel Sotoy
 */
public class TablaUsuariosDB {
    
    public static void Usuarios(){
        String sql = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                nombreUsuario TEXT NOT NULL UNIQUE,
                correo TEXT NOT NULL,
                tipo TEXT NOT NULL,
                contrasena TEXT NOT NULL,
                estado TEXT NOT NULL DEFAULT 'Activo'
            )
        """;
        
        
        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
                     
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        

    }
}
