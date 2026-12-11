//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        String mes = verificarMes();

        JOptionPane.showMessageDialog(null, "El mes " + mes + " es correcto.");
    }

    public static String verificarMes() {

        boolean valido = false;
        String mes = "";

        String[] meses = {
                "enero", "febrero", "marzo", "abril",
                "mayo", "junio", "julio", "agosto",
                "septiembre", "octubre", "noviembre", "diciembre"
        };

        while (!valido) {

            mes = JOptionPane.showInputDialog(null, "Introduce un mes del año:");

            if (mes == null || mes.isEmpty()) {

                JOptionPane.showMessageDialog(null, "No puedes dejar el campo vacío.");

            } else {

                mes = mes.toLowerCase();

                for (int i = 0; i < meses.length; i++) {

                    if (mes.equals(meses[i])) {
                        valido = true;
                    }
                }

                if (!valido) {
                    JOptionPane.showMessageDialog(null, "El mes introducido no es correcto.");
                }
            }
        }

        return mes;
    }
}
