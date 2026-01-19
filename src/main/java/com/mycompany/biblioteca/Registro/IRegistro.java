/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.biblioteca.Registro;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public interface IRegistro {
        public boolean agregarLector(Lectores lector);
        public boolean depurarDuplicados(String cedula);
        public boolean eliminarRegistro(String cedula) ;
        public ArrayList<Lectores> buscarRegistros(String cedula);
        public ArrayList<Lectores> buscarRegistrosPorBarrio(String barrio);
        public int contarRegistros(String barrio);
        public ArrayList<Lectores> listarRegistros();
}
