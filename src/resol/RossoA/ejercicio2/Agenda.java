package resol.RossoA.ejercicio2;

import java.util.ArrayList;

public class Agenda {
    private ArrayList<Contacto> contactos;
    private int tamanioMaximo;

    public Agenda() {
        this.tamanioMaximo = 10;
        this.contactos = new ArrayList<>();
    }

    public Agenda(int tamanioMaximo) {
        this.tamanioMaximo = tamanioMaximo;
        this.contactos = new ArrayList<>();
    }

    public void agregarContacto(Contacto c) {
        if (agendaLlena()) {
            System.out.println("La agenda esta llena.");
            return;
        }

        for (Contacto contacto : contactos) {
            if (contacto.getTelefono().equals(c.getTelefono())) {
                System.out.println("No se puede agregar. El telefono ya existe.");
                return;
            }
        }

        contactos.add(c);
        System.out.println("Contacto agregado correctamente.");
    }

    public boolean existeContacto(Contacto c) {
        for (Contacto contacto : contactos) {
            if (contacto.getTelefono().equals(c.getTelefono())) {
                return true;
            }
        }
        return false;
    }

    public void listarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda esta vacia.");
        } else {
            System.out.println("\n===== CONTACTOS =====");
            for (Contacto c : contactos) {
                System.out.println(c);
            }
        }
    }

    public void buscaContacto(String nombre) {
        boolean encontrado = false;

        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Telefono de " + c.getNombre() + ": " + c.getTelefono());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro el contacto.");
        }
    }

    public void eliminarContacto(Contacto c) {
        Contacto encontrado = null;

        for (Contacto contacto : contactos) {
            if (contacto.getTelefono().equals(c.getTelefono())) {
                encontrado = contacto;
                break;
            }
        }

        if (encontrado != null) {
            contactos.remove(encontrado);
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("No se encontro el contacto para eliminar.");
        }
    }

    public boolean agendaLlena() {
        return contactos.size() >= tamanioMaximo;
    }

    public int espacioLibre() {
        return tamanioMaximo - contactos.size();
    }
}