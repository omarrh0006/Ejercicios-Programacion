
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        char[] abc = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
                'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
                'U', 'V', 'W', 'X', 'Y', 'Z'};

        StringBuilder imprimir = new StringBuilder();
        int posicion = posicionArray();

        while (posicion != -1) {

            if (posicion >= 0 && posicion < abc.length) {
                imprimir.append(abc[posicion]);
            } else {
                JOptionPane.showMessageDialog(null, "Error, inserte otra posición");
            }

            posicion = posicionArray();
        }

        JOptionPane.showMessageDialog(null, "Cadena resultante: " + imprimir);

    }

    public static int posicionArray() {
        int posicion = Integer.parseInt(
                JOptionPane.showInputDialog(null, "Teclea la posición de la letra")
        );

        return posicion;
    }
}
