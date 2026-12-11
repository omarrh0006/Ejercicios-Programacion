//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        int alumnos;
        int asignaturas;

        alumnos = Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de alumnos: "));
        asignaturas = Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de asignaturas: "));

        double[][] notas = new double[alumnos][asignaturas];

        double nota;
        double suma;
        double media;

        double notaMaxima = 0;
        double notaMinima = 10;

        // Pedir las notas
        for (int i = 0; i < alumnos; i++) {

            for (int j = 0; j < asignaturas; j++) {

                nota = Double.parseDouble(JOptionPane.showInputDialog("Introduce la nota del alumno " + (i + 1) + " en la asignatura " + (j + 1)));

                notas[i][j] = nota;

                if (nota > notaMaxima) {
                    notaMaxima = nota;
                }

                if (nota < notaMinima) {
                    notaMinima = nota;
                }
            }
        }

        // Media de cada alumno
        for (int i = 0; i < alumnos; i++) {

            suma = 0;

            for (int j = 0; j < asignaturas; j++) {
                suma = suma + notas[i][j];
            }

            media = suma / asignaturas;

            JOptionPane.showMessageDialog(null, "La media del alumno " + (i + 1) + " es: " + media);
        }

        // Media de cada asignatura
        for (int j = 0; j < asignaturas; j++) {

            suma = 0;

            for (int i = 0; i < alumnos; i++) {
                suma = suma + notas[i][j];
            }

            media = suma / alumnos;

            JOptionPane.showMessageDialog(null, "La media de la asignatura " + (j + 1) + " es: " + media);
        }

        // Nota maxima y minima
        JOptionPane.showMessageDialog(null, "La nota maxima es: " + notaMaxima + "\nLa nota minima es: " + notaMinima);
    }
}
