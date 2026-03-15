/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.compuwork;

/**
 *
 * @author marisolRamirezAgudelo
 */

public class EmpleadoTemporal extends Empleado {

    private final String fechaInicio;
    private final String fechaFin;

    public EmpleadoTemporal(int idEmpleado, String nombre, String documento,
            String direccion, String telefono, double salario,
            String fechaInicio, String fechaFin) {

        super(idEmpleado, nombre, documento, direccion, telefono, salario);
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public void mostrarContrato() {
        System.out.println("Contrato desde " + fechaInicio + " hasta " + fechaFin);
    }
}
