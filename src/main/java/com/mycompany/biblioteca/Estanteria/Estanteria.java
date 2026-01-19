/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.Estanteria;
//import com.mycompany.biblioteca.Libros;

/**
 *
 * @author User
 */
public class Estanteria implements IEstanteria {

    public Libros[] compartimentos = new Libros[30];
    private int codigo;
    private int totalLibros;

    // ============================
    // 1. AGREGAR LIBROS
    // ============================
    @Override
    public boolean agregarLibros(Libros libro) {
        if (totalLibros < compartimentos.length) {
            compartimentos[totalLibros] = libro;
            totalLibros++;
            return true;
        }
        return false;
    }

    
    @Override
    public boolean listarCompartimentos() {

        boolean hayLibros = false;

        for (int i = 0; i < compartimentos.length; i++) {
            if (compartimentos[i] != null) {
                System.out.println("Compartimento " + i + ": OCUPADO");
                hayLibros = true;
            } else {
                System.out.println("Compartimento " + i + ": LIBRE");
            }
        }

        return hayLibros;
    }

    // ============================
    // 4. ASIGNAR LIBRO A COMPARTIMENTO
    // retorna mensaje String del resultado
    // ============================
    @Override
    public String asignarLibro(int pos, String libro) {

        if (pos < 0 || pos >= compartimentos.length) {
            return "Posición inválida.";
        }

        if (compartimentos[pos] != null) {
            return "El compartimento ya tiene un libro.";
        }

        // Crear un libro simple si solo entra el título
        compartimentos[pos] = new Libros(pos, libro, "Desconocido", "N/A", EstadosLibros.DISPONIBLE);

        return "Libro asignado correctamente.";
    }

    // ============================
    // 5. REEMPLAZAR LIBRO
    // ============================
    @Override
    public void reemplazarLibro(int pos, String libro) {

        if (pos < 0 || pos >= compartimentos.length) {
            System.out.println("Posición inválida.");
            return;
        }

        compartimentos[pos] = new Libros(pos, libro, "Desconocido", "N/A", EstadosLibros.DISPONIBLE);

        System.out.println("Libro reemplazado correctamente.");
    }

    // ============================
    // 6. CONSULTAR POR COMPARTIMENTO
    // ============================
    @Override
    public Libros consultarPorCompartimento(int pos) {
        if (pos < 0 || pos >= compartimentos.length) {
            return null;
        }
        return compartimentos[pos];
    }

    // ============================
    // 7. LISTAR LIBROS (RETORNA ARREGLO)
    // ============================
    @Override
    public Libros[] listarLibros() {
        return compartimentos;
    }
}
