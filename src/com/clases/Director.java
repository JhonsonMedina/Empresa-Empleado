
package com.clases;

public class Director extends Gerente {
    protected double acciones;

    public Director(String nombre, int identificador, double salarioBase, double bono, double acciones) {
        super(nombre, identificador, salarioBase, bono);
        this.acciones = acciones;
    }

    @Override
    public double calcularSalarioTotal() {
        // Salario total = salario base + bono + acciones
        return salarioBase + bono + acciones;
    }

    @Override
    public String obtenerInformacion() {
        return "Director{" +
                "nombre='" + nombre + '\'' +
                ", id=" + identificador +
                ", salarioBase=" + salarioBase +
                ", bono=" + bono +
                ", acciones=" + acciones +
                ", salarioTotal=" + calcularSalarioTotal() +
                '}';
    }
}
