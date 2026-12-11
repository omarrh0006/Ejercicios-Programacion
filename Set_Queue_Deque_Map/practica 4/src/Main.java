
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static Map<String, Integer> contactos;

    public static void main(String[] args) {

        contactos = new HashMap<>();

        try {
            mostrarMenu();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void mostrarMenu() {

        int menu = 0;

        do {
            try {
                menu = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "--MENU CONTACTOS--\n" +
                                "1) Añadir un nuevo número.\n" +
                                "2) Borrar un número\n" +
                                "3) Buscar un número\n" +
                                "4) Borrar por nombre\n" +
                                "5) Buscar por persona\n" +
                                "6) Salir"));

                switch (menu) {

                    case 1 -> anadirNumero();
                    case 2 -> borrarNuemro();
                    case 3 -> buscarNumero();
                    case 4 -> borrarPorNombre();
                    case 5 -> buscarPorNombre();
                    case 6 -> JOptionPane.showMessageDialog(null, "Cerrando el programa");
                    default -> JOptionPane.showMessageDialog(null, "Opción no válida");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }

        } while (menu != 6);
    }

    // AÑADIR NÚMERO
    public static void anadirNumero() {

        int pregunta = 0;
        int numero;
        String nombre;

        do {
            try {

                nombre = JOptionPane.showInputDialog(null, "Teclea el nombre");

                if (nombre == null || nombre.isEmpty()) {
                    throw new Exception("No puedes dejar el nombre en blanco");
                }

                numero = Integer.parseInt(
                        JOptionPane.showInputDialog(null, "Teclea el número de teléfono"));

                contactos.put(nombre, numero);

                pregunta = JOptionPane.showConfirmDialog(null, "¿Deseas añadir más números?");

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null, "Número de teléfono no válido");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(null, e.getMessage());
            }

        } while (pregunta == 0);
    }

    // BORRAR POR NÚMERO
    public static void borrarNuemro() {

        try {

            int numero = Integer.parseInt(
                    JOptionPane.showInputDialog(null, "Teclea el número que deseas borrar"));

            String nombreBorrar = "";

            for (String nombre : contactos.keySet()) {

                if (contactos.get(nombre) == numero) {
                    nombreBorrar = nombre;
                }
            }

            if (!nombreBorrar.isEmpty()) {

                contactos.remove(nombreBorrar);

                JOptionPane.showMessageDialog(null, "Número borrado correctamente");

            } else {

                JOptionPane.showMessageDialog(null, "Número no encontrado");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null, "Número no válido");
        }
    }

    // BUSCAR POR NÚMERO
    public static void buscarNumero() {

        try {

            int numero = Integer.parseInt(
                    JOptionPane.showInputDialog(null, "Teclea el número"));

            String nombreEncontrado = "";

            for (String nombre : contactos.keySet()) {

                if (contactos.get(nombre) == numero) {
                    nombreEncontrado = nombre;
                }
            }

            if (!nombreEncontrado.isEmpty()) {

                JOptionPane.showMessageDialog(null, "Nombre: " + nombreEncontrado);

            } else {

                JOptionPane.showMessageDialog(null, "Número no encontrado");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null, "Número no válido");
        }
    }

    // BORRAR POR NOMBRE
    public static void borrarPorNombre() {

        try {

            String nombre = JOptionPane.showInputDialog(null, "Teclea el nombre que deseas borrar");

            if (nombre == null || nombre.isEmpty()) {
                throw new Exception("No puedes dejar el nombre en blanco");
            }

            if (contactos.containsKey(nombre)) {

                contactos.remove(nombre);

                JOptionPane.showMessageDialog(null, "Nombre borrado correctamente");

            } else {

                JOptionPane.showMessageDialog(null, "Nombre no encontrado");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // BUSCAR POR NOMBRE
    public static void buscarPorNombre() {

        try {

            String nombre = JOptionPane.showInputDialog(null, "Teclea el nombre que deseas buscar");

            if (nombre == null || nombre.isEmpty()) {
                throw new Exception("No puedes dejar el nombre en blanco");
            }

            if (contactos.containsKey(nombre)) {

                JOptionPane.showMessageDialog(null,
                        "Número de teléfono: " + contactos.get(nombre));

            } else {

                JOptionPane.showMessageDialog(null, "Nombre no encontrado");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
