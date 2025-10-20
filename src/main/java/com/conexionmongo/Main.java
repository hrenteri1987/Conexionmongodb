/**
 * Clase principal del proyecto: Market Community
 * ----------------------------------------------
 * Autor: Hamleth Andrés Rentería , Deiner conde y Stefa torres
 * Descripción:
 * Este programa permite gestionar los usuarios del sistema Market Community.
 * Desde aquí, el usuario puede:
 *   1. Registrar un nuevo usuario
 *   2. Consultar los usuarios guardados
 *   3. Actualizar los datos de un usuario
 *   4. Eliminar un usuario existente
 *   5. Salir del sistema
 *
 * El programa se conecta a la base de datos MongoDB "Market_Community"
 * y utiliza diferentes clases para realizar cada acción del menú.
 */

package com.conexionmongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Dirección de conexión a MongoDB (en este caso, se usa una conexión local)
        String uri = "mongodb://localhost:27017";

        // try-with-resources garantiza que la conexión y el Scanner se cierren correctamente
        try (MongoClient mongoClient = MongoClients.create(uri);
             Scanner sc = new Scanner(System.in)) {

            // Conectarse a la base de datos llamada "Market_Community"
            MongoDatabase database = mongoClient.getDatabase("Market_Community");
            System.out.println("✅ Conectado a la base de datos: " + database.getName());

            int opcion;

            // Menú principal de opciones del sistema
            do {
                System.out.println("\n=== MENÚ PRINCIPAL ===");
                System.out.println("1. Registrar usuario");
                System.out.println("2. Consultar usuario");
                System.out.println("3. Actualizar usuario");
                System.out.println("4. Eliminar usuario");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                // Capturar la opción que el usuario ingrese
                opcion = sc.nextInt();
                sc.nextLine(); // Limpia el buffer del Scanner

                // Dependiendo de la opción elegida, se llama a la clase correspondiente
                switch (opcion) {

                    case 1:
                        // Registrar un nuevo usuario
                        Registro_Usuario registro = new Registro_Usuario();
                        registro.registrarUsuario(database);
                        break;

                    case 2:
                        // Consultar un usuario existente
                        Test_Consulta consulta = new Test_Consulta();
                        consulta.consultarUsuario(database);
                        break;

                    case 3:
                        // Actualizar datos de un usuario
                        Actualizacion_Usuario actualizar = new Actualizacion_Usuario();
                        actualizar.actualizacionUsuario(database);
                        break;

                    case 4:
                        // Eliminar un usuario
                        Eliminacion_Usuario eliminar = new Eliminacion_Usuario();
                        eliminar.eliminarUsuario(database);
                        break;

                    case 5:
                        // Salir del sistema
                        System.out.println("👋 Saliendo del sistema...");
                        break;

                    default:
                        // Opción no válida
                        System.out.println("❌ Opción no válida, intenta de nuevo.");
                }

            } while (opcion != 5); // El menú se repite hasta que el usuario elija salir

        } catch (Exception e) {
            // Muestra un mensaje si ocurre algún error general
            System.out.println("❌ Error general: " + e.getMessage());
        }
    }
}
