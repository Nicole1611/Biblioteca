/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.Registro;

import com.mycompany.biblioteca.Tarjeta.TiposTarjetas;

/**
 *
 * @author User
 */
public class Lectores {
    private String cedula;
    private String barrio;
    private String horaLlegada;
    private TiposTarjetas tipoTarjeta;

    public Lectores(String cedula, String barrio, String horaLlegada) {
        this.cedula = cedula;
        this.barrio = barrio;
        this.horaLlegada = horaLlegada;
    }

    public String getCedula() {
        return cedula;
    }

    public String getBarrio() {
        return barrio;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public TiposTarjetas getTipoTarjeta() {
        return tipoTarjeta;
    }
    
    

     public boolean registrarLector(TiposTarjetas tipoTarjeta) {
        if (tipoTarjeta != null) {
            this.tipoTarjeta = tipoTarjeta;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Lectores{" + "cedula=" + cedula + ", barrio=" + barrio + ", horaLlegada=" + horaLlegada + ", tipoTarjeta=" + tipoTarjeta + '}';
    }

    
    
}
