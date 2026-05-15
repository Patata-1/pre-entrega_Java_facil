package com.cajero.util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Validador {

    public static void validarMontoPositivo(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero. Intente nuevamente.");
        }
    }

    public static void validarTitular(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del titular no puede estar vacío. Intente nuevamente.");
        }
    }

    public static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = sc.nextDouble();
                sc.nextLine(); 
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un número válido. Intente nuevamente.");
                sc.nextLine(); 
            }
        }
    }

    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Ingrese un número entero válido, por favor.");
                sc.nextLine();
            }
        }
    }
} 