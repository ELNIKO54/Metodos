/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

/**
 *
 * @author STEEVEN GONZALES TI"A"
 */
public class Ejercicio06 {
    public static int obtenerNumero() {
    int numero = (int) (Math.random() * 100) + 1;
    return numero;
    }
    
    public static void main(String[] args) {
    int resultado = obtenerNumero();
    System.out.println("Número aleatorio: " + resultado);
    }
}