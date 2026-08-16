package controlador;

import modelo.Autor;
import java.util.ArrayList;
import java.util.Scanner;

public class AutorController {
    private ArrayList<Autor> listaAutores = new ArrayList<>();

    public void registrarAutor(Scanner scanner) {
        System.out.println("\n--- REGISTRAR NUEVO AUTOR ---");

        System.out.print("Ingrese ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        String nombre;
        while (true) {
            System.out.print("Ingrese Nombre: ");
            nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("❌ Error: El nombre del autor no puede estar vacío.");
            } else {
                break;
            }
        }

        System.out.print("Ingrese Nacionalidad: ");
        String nacionalidad = scanner.nextLine();

        Autor nuevoAutor = new Autor(id, nombre, nacionalidad);
        listaAutores.add(nuevoAutor);
        System.out.println("¡Autor registrado exitosamente!\n");
    }

    public void listarAutores() {
        System.out.println("\n--- LISTA DE AUTORES ---");
        if (listaAutores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            for (Autor a : listaAutores) {
                System.out.println(a);
            }
        }
        System.out.println();
    }
}