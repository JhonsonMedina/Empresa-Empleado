package com.clases;

public class Empleados {
    protected String nombre;
    protected int identificador;
    protected double salarioBase;

    public Empleados(String nombre, int identificador, double salarioBase) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.salarioBase = salarioBase;
    }

    // Salario total: salario base * 160 (horas trabajadas en un mes)
    public double calcularSalarioTotal() {
        return salarioBase * 160;
    }

    // Información del empleado
    public String obtenerInformacion() {
        return "Empleado{" + "nombre='" + nombre + '\'' + ", id=" + identificador + ", salarioBase=" + salarioBase + ", salarioTotal=" + calcularSalarioTotal() + '}';
    }
}
