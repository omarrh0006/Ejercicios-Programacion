
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        int[] codigo = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
        int[] unidades = new int[10];

        introducirVentas(codigo, unidades);
        ordenarProductos(codigo, unidades);
        mostrarResultados(codigo, unidades);
    }


    public static void introducirVentas(int[] codigo, int[] unidades) {

        int codigoIntroducido;
        int cantidad;
        int posicion;

        do {

            codigoIntroducido = Integer.parseInt(
                    JOptionPane.showInputDialog("Introduce el código del producto (0 para terminar):"));

            if (codigoIntroducido != 0) {

                // Comprobar si el código existe
                posicion = -1;

                for (int i = 0; i < codigo.length; i++) {

                    if (codigo[i] == codigoIntroducido) {
                        posicion = i;
                    }
                }

                if (posicion != -1) {

                    cantidad = Integer.parseInt(
                            JOptionPane.showInputDialog("Introduce las unidades vendidas:"));

                    unidades[posicion] = unidades[posicion] + cantidad;

                } else {
                    JOptionPane.showMessageDialog(null, "El código no es válido.");
                }
            }

        } while (codigoIntroducido != 0);
    }


    public static void ordenarProductos(int[] codigo, int[] unidades) {

        for (int i = 0; i < unidades.length - 1; i++) {

            for (int j = i + 1; j < unidades.length; j++) {

                if (unidades[i] > unidades[j]) {

                    // Intercambiar unidades
                    int auxUnidades = unidades[i];
                    unidades[i] = unidades[j];
                    unidades[j] = auxUnidades;

                    // Intercambiar códigos
                    int auxCodigo = codigo[i];
                    codigo[i] = codigo[j];
                    codigo[j] = auxCodigo;
                }
            }
        }
    }


    public static void mostrarResultados(int[] codigo, int[] unidades) {

        String resultado = "PRODUCTOS ORDENADOS POR UNIDADES VENDIDAS\n\n";

        for (int i = 0; i < codigo.length; i++) {

            resultado = resultado + "Código: " + codigo[i] +
                    " - Unidades vendidas: " + unidades[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}
