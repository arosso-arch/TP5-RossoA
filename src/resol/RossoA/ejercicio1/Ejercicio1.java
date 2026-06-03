package resol.RossoA.ejercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        ArrayList<Prenda> catalogo = new ArrayList<>();
        ArrayList<Compra> compras = new ArrayList<>();

        catalogo.add(new Prenda("Camisa", 15000, "M"));
        catalogo.add(new Prenda("Pantalon", 25000, "42"));
        catalogo.add(new Prenda("Zapatillas", 60000, "40"));
        catalogo.add(new Prenda("Campera", 80000, "L"));

        int opcion;

        do {
            System.out.println("\n===== TIENDA DE ROPA =====");
            System.out.println("1. Ver catalogo y comprar");
            System.out.println("2. Listar compras realizadas");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n===== CATALOGO =====");
                    for (int i = 0; i < catalogo.size(); i++) {
                        System.out.println((i + 1) + ". " + catalogo.get(i));
                    }

                    System.out.print("Seleccione una prenda: ");
                    int seleccion = sc.nextInt();

                    if (seleccion < 1 || seleccion > catalogo.size()) {
                        System.out.println("Prenda incorrecta.");
                        break;
                    }

                    Prenda prendaElegida = catalogo.get(seleccion - 1);

                    System.out.println("\nMetodo de pago:");
                    System.out.println("1. Contado");
                    System.out.println("2. Cuotas");
                    System.out.print("Seleccione: ");
                    int tipoPago = sc.nextInt();

                    MetodoPago metodoPago;

                    if (tipoPago == 1) {
                        metodoPago = new PagoContado();
                    } else if (tipoPago == 2) {
                        System.out.print("Ingrese cantidad de cuotas: ");
                        int cuotas = sc.nextInt();
                        metodoPago = new PagoCuotas(cuotas);
                    } else {
                        System.out.println("Metodo de pago incorrecto.");
                        break;
                    }

                    System.out.print("Tiene cupon valido? 1-Si / 2-No: ");
                    int opCupon = sc.nextInt();
                    boolean cupon = opCupon == 1;

                    Compra compra = new Compra(prendaElegida, metodoPago, cupon);
                    compras.add(compra);

                    compra.mostrarDetalle();
                    break;

                case 2:
                    if (compras.isEmpty()) {
                        System.out.println("No hay compras realizadas.");
                    } else {
                        for (Compra c : compras) {
                            c.mostrarDetalle();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);
    }
}