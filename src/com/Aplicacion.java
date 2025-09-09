package com;

import com.clases.Empleados;
import com.clases.Gerente;
import com.clases.Director;

public class Aplicacion {
    public static void main(String[] args) {
        // Instancias
        Empleados emp = new Empleados("Ana Perez", 101, 1500.0);
        Gerente gerente = new Gerente("Luis Martinez", 202, 1400.0, 500.0);
        Director director = new Director("Carlos Gomez", 303, 1600.0, 800.0, 1200.0);

        // Mostrar información y salario total
        System.out.println(emp.obtenerInformacion());
        System.out.println(gerente.obtenerInformacion());
        System.out.println(director.obtenerInformacion());
    }
}