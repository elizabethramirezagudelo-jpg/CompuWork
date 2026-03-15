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

public class Empleado {

    protected int idEmpleado;
    protected String nombre;
    protected String documento;
    protected String direccion;
    protected String telefono;
    protected double salario;

    protected Departamento departamento;
    protected List<ReporteDesempeno> reportes;

    public Empleado(int idEmpleado, String nombre, String documento,
            String direccion, String telefono, double salario) {

        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.documento = documento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.salario = salario;

        reportes = new ArrayList<>();
    }

    public void registrar() {
        System.out.println("Empleado registrado: " + nombre);
    }

    public void actualizar(String direccion, String telefono) {
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void eliminar() {
        System.out.println("Empleado eliminado: " + nombre);
    }

    public void asignarDepartamento(Departamento departamento) throws Exception {
        if (departamento == null) {
            throw new Exception("Departamento inválido");
        }
        this.departamento = departamento;
    }

    public void agregarReporte(ReporteDesempeno reporte) {
        reportes.add(reporte);
    }

    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " Salario: " + salario);
    }
}
