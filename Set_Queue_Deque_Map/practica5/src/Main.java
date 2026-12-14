
import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;

public class Main {

    public static String[] especies = {"Perro", "Gato", "Conejo", "Loro", "Tortuga"};

    public static ArrayList<String> animalesRescatados = new ArrayList<>();

    public static Map<String, String> cuidadores = new HashMap<>();

    public static Queue<String> colaAdopcion = new LinkedList<>();

    public static void main(String[] args) {

        String opcion;

        do {

            opcion = JOptionPane.showInputDialog(null,
                    "REFUGIO DE ANIMALES\n\n" +
                            "a) Ver especies aceptadas\n" +
                            "b) Agregar un nuevo animal\n" +
                            "c) Asignar un cuidador\n" +
                            "d) Pasar animal a cola de adopción\n" +
                            "e) Adoptar un animal\n" +
                            "f) Listar animales y cuidadores\n" +
                            "g) Salir");

            if (opcion != null) {

                switch (opcion.toLowerCase()) {

                    case "a":
                        verEspecies();
                        break;

                    case "b":
                        agregarAnimal();
                        break;

                    case "c":
                        asignarCuidador();
                        break;

                    case "d":
                        pasarACola();
                        break;

                    case "e":
                        adoptarAnimal();
                        break;

                    case "f":
                        listarAnimales();
                        break;

                    case "g":
                        JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opción incorrecta");
                }
            }

        } while (opcion == null || !opcion.equalsIgnoreCase("g"));
    }

    // a) Ver especies aceptadas
    public static void verEspecies() {

        String texto = "ESPECIES ACEPTADAS\n\n";

        for (String especie : especies) {

            texto += especie + "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

    // b) Agregar un nuevo animal
    public static void agregarAnimal() {

        String nombre;
        String especie;
        boolean especieValida = false;

        nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del animal:");

        if (nombre != null && !nombre.trim().isEmpty()) {

            especie = JOptionPane.showInputDialog(null, "Introduce la especie del animal:");

            if (especie != null) {

                for (String especieAceptada : especies) {

                    if (especie.equalsIgnoreCase(especieAceptada)) {

                        especieValida = true;
                    }
                }

                if (especieValida) {

                    animalesRescatados.add(nombre + "-" + especie);

                    JOptionPane.showMessageDialog(null, "Animal agregado correctamente");

                } else {

                    JOptionPane.showMessageDialog(null, "Esta especie no está aceptada por el refugio");
                }
            }
        }
    }

    // c) Asignar un cuidador
    public static void asignarCuidador() {

        String nombre;
        String cuidador;
        boolean encontrado = false;

        nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del animal:");

        if (nombre != null && !nombre.trim().isEmpty()) {

            for (String animal : animalesRescatados) {

                String[] datos = animal.split("-");

                if (datos[0].equalsIgnoreCase(nombre)) {

                    encontrado = true;
                }
            }

            for (String animal : colaAdopcion) {

                if (animal.equalsIgnoreCase(nombre)) {

                    encontrado = true;
                }
            }

            if (encontrado) {

                cuidador = JOptionPane.showInputDialog(null, "Introduce el nombre del cuidador:");

                if (cuidador != null && !cuidador.trim().isEmpty()) {

                    cuidadores.put(nombre, cuidador);

                    JOptionPane.showMessageDialog(null, "Cuidador asignado correctamente");
                }

            } else {

                JOptionPane.showMessageDialog(null, "No existe ese animal en el refugio");
            }
        }
    }

    // d) Pasar un animal a la cola de adopción
    public static void pasarACola() {

        String nombre;
        boolean encontrado = false;

        nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del animal:");

        if (nombre != null && !nombre.trim().isEmpty()) {

            for (int i = 0; i < animalesRescatados.size() && !encontrado; i++) {

                String[] datos = animalesRescatados.get(i).split("-");

                if (datos[0].equalsIgnoreCase(nombre)) {

                    colaAdopcion.add(datos[0]);

                    animalesRescatados.remove(i);

                    encontrado = true;
                }
            }

            if (encontrado) {

                JOptionPane.showMessageDialog(null, "Animal pasado a la cola de adopción");

            } else {

                JOptionPane.showMessageDialog(null, "No se encuentra el animal entre los rescatados");
            }
        }
    }

    // e) Adoptar un animal
    public static void adoptarAnimal() {

        if (!colaAdopcion.isEmpty()) {

            String animalAdoptado = colaAdopcion.poll();

            cuidadores.remove(animalAdoptado);

            JOptionPane.showMessageDialog(null,
                    "El animal " + animalAdoptado + " ha sido adoptado");

        } else {

            JOptionPane.showMessageDialog(null, "No hay animales esperando adopción");
        }
    }

    // f) Listar animales y cuidadores
    public static void listarAnimales() {

        String texto = "ANIMALES DEL REFUGIO\n\n";

        texto += "ANIMALES RESCATADOS:\n";

        for (String animal : animalesRescatados) {

            String[] datos = animal.split("-");

            texto += datos[0] + " - " + datos[1];

            if (cuidadores.containsKey(datos[0])) {

                texto += " | Cuidador: " + cuidadores.get(datos[0]);

            } else {

                texto += " | Sin cuidador asignado";
            }

            texto += "\n";
        }

        texto += "\nANIMALES EN COLA DE ADOPCIÓN:\n";

        for (String animal : colaAdopcion) {

            texto += animal;

            if (cuidadores.containsKey(animal)) {

                texto += " | Cuidador: " + cuidadores.get(animal);

            } else {

                texto += " | Sin cuidador asignado";
            }

            texto += "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }
}
