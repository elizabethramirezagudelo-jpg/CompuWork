/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.compuwork;

/**
 *
 * @author marisolRamirezAgudelo
 */

public class CompuWork {

    public static void main(String[] args) {

        try {

            Departamento sistemas = new Departamento(1, "Sistemas", "Departamento de desarrollo");

            EmpleadoPermanente emp1 = new EmpleadoPermanente(
                    1,
                    "Carlos Perez",
                    "123456",
                    "Medellin",
                    "300123456",
                    3000000,
                    500000,
                    "Indefinido"
            );

            EmpleadoTemporal emp2 = new EmpleadoTemporal(
                    2,
                    "Ana Gomez",
                    "654321",
                    "Medellin",
                    "301987654",
                    2000000,
                    "2026-01-01",
                    "2026-12-31"
            );

            sistemas.agregarEmpleado(emp1);
            sistemas.agregarEmpleado(emp2);

            sistemas.listarEmpleados();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

    }
}
