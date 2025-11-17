/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author LENOVO
 */


public abstract class Empleado {
    protected String nombre;
    protected int edad;
    protected double salario;
    protected int hijos;

    public static int totalEmpleados = 0;

    public Empleado(String nombre, int edad, double salario, int hijos) throws Exception {
        if (salario < 0) throw new Exception("El salario no puede ser negativo");
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.hijos = hijos;
        totalEmpleados++;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getSalario() { return salario; }
    public int getNumeroHijos() { return hijos; }

    public abstract double calcularBonificacion();
}








