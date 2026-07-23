/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

/**
 *
 * @author STEEVEN GONZALES TI"A"
 */
public class Ejercicio09 {
    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public static void main(String[] args) {
        double promedio = calcularPromedio(8, 6, 7);
        System.out.println("El promedio es: " + promedio);
        
        if (promedio >= 7) {
            System.out.println("El estudiante aprobó.");
        } 
        else {
            System.out.println("El estudiante reprobó.");
        }
    }
}