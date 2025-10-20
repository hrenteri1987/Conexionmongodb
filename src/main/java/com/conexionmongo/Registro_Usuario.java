package com.conexionmongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.Scanner;

/**
 * Clase que permite registrar nuevos usuarios dentro de la base de datos "Market_Community".
 * Aquí se piden los datos del usuario y se guardan en la colección "usuarios".
 */
public class Registro_Usuario {

    /**
     * Método que registra un usuario en la base de datos.
     * Se solicitan los datos por consola y se guardan como un documento en MongoDB.
     *
     * @param database Base de datos donde se guardará la información.
     */
    public void registrarUsuario(MongoDatabase database) {
        // Se crea el lector para capturar los datos escritos por el usuario
        Scanner sc = new Scanner(System.in);

        // Se obtiene la colección "usuarios" dentro de la base de datos
        MongoCollection<Document> coleccion = database.getCollection("usuarios");

        // Solicitar el nombre del usuario
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();

        // Validar que la cédula solo contenga números
        String cedula;
        while (true) {
            System.out.print("Ingrese cédula (solo números): ");
            cedula = sc.nextLine();
            if (cedula.matches("\\d+")) break;
            System.out.println("❌ La cédula debe contener solo números. Intente nuevamente.");
        }

        // Validar que el teléfono solo contenga números
        String telefono;
        while (true) {
            System.out.print("Ingrese teléfono (solo números): ");
            telefono = sc.nextLine();
            if (telefono.matches("\\d+")) break;
            System.out.println("❌ El teléfono debe contener solo números. Intente nuevamente.");
        }

        // Solicitar correo y contraseña
        System.out.print("Ingrese correo: ");
        String correo = sc.nextLine();

        System.out.print("Ingrese contraseña: ");
        String contrasena = sc.nextLine();

        // Crear el documento con la información del usuario
        Document usuario = new Document("nombre", nombre)
                .append("cedula", cedula)
                .append("telefono", telefono)
                .append("correo", correo)
                .append("contraseña", contrasena);

        // Insertar el documento en la colección
        coleccion.insertOne(usuario);

        // Confirmación al usuario
        System.out.println("✅ Usuario registrado con éxito: " + nombre);
    }
}
