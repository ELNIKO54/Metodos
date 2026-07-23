/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

/**
 *
 * @author STEEVEN GONZALES TI"A"
 */
public class Ejercicio05 {
    public static void operaciones(double a, double b) {
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        
        if (b != 0) {
            System.out.println("División: " + (a / b));
        }
        else {
            System.out.println("División: no se puede dividir entre 0");
        }
    }
    public static void main(String[] args) {
        operaciones(10, 5);
    }
}
