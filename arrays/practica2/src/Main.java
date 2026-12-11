
import javax.swing.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int numeroArray;
        int suma = 0;

        numeroArray = Integer.parseInt(
                JOptionPane.showInputDialog(null, "¿Cuántos números quieres generar?")
        );

        int[] numerosAleatorios = new int[numeroArray];

        Random aleatorio = new Random();

        for (int x = 0; x < numerosAleatorios.length; x++) {

            numerosAleatorios[x] = aleatorio.nextInt(100);

            suma = suma + numerosAleatorios[x];

            System.out.println("Posición " + x + ": " + numerosAleatorios[x]);
        }

        JOptionPane.showMessageDialog(null, "La suma de todos los números es: " + suma);
    }
}
