package com.conexionmongo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;

import java.util.Scanner;

/**
 * Clase Eliminacion_Usuario
 * --------------------------
 * Permite eliminar un usuario de la colección "usuarios" en MongoDB.
 * Solicita la cédula del usuario y pide confirmación antes de eliminarlo.
 */
public class Eliminacion_Usuario {

    /**
     * Método eliminarUsuario
     * ----------------------
     * Solicita al usuario la cédula del usuario que desea eliminar.
     * Muestra los datos del usuario encontrado y pide confirmación antes de proceder.
     *
     * @param database Objeto MongoDatabase que representa la conexión a la base de datos.
     */
    public void eliminarUsuario(MongoDatabase database) {
        // Scanner para leer la entrada del usuario desde consola
        Scanner sc = new Scanner(System.in);

        // Obtener la colección "usuarios" de la base de datos
        MongoCollection<Document> collection = database.getCollection("usuarios");

        // Solicitar cédula del usuario a eliminar
        System.out.println("🗑️ === Eliminar usuario ===");
        System.out.print("Ingrese la cédula del usuario que desea eliminar: ");
        String cedula = sc.nextLine().trim();

        // Buscar usuario por cédula
        Document usuario = collection.find(Filters.eq("cedula", cedula)).first();

        if (usuario == null) {
            // Si no se encuentra el usuario, mostrar mensaje y salir
            System.out.println("⚠️ No se encontró ningún usuario con esa cédula.");
            return;
        }

        // Mostrar datos del usuario antes de eliminar
        System.out.println("✅ Usuario encontrado:");
        System.out.println(usuario.toJson());

        // Pedir confirmación antes de eliminar
        System.out.print("¿Está seguro de eliminar este usuario? (si/no): ");
        String confirmacion = sc.nextLine().trim().toLowerCase();

        if (confirmacion.equals("si")) {
            // Eliminar usuario de la colección
            collection.deleteOne(Filters.eq("cedula", cedula));
            System.out.println("🗑️ Usuario eliminado correctamente.");
        } else {
            // Cancelar eliminación
            System.out.println("❌ Eliminación cancelada.");
        }
    }
}
