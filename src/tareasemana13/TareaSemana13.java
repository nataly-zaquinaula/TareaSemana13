/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana13;

/**
 *
 * @author USER
 */
public class TareaSemana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double precio = 20.0;
        int cantidad = 5;

        double resultado = calcularTotal(precio, cantidad);
        System.out.println("El total de la compra es: " + resultado);
    }
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

}
