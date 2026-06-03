package resol.RossoA.ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        Agenda agenda;

        System.out.println("\n===== CREAR AGENDA =====");
        System.out.println("1. Usar tamaño por defecto");
        System.out.println("2. Ingresar tamaño maximo");
        System.out.print("Seleccione una opcion: ");
        int opcionAgenda = sc.nextInt();
        sc.nextLine();

        if (opcionAgenda == 2) {
            System.out.print("Ingrese tamaño maximo: ");
            int tamanio = sc.nextInt();
            sc.nextLine();
            agenda = new Agenda(tamanio);
        } else {
            agenda = new Agenda();
        }

        int opcion;

        do {
            System.out.println("\n===== AGENDA TELEFONICA =====");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Ver si existe contacto");
            System.out.println("3. Listar contactos");
            System.out.println("4. Buscar contacto por nombre");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Ver si agenda esta llena");
            System.out.println("7. Ver espacio libre");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese telefono: ");
                    String telefono = sc.nextLine();

                    agenda.agregarContacto(new Contacto(nombre, telefono));
                    break;

                case 2:
                    System.out.print("Ingrese nombre: ");
                    String nombreExiste = sc.nextLine();

                    System.out.print("Ingrese telefono: ");
                    String telefonoExiste = sc.nextLine();

                    Contacto contactoExiste = new Contacto(nombreExiste, telefonoExiste);

                    if (agenda.existeContacto(contactoExiste)) {
                        System.out.println("El contacto existe.");
                    } else {
                        System.out.println("El contacto no existe.");
                    }
                    break;

                case 3:
                    agenda.listarContactos();
                    break;

                case 4:
                    System.out.print("Ingrese nombre a buscar: ");
                    String nombreBuscar = sc.nextLine();
                    agenda.buscaContacto(nombreBuscar);
                    break;

                case 5:
                    System.out.print("Ingrese nombre: ");
                    String nombreEliminar = sc.nextLine();

                    System.out.print("Ingrese telefono: ");
                    String telefonoEliminar = sc.nextLine();

                    agenda.eliminarContacto(new Contacto(nombreEliminar, telefonoEliminar));
                    break;

                case 6:
                    if (agenda.agendaLlena()) {
                        System.out.println("La agenda esta llena.");
                    } else {
                        System.out.println("La agenda no esta llena.");
                    }
                    break;

                case 7:
                    System.out.println("Espacios libres: " + agenda.espacioLibre());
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