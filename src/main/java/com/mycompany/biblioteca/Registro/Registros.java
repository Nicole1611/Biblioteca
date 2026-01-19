/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.Registro;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Registros implements IRegistro{
    
    ArrayList <Lectores>lectores = new ArrayList<>();
    public boolean agregarLector(Lectores lector) {
        if (lector != null) {
            lectores.add(lector);
            return true;
        }
        return false;
    }

    public boolean depurarDuplicados(String cedula) {
        boolean encontrado = false;
        boolean eliminado = false;
        for (int i = 0; i < lectores.size(); i++) {
            if (lectores.get(i).getCedula().equals(cedula)) {
                if (!encontrado) {
                    encontrado = true; 
                } else {
                    lectores.remove(i);
                    i--;
                    eliminado = true;
                }
            }
        }
        return eliminado;
    }

    public boolean eliminarRegistro(String cedula) {
        boolean eliminado = false;
        for (int i = 0; i < lectores.size(); i++) {
            if (lectores.get(i).getCedula().equals(cedula)) {
                lectores.remove(i);
                i--;
                eliminado = true;
            }
        }
        return eliminado;
    }

    public ArrayList<Lectores> buscarRegistros(String cedula) {
        ArrayList<Lectores> resultado = new ArrayList<>();
        for (int i = 0; i < lectores.size(); i++) {
            if (lectores.get(i).getCedula().equals(cedula)) {
                resultado.add(lectores.get(i));
            }
        }
        System.out.println("Resultados de busqueda por cedula " + cedula + ":");
        for (int i = 0; i < resultado.size(); i++) {
            System.out.println(resultado.get(i));
        }
        return resultado;
    }

    public ArrayList<Lectores> buscarRegistrosPorBarrio(String barrio) {
        ArrayList<Lectores> resultado = new ArrayList<>();
        for (int i = 0; i < lectores.size(); i++) {
            if (lectores.get(i).getBarrio().equalsIgnoreCase(barrio)) {
                resultado.add(lectores.get(i));
            }
        }
        System.out.println("Resultados de busqueda por barrio " + barrio + ":");
        for (int i = 0; i < resultado.size(); i++) {
            System.out.println(resultado.get(i));
        }
        return resultado;
    }

    public int contarRegistros(String barrio) {
        int contador = 0;
        for (int i = 0; i < lectores.size(); i++) {
            if (lectores.get(i).getBarrio().equalsIgnoreCase(barrio)) {
                contador++;
            }
        }
         System.out.println("Cantidad de lectores en " + barrio + ": " + contador);
        return contador;
    }

    public ArrayList<Lectores> listarRegistros() {
    for (int i = 0; i < lectores.size(); i++) {
        System.out.println(lectores.get(i));
    }
    return new ArrayList<>(lectores);
}


}


