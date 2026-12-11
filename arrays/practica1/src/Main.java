import javax.swing.*;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double [] numeros= new double[10];
        //numeros [0] = Double.parseDouble(JOptionPane.showInputDialog("Teclea los numeros"));


        for (int x=0; x<numeros.length;x++){
            numeros [x] = Double.parseDouble(JOptionPane.showInputDialog("Teclea los numeros"));

        }
        JOptionPane.showMessageDialog(null,"el numero menor es " + Arrays.stream(numeros).min() + " \n El numero mayor es" +
                Arrays.stream(numeros).max());

    }
}