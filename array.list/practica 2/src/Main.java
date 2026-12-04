
import javax.swing.*;
import java.util.ArrayList;

public class Main {

    public static String[] asignaturasValidas = {
            "PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"
    };

    public static ArrayList<String> nombre;
    public static ArrayList<ArrayList<String>> asignaturas;
    public static ArrayList<ArrayList<Integer>> notas;

    public static void main(String[] args) {

        nombre = new ArrayList<>();
        asignaturas = new ArrayList<>();
        notas = new ArrayList<>();

        pedirDatosAlumno();

        for (int i = 0; i < nombre.size(); i++) {

            JOptionPane.showMessageDialog(null,
                    "Asignaturas de " + nombre.get(i));

            pedirAsignaturas();
            pedirNotas(i);
        }

        mostrarResultados();
    }

    public static void pedirDatosAlumno() {

        String nombreAlumno = "";
        int pregunta = 0;

        do {
            try {
                nombreAlumno = JOptionPane.showInputDialog(null,
                        "Teclea el nombre");

                if (nombreAlumno == null || nombreAlumno.isBlank()) {
                    throw new Exception("El nombre no puede estar vacío");
                }

                nombre.add(nombreAlumno);

                pregunta = JOptionPane.showConfirmDialog(null,
                        "¿Deseas añadir más alumnos?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
                pregunta = 0;
            }

        } while (pregunta == 0);
    }

    public static void pedirAsignaturas() {

        String asig = "";
        int pregunta = 0;

        ArrayList<String> listaAsignaturas = new ArrayList<>();

        do {
            try {
                asig = JOptionPane.showInputDialog(null,
                        "Teclea la asignatura");

                if (asig == null || asig.isBlank()) {
                    throw new Exception("Asignatura vacía");
                }

                int i = 0;

                while (i < asignaturasValidas.length &&
                        !asig.equalsIgnoreCase(asignaturasValidas[i])) {
                    i++;
                }

                if (i == asignaturasValidas.length) {
                    throw new Exception("Asignatura incorrecta");
                }

                listaAsignaturas.add(asig.toUpperCase());

                pregunta = JOptionPane.showConfirmDialog(null,
                        "¿Deseas añadir más asignaturas?");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
                pregunta = 0;
            }

        } while (pregunta == 0);

        asignaturas.add(listaAsignaturas);
    }

    public static void pedirNotas(int alumno) {

        ArrayList<Integer> listaNotas = new ArrayList<>();

        for (int i = 0; i < asignaturas.get(alumno).size(); i++) {

            int nota = -1;

            do {
                try {
                    nota = Integer.parseInt(JOptionPane.showInputDialog(null,
                            "Nota de " + asignaturas.get(alumno).get(i)));

                    if (nota < 0 || nota > 10) {
                        throw new Exception("La nota debe estar entre 0 y 10");
                    }

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage());
                    nota = -1;
                }

            } while (nota == -1);

            listaNotas.add(nota);
        }

        notas.add(listaNotas);
    }

    public static void mostrarResultados() {

        double sumaProg = 0;
        int contadorProg = 0;

        for (int i = 0; i < nombre.size(); i++) {

            double sumaAlumno = 0;

            for (int j = 0; j < notas.get(i).size(); j++) {

                sumaAlumno += notas.get(i).get(j);

                if (asignaturas.get(i).get(j).equals("PROG")) {
                    sumaProg += notas.get(i).get(j);
                    contadorProg++;
                }
            }

            double media = sumaAlumno / notas.get(i).size();

            JOptionPane.showMessageDialog(null,
                    "Alumno: " + nombre.get(i) +
                            "\nNota media: " + media);
        }

        if (contadorProg > 0) {
            JOptionPane.showMessageDialog(null,
                    "Nota media de PROG: " + (sumaProg / contadorProg));
        } else {
            JOptionPane.showMessageDialog(null,
                    "Ningún alumno está matriculado en PROG");
        }
    }
}
