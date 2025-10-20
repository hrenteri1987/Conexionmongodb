package com.conexionmongo;

import com.mongodb.client.MongoDatabase;
import java.util.Scanner;

/**
 * Clase Test_Consulta
 * -------------------
 * Permite al usuario realizar consultas sobre la colección de usuarios en MongoDB.
 * Proporciona un menú interactivo para buscar usuarios por cédula o por nombre.
 */
public class Test_Consulta {

    /**
     * Método consultarUsuario
     * -----------------------
     * Muestra un menú de opciones para consultar usuarios en la base de datos.
     * Permite buscar por cédula o por nombre, utilizando la clase Usuario_Consulta.
     *
     * @param database Objeto MongoDatabase que representa la conexión a la base de datos.
     */
    public void consultarUsuario(MongoDatabase database) {
        // Scanner para leer la entrada del usuario desde consola
        Scanner sc = new Scanner(System.in);

        // Crear instancia de Usuario_Consulta para ejecutar las consultas en MongoDB
        Usuario_Consulta usuarioConsulta = new Usuario_Consulta(database);

        boolean seguir = true; // Variable de control para el bucle del menú
        while (seguir) {
            // Mostrar menú de opciones al usuario
            System.out.println("\n=== MENÚ DE CONSULTA ===");
            System.out.println("1. Buscar por cédula");
            System.out.println("2. Buscar por nombre");
            System.out.println("3. Volver al menú principal");
            System.out.print("Opción: ");

            int opcion = sc.nextInt(); // Leer opción elegida
            sc.nextLine(); // Limpiar buffer de entrada para evitar problemas al leer cadenas

            switch (opcion) {
                case 1:
                    // Opción: Buscar por cédula
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.nextLine();
                    usuarioConsulta.consultarPorCedula(cedula); // Llamada al método de consulta
                    break;
                case 2:
                    // Opción: Buscar por nombre
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    usuarioConsulta.consultarPorNombre(nombre); // Llamada al método de consulta
                    break;
                case 3:
                    // Opción: Salir del menú
                    seguir = false;
                    System.out.println("🔙 Volviendo al menú principal...");
                    break;
                default:
                    // Opción inválida
                    System.out.println("❌ Opción inválida");
            }
        }
    }
}
