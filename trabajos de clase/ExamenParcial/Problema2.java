package Fundamentos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] opciones = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
        int opcion = 0;

        do {
            MostrarMenu(opciones);
            opcion = LeerOpcion(br, opciones.length);
            ProcesarOpcion(opcion);
        } while (opcion != 5);
    }

    public static void MostrarMenu(String opciones[]) {
        System.out.println("==============================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        System.out.println("==============================");
        System.out.println();
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    public static int LeerOpcion(BufferedReader br, int max) throws IOException {
        int opcion = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print("Seleccione una opcion: ");
            String entrada = br.readLine();

            if (entrada == null || entrada.trim().isEmpty()) {
                System.out.println("Error: La opcion no puede estar vacia.");
            } else {
                try {
                    opcion = Integer.parseInt(entrada.trim());
                    if (opcion < 1 || opcion > max) {
                        System.out.println("Error: Opcion fuera de rango.");
                    } else {
                        valido = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un numero valido.");
                }
            }
        }
        return opcion;
    }

    public static void ProcesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}