/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author LENOVO
 */

public class Desarrollador extends Empleado {
    private static int contador = 0;
    private final String lenguaje;

    public Desarrollador(String nombre, int edad, double salario, int hijos, String lenguaje) throws Exception {
        super(nombre, edad, salario, hijos);
        this.lenguaje = lenguaje;
        contador++;
    }

    public static int getContador() { return contador; }

    @Override
    public double calcularBonificacion() {
        return 20 * getNumeroHijos();
    }

    public String generarReporte() {
        return "Desarrollador: " + getNombre() +
               "\nEdad: " + getEdad() +
               "\nSalario: $" + getSalario() +
               "\nHijos: " + getNumeroHijos() +
               "\nLenguaje: " + lenguaje +
               "\nBonificación: $" + calcularBonificacion() +
               "\nTotal Desarrolladores: " + getContador();
    }
}



    






