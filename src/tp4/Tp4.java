/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4;

/**
 *
 * @author gabriel
 */
public class Tp4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Jesus", "Supervisor", 1200);
        Empleado empleado2 = new Empleado("Ariadna", "Vendedora");
        
        empleado1.actualizarSalario(5.00);
        empleado2.actualizarSalario(80);
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(Empleado.getTotalEmpleados());
        
    }
}
