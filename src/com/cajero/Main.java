package com.cajero;

import com.cajero.model.CuentaBancaria;
import com.cajero.service.CajeroService;
import com.cajero.util.Validador;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CajeroService service = new CajeroService();
        Scanner sc = new Scanner(System.in);
        service.guardar( // Cuenta ejemplo para correr el programa
                new CuentaBancaria("Nahi Landero", 15000, "Caja de Ahorro"));
        int opcion;
        do {
            System.out.println("=======================================");
            System.out.println("   CAJERO AUTOMÁTICO - TALENTO TECH    ");
            System.out.println("=======================================");
            System.out.println(" [1] Ver todas las cuentas.");
            System.out.println(" [2] Depositar.");
            System.out.println(" [3] Retirar.");
            System.out.println(" [4] Salir del sistema.");
            System.out.println("---------------------------------------");

            opcion = Validador.leerEntero(sc, "Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.println("\n--------------------------------------------------------------------------");
                        System.out.println("                      ESTADO DE LAS CUENTAS               ");
                        System.out.println("--------------------------------------------------------------------------");
                        if (service.listarTodas().isEmpty()) {
                            System.out.println(" No hay cuentas registradas actualmente.");
                        } else {
                            service.listarTodas().forEach(System.out::println);
                        }
                        System.out.println("--------------------------------------------------------------------------\n");
                    }
                    case 2 -> {
                        System.out.println("\n---------------------------------------");
                        System.out.println("          MÓDULO DE DEPÓSITO           ");
                        System.out.println("---------------------------------------");
                        int cbu = Validador.leerEntero(sc, "Ingrese el número de CBU: ");
                        double monto = Validador.leerDouble(sc, "Monto a acreditar: $");
                        
                        service.depositar(cbu, monto);
                        
                        System.out.println("---------------------------------------");
                        System.out.println("Operación exitosa: Saldo actualizado.");
                        System.out.println("---------------------------------------\n");
                    }
                    case 3 -> {
                        System.out.println("\n---------------------------------------");
                        System.out.println("         MÓDULO DE EXTRACCIÓN          ");
                        System.out.println("---------------------------------------");
                        int cbu = Validador.leerEntero(sc, "Ingrese el número de CBU: ");
                        double monto = Validador.leerDouble(sc, "Monto a retirar: $");
                        
                        service.retirar(cbu, monto);
                        
                        System.out.println("-----------------------------------------------");
                        System.out.println("Operación exitosa: Retire su dinero, por favor.");
                        System.out.println("-----------------------------------------------\n");
                    }
                    case 4 -> {
                        System.out.println("\n=======================================");
                        System.out.println("       SESIÓN FINALIZADA CON ÉXITO     ");
                        System.out.println("   Gracias por confiar en TALENTO TECH   ");
                        System.out.println("=======================================\n");
                    }
                    default -> {
                        System.out.println("\n------------------------------------");
                        System.out.println("FATAL: La opción elegida no existe.");
                        System.out.println("Por favor, elija un número del 1 al 4.");
                        System.out.println("--------------------------------------\n");
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("\n----------------------------------------");
                System.out.println("  ERROR: " + e.getMessage());
                System.out.println("-------------------------------------------\n");
            }
        } while (opcion != 4);
        sc.close();
    }
}