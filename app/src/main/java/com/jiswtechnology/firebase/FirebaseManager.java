package com.jiswtechnology.firebase;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;

public class FirebaseManager {

    // ====================================
    // AUTH
    // ====================================

    public static FirebaseAuth auth =
            FirebaseAuth.getInstance();

    // ====================================
    // FIRESTORE
    // ====================================

    public static FirebaseFirestore firestore =
            FirebaseFirestore.getInstance();

    // ====================================
    // STORAGE
    // ====================================

    public static FirebaseStorage storage =
            FirebaseStorage.getInstance();

    // ====================================
    // COLECCIONES
    // ====================================

    public static CollectionReference getProductosCollection() {

        return firestore.collection("productos");
    }

    public static CollectionReference getUsuariosCollection() {

        return firestore.collection("usuarios");
    }

    public static CollectionReference getPedidosCollection() {

        return firestore.collection("pedidos");
    }
}