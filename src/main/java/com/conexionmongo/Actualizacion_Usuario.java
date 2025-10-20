package com.conexionmongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.Scanner;

/**
 * Clase Actualizacion_Usuario
 * ---------------------------
 * Permite actualizar los datos de un usuario en la colección "usuarios" de MongoDB.
 * Proporciona un menú para seleccionar qué campo del usuario se desea modificar.
 */
public class Actualizacion_Usuario {

    /**
     * Método actualizacionUsuario
     * ---------------------------
     * Solicita al usuario la cédula del usuario a actualizar y permite modificar
     * campos como nombre, cédula, teléfono, correo y contraseña.
     *
     * @param database Objeto MongoDatabase que representa la conexión a la base de datos.
     */
    public void actualizacionUsuario(MongoDatabase database) {
        // Scanner para leer la entrada del usuario desde consola
        Scanner sc = new Scanner(System.in);

        // Obtener la colección "usuarios" de la base de datos
        MongoCollection<Document> collection = database.getCollection("usuarios");

        // Solicitar la cédula del usuario a actualizar
        System.out.println("=== Actualizar Usuario ===");
        System.out.println("Ingrese la cédula del usuario a actualizar");
        String cedula = sc.nextLine().trim();
        System.out.println("Cédula ingresada: [" + cedula + "]");

        // Buscar el usuario por cédula
        Document usuario = collection.find(Filters.eq("cedula", cedula)).first();

        if (usuario == null) {
            // Si no se encuentra el usuario, mostrar mensaje y salir
            System.out.println("❌ No se encontró un usuario con esa cédula.");
            return;
        }

        System.out.println("Usuario encontrado: " + usuario.toJson());

        // Mostrar menú de campos que se pueden actualizar
        System.out.println("\nSeleccione el campo que desea actualizar:");
        System.out.println("1. Nombre");
        System.out.println("2. Cédula");
        System.out.println("3. Teléfono");
        System.out.println("4. Correo");
        System.out.println("5. Contraseña");
        System.out.print("Opción que desea actualizar: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // Limpiar buffer de entrada

        switch (opcion) {
            case 1:
                // Actualizar nombre
                System.out.print("Nuevo nombre: ");
                String nuevoNombre = sc.nextLine();
                collection.updateOne(Filters.eq("cedula", cedula), Updates.set("nombre", nuevoNombre));
                break;

            case 2:
                // Actualizar cédula
                System.out.print("Nueva cédula: ");
                String nuevaCedula = sc.nextLine();

                // Validar que la cédula sea solo números
                if (!nuevaCedula.matches("\\d+")) {
                    System.out.println("⚠️ La cédula solo puede contener números.");
                    return;
                }

                collection.updateOne(Filters.eq("cedula", cedula), Updates.set("cedula", nuevaCedula));
                break;

            case 3:
                // Actualizar teléfono
                System.out.print("Nuevo teléfono: ");
                String nuevoTelefono = sc.nextLine();

                // Validar que el teléfono sea solo números
                if (!nuevoTelefono.matches("\\d+")) {
                    System.out.println("⚠️ El teléfono solo puede contener números.");
                    return;
                }

                collection.updateOne(Filters.eq("cedula", cedula), Updates.set("telefono", nuevoTelefono));
                break;

            case 4:
                // Actualizar correo
                System.out.print("Nuevo correo: ");
                String nuevoCorreo = sc.nextLine();
                collection.updateOne(Filters.eq("cedula", cedula), Updates.set("correo", nuevoCorreo));
                break;

            case 5:
                // Actualizar contraseña
                System.out.print("Nueva contraseña: ");
                String nuevaContrasena = sc.nextLine();
                collection.updateOne(Filters.eq("cedula", cedula), Updates.set("contrasena", nuevaContrasena));
                break;

            default:
                // Opción inválida
                System.out.println("❌ Opción no válida.");
                return;
        }

        // Confirmación de actualización
        System.out.println("✅ Usuario actualizado correctamente.");
    }
}
