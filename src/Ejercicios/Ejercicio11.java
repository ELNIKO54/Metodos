/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

/**
 *
 * @author STEEVEN GONZALES TI"A"
 */
public class Ejercicio11 {
    public static boolean esPar(int numero) {
        if (numero % 2 == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        int numero = 8;
        if (esPar(numero)) {
            System.out.println("El número " + numero + " es PAR.");
        }
        else {
            System.out.println("El número " + numero + " es IMPAR.");
        }
    }
}