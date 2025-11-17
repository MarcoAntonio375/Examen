/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Desarrollador;
import modelo.Gerente;


/**
 *
 * @author LENOVO
 */
public class Main {
    public static void main(String[] args) {
        new FrmDesarrollador().setVisible(true);
        new FrmGerente().setVisible(true);

        System.out.println("Total Desarrolladores: " + Desarrollador.getContador());
        System.out.println("Total Gerentes: " + Gerente.getContador());
    }
}








