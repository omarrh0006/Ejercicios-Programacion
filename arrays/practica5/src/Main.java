
import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {

        String cadena = verificarCadena();

        int[] contador = new int[26];
        char[] letras = new char[26];

        // Guardar las letras del abecedario
        for (int i = 0; i < letras.length; i++) {
            letras[i] = (char) ('a' + i);
        }

        // Contar las letras
        for (int i = 0; i < cadena.length(); i++) {

            char letra = cadena.charAt(i);

            for (int j = 0; j < letras.length; j++) {

                if (letra == letras[j]) {
                    contador[j]++;
                }
            }
        }

        // Mostrar resultados
        String resultado = "FRECUENCIA DE LETRAS\n\n";

        for (int i = 0; i < letras.length; i++) {

            if (contador[i] > 0) {
                resultado = resultado + letras[i] + ": " + contador[i] + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, resultado);
    }

    public static String verificarCadena() {

        boolean valido = false;
        String cadena = "";

        String regex = "^[A-Za-z ]+$";
        Pattern pat = Pattern.compile(regex);

        while (!valido) {

            cadena = JOptionPane.showInputDialog(null, "Teclea una cadena de caracteres");

            if (cadena == null || cadena.isEmpty()) {

                JOptionPane.showMessageDialog(null, "No puedes dejar el campo vacío");

            } else {

                Matcher mat = pat.matcher(cadena);

                if (mat.matches()) {

                    valido = true;
                    cadena = cadena.toLowerCase().replace(" ", "");

                } else {

                    JOptionPane.showMessageDialog(null, "Solo puedes introducir letras y espacios");
                }
            }
        }

        return cadena;
    }
}
