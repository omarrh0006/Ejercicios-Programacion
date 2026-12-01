import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static ArrayList<Double> lista1;

    public static void main(String[] args) {

        try {
            lista1 = new ArrayList<>();
            pedirNumero();
            mostrarMenu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }


    }

    public static double pedirNumero() {
        boolean valido = false;
        double numero = 0;
        int pregunta;
        while (!valido) {
            try {
                numero = Double.parseDouble(JOptionPane.showInputDialog(null, "teclea el numero que deseas añadir a la lista"));
                lista1.add(numero);
                pregunta = JOptionPane.showConfirmDialog(null, "desea seguir?");
                if (pregunta != 0) {
                    valido = true;
                } else {
                    valido = false;
                }

            } catch (NumberFormatException e) {

            }
        }
        return numero;
    }

    public static void mostrarMenu() {
            String menu;

            do {
                menu = JOptionPane.showInputDialog(null, " MENU \n" +
                        " a) el valor máximo y el mínimo.\n" +
                        " b) Solicitar un número y buscarlo.\n" +
                        " c) borrar número\n" +
                        " d) Convertir el arrayList en un array.\n" +
                        " e) mostrar el número de elementos que contiene la lista.\n" +
                        " f) Insertar un nuevo elemento por el final.\n" +
                        " g) Insertar un nuevo elemento en la posición.\n" +
                        " h) Borrar un elemento de una posición concreta.\n" +
                        " i) Calcular la suma y la media aritmética.\n" +
                        " j) Finalizar.\n");

                if (menu != null) {
                    menu = menu.toLowerCase();

                    switch (menu) {
                        case "a" -> f1();
                        case "b" -> f2();
                        case "c" -> f3();
                        case "d" -> f4();
                        case "e" -> f5();
                        case "f" -> f6();
                        case "g" -> f7();
                        case "h" -> f8();
                        case "i" -> f9();
                        case "j" -> JOptionPane.showMessageDialog(null, "Cerrando el programa");
                        default -> JOptionPane.showMessageDialog(null, "Opción incorrecta");
                    }
                }

            } while (menu != null && !menu.equals("j"));
        }


    public static void f1(){
      double numeroMax= lista1.get(0);
      double numeromin=lista1.get(0);

      for (int x=1;x< lista1.size();x++){
          if (lista1.get(x)>numeroMax){
              numeroMax= lista1.get(x);
          } else if (lista1.get(x)<numeromin) {
              numeromin=lista1.get(x);
          }
      }
      JOptionPane.showMessageDialog(null,"El numero menor es "+ numeromin+ "\n el nuemro mayor es "+ numeroMax);

    }

    public static void f2(){
        double numero= Double.parseDouble(JOptionPane.showInputDialog(null,"qué numero deseas buscar"));
        if (lista1.contains(numero)){
            JOptionPane.showMessageDialog(null,"El numero si que esta en la lista");
        }else{
            JOptionPane.showMessageDialog(null,"El numero no esta en la lista");
        }

    }
    public static void f3() {
        double numero = Double.parseDouble(JOptionPane.showInputDialog(null, "qué numero deseas borrar"));
        if (lista1.contains(numero)) {
            lista1.remove(numero);

        } else {
            JOptionPane.showMessageDialog(null, "Error: el numero no esta en la lista");

        }

    }
    public static void f4(){
        Double[] array= lista1.toArray(new Double[0]);

    }
    public static void f5(){
        JOptionPane.showMessageDialog(null, lista1.size());
    }
    public static void f6(){
        double numero= Double.parseDouble(JOptionPane.showInputDialog(null,"que numero quieres añadir"));
        lista1.add(numero);
    }
    public static void f7(){
        double numero= Double.parseDouble(JOptionPane.showInputDialog(null,"que numero quieres añadir"));
        int posicion= Integer.parseInt(JOptionPane.showInputDialog(null,"en que posción quieres añadir el numero"));
        lista1.add(posicion,numero);
    }
    public static void f8(){
        int posicion= Integer.parseInt(JOptionPane.showInputDialog(null," que posción de número quieres borrar el numero"));
        lista1.remove(posicion);
    }
    public static void f9(){
        double suma=0;
        double media;
        for (int i=0;i< lista1.size();i++){
            suma=suma + lista1.get(i);
        }
        media=suma/ lista1.size();
        JOptionPane.showMessageDialog(null,"La media de la lista es de "+ media);
    }

}


