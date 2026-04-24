/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Angel Sotoy
 */
public class ConexionDB {
    private static final String URL;
        static {
        // Obtiene la ruta del proyecto automáticamente
        String ruta = System.getProperty("user.dir") + "/laboratorio2.db";
        URL = "jdbc:sqlite:" + ruta;
    }

    public static Connection getConexion() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            conn.setAutoCommit(true);
            return conn;
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
