/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaempleadoporcomision;

/**
 *
 * @author Nelson
 */

public class PruebaEmpleadoBaseMasComision {
    public static void main(String[] args) {
        EmpleadoBaseMasComision empleado = new EmpleadoBaseMasComision(
            "Juan", "Carlos", "Perez", "1234567", 
            5000000.00, 0.05, 3000000.00);
        
        System.out.println("Información del Empleado:");
        System.out.println("---");
        System.out.println(empleado);
    }
}