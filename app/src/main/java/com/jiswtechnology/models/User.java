package com.jiswtechnology.models;

public class User {

    private String nombre;
    private String correo;
    private String rol;
    private String password;

    public User(
            String nombre,
            String correo,
            String rol,
            String password) {

        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getRol() {
        return rol;
    }

    public String getPassword() {
        return password;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}