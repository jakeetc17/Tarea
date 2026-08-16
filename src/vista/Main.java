package vista;

import controlador.AutorController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AutorController autorController = new AutorController();
        int opcion = 0;

        do {
            System.out.println("===== MENÚ PRINCIPAL - GESTIÓN =====");
            System.out.println("1. Registrar Autor");
            System.out.println("2. Listar Autores");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        autorController.registrarAutor(scanner);
                        break;
                    case 2:
                        autorController.listarAutores();
                        break;
                    case 3:
                        System.out.println("Saliendo del sistema. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.\n");
                }
            } else {
                System.out.println("Por favor, ingrese un número válido.\n");
                scanner.next(); // Limpiar entrada incorrecta
            }
        } while (opcion != 3);

        scanner.close();
    }
}