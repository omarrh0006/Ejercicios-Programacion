
import javax.swing.*;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static Set<String> porteros;
    public static Set<String> defensas;
    public static Set<String> centroCampistas;
    public static Set<String> delanteros;

    public static void main(String[] args) {

        porteros = new HashSet<>();
        defensas = new HashSet<>();
        centroCampistas = new HashSet<>();
        delanteros = new HashSet<>();

        datosPorteros();
        datosDefensas();
        datosDelanteros();
        datosCentroCampistas();

        gestionJugadores();
    }

    public static void datosPorteros() {

        int pregunta = 0;
        String nombre;

        do {
            try {
                nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del portero");

                if (nombre == null || nombre.isBlank()) {
                    throw new Exception("No puede dejar el nombre en blanco");
                } else {
                    porteros.add(nombre);
                }

                pregunta = JOptionPane.showConfirmDialog(null, "¿Deseas introducir más porteros?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } while (pregunta == 0);
    }

    public static void datosDefensas() {

        int pregunta = 0;
        String nombre;

        do {
            try {
                nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del defensa");

                if (nombre == null || nombre.isBlank()) {
                    throw new Exception("No puede dejar el nombre en blanco");
                } else {
                    defensas.add(nombre);
                }

                pregunta = JOptionPane.showConfirmDialog(null, "¿Deseas introducir más defensas?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } while (pregunta == 0);
    }

    public static void datosDelanteros() {

        int pregunta = 0;
        String nombre;

        do {
            try {
                nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del delantero");

                if (nombre == null || nombre.isBlank()) {
                    throw new Exception("No puede dejar el nombre en blanco");
                } else {
                    delanteros.add(nombre);
                }

                pregunta = JOptionPane.showConfirmDialog(null, "¿Deseas introducir más delanteros?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } while (pregunta == 0);
    }

    public static void datosCentroCampistas() {

        int pregunta = 0;
        String nombre;

        do {
            try {
                nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del jugador centrocampista");

                if (nombre == null || nombre.isBlank()) {
                    throw new Exception("No puede dejar el nombre en blanco");
                } else {
                    centroCampistas.add(nombre);
                }

                pregunta = JOptionPane.showConfirmDialog(null, "¿Deseas introducir más centrocampistas?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } while (pregunta == 0);
    }

    public static void gestionJugadores() {

        String menu;

        do {
            menu = JOptionPane.showInputDialog(null,
                    "¿Qué deseas realizar?\n" +
                            "a) Dar de alta a un jugador\n" +
                            "b) Dar de baja a un jugador\n" +
                            "c) Modificar datos de un jugador\n" +
                            "d) Salir");

            if (menu == null) {
                menu = "d";
            }

            menu = menu.toLowerCase();

            switch (menu) {

                case "a" -> altaJugador();

                case "b" -> bajaJugador();

                case "c" -> modificarJugador();

                case "d" -> JOptionPane.showMessageDialog(null, "Cerrando el programa");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }

        } while (!menu.equals("d"));
    }

    public static void altaJugador() {

        String nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del jugador");

        if (nombre == null || nombre.isBlank()) {
            JOptionPane.showMessageDialog(null, "Nombre no válido");

        } else {

            String posicion = JOptionPane.showInputDialog(null,
                    "¿En qué posición juega el jugador?\n" +
                            "a) Portero\n" +
                            "b) Defensa\n" +
                            "c) Delantero\n" +
                            "d) Centrocampista");

            if (posicion != null) {

                if (posicion.equalsIgnoreCase("a")) {

                    if (porteros.contains(nombre)) {
                        JOptionPane.showMessageDialog(null, "Este jugador ya existe");
                    } else {
                        porteros.add(nombre);
                        JOptionPane.showMessageDialog(null, "Jugador añadido correctamente");
                    }

                } else if (posicion.equalsIgnoreCase("b")) {

                    if (defensas.contains(nombre)) {
                        JOptionPane.showMessageDialog(null, "Este jugador ya existe");
                    } else {
                        defensas.add(nombre);
                        JOptionPane.showMessageDialog(null, "Jugador añadido correctamente");
                    }

                } else if (posicion.equalsIgnoreCase("c")) {

                    if (delanteros.contains(nombre)) {
                        JOptionPane.showMessageDialog(null, "Este jugador ya existe");
                    } else {
                        delanteros.add(nombre);
                        JOptionPane.showMessageDialog(null, "Jugador añadido correctamente");
                    }

                } else if (posicion.equalsIgnoreCase("d")) {

                    if (centroCampistas.contains(nombre)) {
                        JOptionPane.showMessageDialog(null, "Este jugador ya existe");
                    } else {
                        centroCampistas.add(nombre);
                        JOptionPane.showMessageDialog(null, "Jugador añadido correctamente");
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Error: Opción no válida");
                }
            }
        }
    }

    public static void bajaJugador() {

        String nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del jugador");

        if (nombre == null || nombre.isBlank()) {
            JOptionPane.showMessageDialog(null, "Nombre no válido");

        } else {

            String posicion = JOptionPane.showInputDialog(null,
                    "¿En qué posición juega el jugador?\n" +
                            "a) Portero\n" +
                            "b) Defensa\n" +
                            "c) Delantero\n" +
                            "d) Centrocampista");

            if (posicion != null) {

                boolean eliminado = false;

                if (posicion.equalsIgnoreCase("a")) {
                    eliminado = porteros.remove(nombre);

                } else if (posicion.equalsIgnoreCase("b")) {
                    eliminado = defensas.remove(nombre);

                } else if (posicion.equalsIgnoreCase("c")) {
                    eliminado = delanteros.remove(nombre);

                } else if (posicion.equalsIgnoreCase("d")) {
                    eliminado = centroCampistas.remove(nombre);

                } else {
                    JOptionPane.showMessageDialog(null, "Error: Opción no válida");
                }

                if (posicion.equalsIgnoreCase("a") ||
                        posicion.equalsIgnoreCase("b") ||
                        posicion.equalsIgnoreCase("c") ||
                        posicion.equalsIgnoreCase("d")) {

                    if (eliminado) {
                        JOptionPane.showMessageDialog(null, "Jugador eliminado correctamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "El jugador no existe");
                    }
                }
            }
        }
    }

    public static void modificarJugador() {

        String nombre = JOptionPane.showInputDialog(null, "Teclea el nombre del jugador que deseas modificar");

        if (nombre == null || nombre.isBlank()) {
            JOptionPane.showMessageDialog(null, "Nombre no válido");

        } else {

            String posicion = JOptionPane.showInputDialog(null,
                    "¿En qué posición juega el jugador?\n" +
                            "a) Portero\n" +
                            "b) Defensa\n" +
                            "c) Delantero\n" +
                            "d) Centrocampista");

            if (posicion != null) {

                Set<String> conjunto = null;

                if (posicion.equalsIgnoreCase("a")) {
                    conjunto = porteros;

                } else if (posicion.equalsIgnoreCase("b")) {
                    conjunto = defensas;

                } else if (posicion.equalsIgnoreCase("c")) {
                    conjunto = delanteros;

                } else if (posicion.equalsIgnoreCase("d")) {
                    conjunto = centroCampistas;

                } else {
                    JOptionPane.showMessageDialog(null, "Opción no válida");
                }

                if (conjunto != null) {

                    if (conjunto.contains(nombre)) {

                        String nuevoNombre = JOptionPane.showInputDialog(null, "Teclea el nuevo nombre del jugador");

                        if (nuevoNombre == null || nuevoNombre.isBlank()) {
                            JOptionPane.showMessageDialog(null, "Nombre no válido");

                        } else if (conjunto.contains(nuevoNombre)) {
                            JOptionPane.showMessageDialog(null, "Ya existe un jugador con ese nombre");

                        } else {
                            conjunto.remove(nombre);
                            conjunto.add(nuevoNombre);

                            JOptionPane.showMessageDialog(null, "Jugador modificado correctamente");
                        }

                    } else {
                        JOptionPane.showMessageDialog(null, "El jugador no existe");
                    }
                }
            }
        }
    }
}
