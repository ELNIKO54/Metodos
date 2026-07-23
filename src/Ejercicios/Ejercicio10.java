/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

/**
 *
 * @author STEEVEN GONZALES TI"A"
 */
public class Ejercicio10 {
    public static int mayor(int a, int b) {    
        if (a > b) {
            return a;
        }
        else {
            return b;
        }
    }

    public static void main(String[] args) {
        int resultado = mayor(15, 20);
        System.out.println("El número mayor es: " + resultado);
    }
}