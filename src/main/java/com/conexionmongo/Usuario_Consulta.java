package com.conexionmongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Usuario_Consulta {

    private MongoCollection<Document> coleccion;

    // Constructor recibe la base de datos conectada
    public Usuario_Consulta(MongoDatabase database) {
        this.coleccion = database.getCollection("usuarios");
    }

    // Consultar usuario por cédula
    public void consultarPorCedula(String cedula) {
        Document filtro = new Document("cedula", cedula);

        try (MongoCursor<Document> cursor = coleccion.find(filtro).iterator()) {
            if (cursor.hasNext()) {
                Document doc = cursor.next();
                System.out.println("📋 Usuario encontrado:");
                System.out.println("Nombre: " + doc.getString("nombre"));
                System.out.println("Cédula: " + doc.getString("cedula"));
                System.out.println("Teléfono: " + doc.getString("telefono"));
                System.out.println("Correo: " + doc.getString("correo"));
            } else {
                System.out.println("❌ No se encontró usuario con cédula: " + cedula);
            }
        }
    }

    // Consultar usuario por nombre
    public void consultarPorNombre(String nombre) {
        Document filtro = new Document("nombre", nombre);
        try (MongoCursor<Document> cursor = coleccion.find(filtro).iterator()) {
            boolean encontrado = false;
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                System.out.println("📋 Usuario encontrado:");
                System.out.println("Nombre: " + doc.getString("nombre"));
                System.out.println("Cédula: " + doc.getString("cedula"));
                System.out.println("Teléfono: " + doc.getString("telefono"));
                System.out.println("Correo: " + doc.getString("correo"));
                encontrado = true;
            }
            if (!encontrado) {
                System.out.println("❌ No se encontró usuario con nombre: " + nombre);
            }
        }
    }
}
