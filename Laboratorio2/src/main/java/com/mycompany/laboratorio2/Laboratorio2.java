/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.laboratorio2;

/**
 *
 * @author umg
 */
public class Laboratorio2 {

    public static void main(String[] args) {
        TablaUsuariosDB.Usuarios();

        java.awt.EventQueue.invokeLater(() -> {
            new Login().setVisible(true); // 
        });
    }
}
