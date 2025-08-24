/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio.java.semanax;

import java.util.Scanner;

public class EjercicioJavaSemanaX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Programa en Java publicado en GitHub ===");
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese un número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese otro número: ");
        int num2 = sc.nextInt();

        int suma = num1 + num2;
        int producto = num1 * num2;

        System.out.println("\n¡Hola " + nombre + "!");
        System.out.println("La suma de " + num1 + " + " + num2 + " = " + suma);
        System.out.println("El producto de " + num1 + " * " + num2 + " = " + producto);

        sc.close();
}
}



 