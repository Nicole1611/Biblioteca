/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.Estanteria;

import com.mycompany.biblioteca.Estanteria.EstadosLibros;

/**
 *
 * @author User
 */
public class Libros {
    private int codigo;
    private String titulo;
    private String autor;
    private String genero;
    private EstadosLibros estado;

    public Libros(int codigo, String titulo, String autor, String genero, EstadosLibros estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public EstadosLibros getEstado() {
        return estado;
    }
}
