package com.clases;

public class Gerente extends Empleados {
    protected double bono;

    public Gerente(String nombre, int identificador, double salarioBase, double bono) {
        super(nombre, identificador, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalarioTotal() {
        // Salario total = salario base + bono
        return salarioBase + bono;
    }

    @Override
    public String obtenerInformacion() {
        return "Gerente{" + "nombre='" + nombre + '\'' + ", id=" + identificador + ", salarioBase=" + salarioBase + ", bono=" + bono + ", salarioTotal=" + calcularSalarioTotal() + '}';
    }
}
