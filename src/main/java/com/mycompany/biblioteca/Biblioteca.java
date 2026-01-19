/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.biblioteca;

import com.mycompany.biblioteca.Estanteria.EstadosLibros;
import com.mycompany.biblioteca.Estanteria.Estanteria;
import com.mycompany.biblioteca.Estanteria.Libros;
import com.mycompany.biblioteca.Registro.Lectores;
import com.mycompany.biblioteca.Registro.Registros;
import com.mycompany.biblioteca.Tarjeta.TiposTarjetas;


/**
 *
 * @author User
 */
public class Biblioteca {

    public static void main(String[] args) {
       
        
        Estanteria estanteria = new Estanteria();
        estanteria.agregarLibros(new Libros(1, "Red", "Jorge", "Terror", EstadosLibros.PRESTADO));
        estanteria.agregarLibros(new Libros(2, "Jorge el curioso", "Jorge", "Comedia", EstadosLibros.DISPONIBLE));
        estanteria.listarCompartimentos();
        estanteria.consultarPorCompartimento(2);
        estanteria.consultarPorCompartimento(1);
        Lectores lector1 = new Lectores("1719753849", "28 de marzo", "3");
        Lectores lector2 = new Lectores("2200487129", "Guadalupe llori", "4");
        Lectores lector3 = new Lectores("2250131023", "Luis guerra", "5");
        Lectores lector4 = new Lectores("2200487129", "El rancho", "6");
        Lectores lector5 = new Lectores("2200000674", "Guadalupe llori", "7");
        Registros registros = new Registros();
        lector1.registrarLector(TiposTarjetas.LECTOR);
        lector2.registrarLector(TiposTarjetas.COORDINADOR);
        lector3.registrarLector(TiposTarjetas.VOLUNTARIO);
        lector4.registrarLector(TiposTarjetas.LECTOR);
        lector5.registrarLector(TiposTarjetas.VOLUNTARIO);
        
        registros.agregarLector(lector1);
        registros.agregarLector(lector2);
        registros.agregarLector(lector3);
        registros.agregarLector(lector4);
        registros.agregarLector(lector5);
        
        registros.listarRegistros();
        registros.depurarDuplicados("2200487129");
        registros.buscarRegistros("2250131023");
        registros.buscarRegistrosPorBarrio("Guadalupe llori");
        registros.contarRegistros("Guadalupe llori");
        registros.eliminarRegistro("1719753849");
        registros.listarRegistros();
    }
}
