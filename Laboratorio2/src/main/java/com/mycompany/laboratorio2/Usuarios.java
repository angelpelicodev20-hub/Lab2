/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio2;

/**
 *
 * @author Angel Sotoy
 */
public class Usuarios {
    private String nombre;
    private String nombreUsuario;
    private String correo;
    private String Tipo;
    private String estado;
    private String Contraseña;

    public Usuarios(String nombre, String nombreUsuario, String correo, String tipo, String Contrasena) {
        this.nombre = nombre;
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.Tipo = tipo;
        this.estado = "Activo"; // por defecto
        this.Contraseña = Contrasena;
    }

    public String getNombre() { return nombre; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getCorreo() { return correo; }
    public String getTipo() { return Tipo; }
    public String getEstado() { return estado; }
    public String getContrasena() { return Contraseña; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setTipo(String tipo) { this.Tipo = tipo; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setContrasena(String contrasena) { this.Contraseña = contrasena; }
}
