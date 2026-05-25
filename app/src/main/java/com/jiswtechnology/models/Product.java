package com.jiswtechnology.models;

public class Product {

    private String id;

    private String nombre;

    private String precio;

    private String descripcion;

    private String imagen;

    private int cantidad;

    // CONSTRUCTOR VACIO FIRESTORE

    public Product() {
    }

    // CONSTRUCTOR

    public Product(
            String id,
            String nombre,
            String precio,
            String descripcion,
            String imagen) {

        this.id = id;

        this.nombre = nombre;

        this.precio = precio;

        this.descripcion = descripcion;

        this.imagen = imagen;

        this.cantidad = 1;
    }

    // GETTERS

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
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

    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // CANTIDAD

    public void aumentarCantidad() {

        cantidad++;
    }

    public void disminuirCantidad() {

        if (cantidad > 1) {

            cantidad--;
        }
    }
}