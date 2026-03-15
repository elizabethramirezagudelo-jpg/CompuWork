/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.compuwork;

/**
 *
 * @author marisolRamirezAgudelo
 */

public class ReporteDesempeno {

    private final int idReporte;
    private final String fecha;
    private final double calificacion;
    private final String observaciones;

    public ReporteDesempeno(int idReporte, String fecha, double calificacion, String observaciones) {
        this.idReporte = idReporte;
        this.fecha = fecha;
        this.calificacion = calificacion;
        this.observaciones = observaciones;
    }

    public void mostrarReporte() {

        System.out.println("Reporte ID: " + idReporte);
        System.out.println("Fecha: " + fecha);
        System.out.println("Calificación: " + calificacion);
        System.out.println("Observaciones: " + observaciones);

    }
}
