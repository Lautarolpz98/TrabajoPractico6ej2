/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sgbiblioteca;



/**
 *
 * @author lauta
 */
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        if (isbn != null && !isbn.equals("") && titulo != null && !titulo.equals("") && autor != null) {
            libros.add(new Libro(isbn, titulo, anioPublicacion, autor));
            System.out.println("Libro agregado: " + titulo);
        } else {
            System.out.println("Datos invalidos. No se pudo agregar el libro.");
        }
    }

    public void listarLibros() {
        System.out.println("\n=== Libros disponibles en la biblioteca '" + nombre + "' ===");
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            for (Libro libro : libros) {
                System.out.println(libro.toString());
                System.out.println("-------------------------------");
            }
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public void eliminarLibro(String isbn) {
        Libro encontrado = buscarLibroPorIsbn(isbn);
        if (encontrado != null) {
            libros.remove(encontrado);
            System.out.println("Libro eliminado: " + encontrado.getTitulo());
        } else {
            System.out.println("No se encontro un libro con el ISBN " + isbn);
        }
    }

    public int obtenerCantidadLibros() {
        return libros.size();
    }

    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\nLibros publicados en el anio " + anio + ":");
        boolean encontrado = false;

        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                System.out.println(libro.toString());
                System.out.println("-------------------------------");
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron libros de ese anio.");
        }
    }

    public void mostrarAutoresDisponibles() {
        System.out.println("\nAutores disponibles en la biblioteca '" + nombre + "':");
        List<String> idsMostrados = new ArrayList<>();

        for (Libro libro : libros) {
            Autor autor = libro.getAutor();
            if (!idsMostrados.contains(autor.getId())) {
                System.out.println(autor.toString());
                System.out.println("-------------------------------");
                idsMostrados.add(autor.getId());
            }
        }
    }
}
