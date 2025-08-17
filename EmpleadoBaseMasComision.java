/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaempleadoporcomision;

/**
 *
 * @author Nelson
 */
public class EmpleadoBaseMasComision extends EmpleadoPorComision { 
    private double salarioBase; // salario base por mes

    // constructor con siete argumentos
    public EmpleadoBaseMasComision(String primerNombre, String segundoNombre,
        String apellidoPaterno, String numeroCedula, 
        double ventasBrutas, double tarifaComision, 
        double salarioBase) {
        super(primerNombre, segundoNombre, apellidoPaterno, numeroCedula, 
              ventasBrutas, tarifaComision);
        
        if(salarioBase < 0.0)
            throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }

    // establece el salario base
    public void establecerSalarioBase(double salarioBase) {
        if(salarioBase < 0.0)
            throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }

    // devuelve el salario base
    public double obtenerSalarioBase() {
        return salarioBase;
    }
    
    // calcula los ingresos
    @Override
    public double ingresos() {
        return obtenerSalarioBase() + super.ingresos();
    } 

    // devuelve representación String de EmpleadoBaseMasComision
    @Override
    public String toString() {
        return String.format("%s%n%s: %.2f%n%s: %.2f", 
            super.toString(),
            "El salario base es", obtenerSalarioBase(),
            "Su ingreso total nuevo", ingresos());
    } 
}