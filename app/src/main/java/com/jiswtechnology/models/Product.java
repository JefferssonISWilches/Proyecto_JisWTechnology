package com.jiswtechnology.models;

public class Product {

    private String nombre;
    private String precio;
    private String descripcion;
    private int imagen;

    private int cantidad;

    public Product(
            String nombre,
            String precio,
            String descripcion,
            int imagen) {

        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.imagen = imagen;

        this.cantidad = 1;
    }

    // GETTERS

    public String getNombre() {
        return nombre;
    }

    public String getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getImagen() {
        return imagen;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getSubtotal() {

        String precioLimpio =
                precio.replace("$", "")
                        .replace(".", "")
                        .replace(",", "");

        int precioNumero =
                Integer.parseInt(precioLimpio);

        return precioNumero * cantidad;
    }

    // SETTERS

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public void aumentarCantidad() {

        cantidad++;
    }

    public void disminuirCantidad() {

        if (cantidad > 1) {

            cantidad--;
        }
    }
}