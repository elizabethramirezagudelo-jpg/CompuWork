/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.compuwork;

/**
 *
 * @author marisolRamirezAgudelo
 */

public class EmpleadoPermanente extends Empleado {

    private final double bonoAnual;
    private final String tipoContrato;

    public EmpleadoPermanente(int idEmpleado, String nombre, String documento,
            String direccion, String telefono, double salario,
            double bonoAnual, String tipoContrato) {

        super(idEmpleado, nombre, documento, direccion, telefono, salario);
        this.bonoAnual = bonoAnual;
        this.tipoContrato = tipoContrato;
    }

    public double calcularSalarioTotal() {
        return bonoAnual;
    }
}
