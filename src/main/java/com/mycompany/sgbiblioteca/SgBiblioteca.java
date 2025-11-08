/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sgbiblioteca;

/**
 *
 * @author lauta
 */
public class SgBiblioteca {

    public static void main(String[] args) {
       
          // 1. Creamos una biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca del Futuro");

        // 2. Creamos tres autores
        Autor a1 = new Autor("A001", "Andy Weir", "Estados Unidos");
        Autor a2 = new Autor("A002", "Liu Cixin", "China");
        Autor a3 = new Autor("A003", "Elena Ferrante", "Italia");

        // 3. Agregamos cinco libros
        biblioteca.agregarLibro("ISBN101", "El marciano", 2011, a1);
        biblioteca.agregarLibro("ISBN102", "Proyecto Hail Mary", 2021, a1);
        biblioteca.agregarLibro("ISBN201", "El problema de los tres cuerpos", 2008, a2);
        biblioteca.agregarLibro("ISBN202", "El bosque oscuro", 2015, a2);
        biblioteca.agregarLibro("ISBN301", "La amiga estupenda", 2011, a3);

        // 4. Listamos todos los libros con su informacion
        biblioteca.listarLibros();

        // 5. Buscar un libro por ISBN
        System.out.println("\nBuscamos un libro por ISBN 'ISBN201':");
        Libro encontrado = biblioteca.buscarLibroPorIsbn("ISBN201");
        if (encontrado != null) {
            System.out.println(encontrado.toString());
        } else {
            System.out.println("Libro no encontrado.");
        }

        // 6. Filtrar por anio
        biblioteca.filtrarLibrosPorAnio(2011);

        // 7. Eliminar un libro por ISBN
        biblioteca.eliminarLibro("ISBN301");

        // 8. Mostrar cantidad total de libros
        System.out.println("\nCantidad total de libros en la biblioteca: " + biblioteca.obtenerCantidadLibros());

        // 9. Mostrar autores disponibles
        biblioteca.mostrarAutoresDisponibles();
        
       
    }
}
