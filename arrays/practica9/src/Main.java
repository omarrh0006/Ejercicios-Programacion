
import javax.swing.*;

public class Main {

    public static String[] ciudades;
    public static double[][][] temperaturas;

    public static int dias;
    public static int horas = 24;
    public static int numeroCiudades;

    public static void main(String[] args) {

        pedirCiudades();
        pedirDias();

        temperaturas = new double[numeroCiudades][dias][horas];

        pedirTemperaturas();
        mostrarMedias();
    }

    // PEDIR CIUDADES
    public static void pedirCiudades() {

        numeroCiudades = Integer.parseInt(
                JOptionPane.showInputDialog(null,
                        "¿Cuántas ciudades quieres introducir?"));

        ciudades = new String[numeroCiudades];

        for (int i = 0; i < ciudades.length; i++) {

            ciudades[i] = JOptionPane.showInputDialog(null,
                    "Introduce el nombre de la ciudad " + (i + 1));
        }
    }

    // PEDIR DÍAS
    public static void pedirDias() {

        dias = Integer.parseInt(
                JOptionPane.showInputDialog(null,
                        "¿Cuántos días quieres registrar?"));
    }

    // PEDIR TEMPERATURAS
    public static void pedirTemperaturas() {

        for (int i = 0; i < numeroCiudades; i++) {

            for (int j = 0; j < dias; j++) {

                for (int k = 0; k < horas; k++) {

                    temperaturas[i][j][k] = Double.parseDouble(
                            JOptionPane.showInputDialog(null,
                                    "Ciudad: " + ciudades[i] +
                                            "\nDía: " + (j + 1) +
                                            "\nHora: " + k +
                                            "\nIntroduce la temperatura"));
                }
            }
        }
    }

    // MOSTRAR MEDIAS
    public static void mostrarMedias() {

        // MEDIA POR CIUDAD
        for (int i = 0; i < numeroCiudades; i++) {

            double suma = 0;

            for (int j = 0; j < dias; j++) {

                for (int k = 0; k < horas; k++) {

                    suma += temperaturas[i][j][k];
                }
            }

            double media = suma / (dias * horas);

            JOptionPane.showMessageDialog(null,
                    "Ciudad: " + ciudades[i] +
                            "\nTemperatura media: " + media);
        }

        // MEDIA POR DÍA
        for (int j = 0; j < dias; j++) {

            double suma = 0;

            for (int i = 0; i < numeroCiudades; i++) {

                for (int k = 0; k < horas; k++) {

                    suma += temperaturas[i][j][k];
                }
            }

            double media = suma / (numeroCiudades * horas);

            JOptionPane.showMessageDialog(null,
                    "Día: " + (j + 1) +
                            "\nTemperatura media: " + media);
        }
    }
}
