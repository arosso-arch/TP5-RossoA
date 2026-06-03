package resol.RossoA;

import java.util.Scanner;
import resol.RossoA.ejercicio1.Ejercicio1;
import resol.RossoA.ejercicio2.Ejercicio2;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== TRABAJO PRACTICO 5 =====");
            System.out.println("1. Ejercicio 1 - Tienda de ropa");
            System.out.println("2. Ejercicio 2 - Agenda telefonica");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    Ejercicio1.ejecutar();
                    break;
                case 2:
                    Ejercicio2.ejecutar();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        sc.close();
    }
}