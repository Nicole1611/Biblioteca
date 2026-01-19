/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.biblioteca.Estanteria;

/**
 *
 * @author User
 */
public interface IEstanteria {
    public boolean agregarLibros(Libros libro);
    public boolean listarCompartimentos() ;
    public String asignarLibro(int pos, String libro);
    public void reemplazarLibro(int pos, String libro);
    public Libros consultarPorCompartimento(int pos);
    public Libros[] listarLibros();
}