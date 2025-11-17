/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author LENOVO
 */



public class Gerente extends Empleado implements Reportable {
    private static int contador = 0;
    private final int equipos;

    public Gerente(String nombre, int edad, double salario, int hijos, int equipos) throws Exception {
        super(nombre, edad, salario, hijos);
        this.equipos = equipos;
        contador++;
    }

    public static int getContador() { return contador; }

    @Override
    public double calcularBonificacion() {
        return 10 * getNumeroHijos(); 
    }

    @Override
    public String generarReporte() {
        return "Gerente: " + getNombre() +
               "\nEdad: " + getEdad() +
               "\nSalario: $" + getSalario() +
               "\nHijos: " + getNumeroHijos() +
               "\nEquipos a cargo: " + equipos +
               "\nBonificación: $" + calcularBonificacion() +
               "\nTotal Gerentes: " + getContador();
    }
}








