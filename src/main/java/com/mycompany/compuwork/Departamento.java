/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.compuwork;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author marisolRamirezAgudelo
 */

public class Departamento {

    private final int idDepartamento;
    private final String nombre;
    private final String descripcion;

    private final List<Empleado> empleados;

    public Departamento(int idDepartamento, String nombre, String descripcion) {
        this.idDepartamento = idDepartamento;
        this.nombre = nombre;
        this.descripcion = descripcion;
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) throws Exception {

        if (empleado == null) {
            throw new Exception("Empleado inválido");
        }

        empleados.add(empleado);
    }

    public void listarEmpleados() {

        for (Empleado e : empleados) {
            e.mostrarInfo();
        }
    }
}
