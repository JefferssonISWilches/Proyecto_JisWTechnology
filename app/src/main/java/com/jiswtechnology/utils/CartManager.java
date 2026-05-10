package com.jiswtechnology.utils;

import com.jiswtechnology.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static final List<Product> cartItems =
            new ArrayList<>();

    // AGREGAR PRODUCTO

    public static void addProduct(Product newProduct) {

        for (Product product : cartItems) {

            if (product.getNombre()
                    .equals(newProduct.getNombre())) {

                product.aumentarCantidad();

                return;
            }
        }

        cartItems.add(newProduct);
    }

    // OBTENER PRODUCTOS

    public static List<Product> getCartItems() {

        return cartItems;
    }

    // LIMPIAR CARRITO

    public static void clearCart() {

        cartItems.clear();
    }
}