import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static  ArrayList<Double> lista1;
    public static String menu;
    public static void main(String[] args) {
        lista1= new ArrayList();
       pedirNumero();
       llenarLista();
        mostrarMenu();
    }

    public static double pedirNumero(){
        boolean valido= false;
        double numero=0;
        while (!valido){
            try{
            numero= Double.parseDouble(JOptionPane.showInputDialog(null,"teclea el nuemro"));
            valido=true;
            }catch (NumberFormatException e){

            }
        }
        return numero;
    }

    public static void llenarLista(){
        lista1.add(pedirNumero());
    }

    public static void crearArraylist(){
        double numero=0.0;

        do {
            try{
                numero= Double.parseDouble(JOptionPane.showInputDialog(null,"Teclea el numero para añadirlo a la lista \n Para finalizar teclea 555"));


            }catch (NumberFormatException e ){
                JOptionPane.showMessageDialog(null,"Numero no válido");
            }

        }while (numero!=555);
    }
    public static void mostrarMenu(){
      menu= JOptionPane.showInputDialog(null," MENU \n"+
              " a) Visualizar el valor máximo y el mínimo.\n" +
              " b) Solicitar un número y buscarlo. Muestra un mensaje indicando si lo has encontrado o no.\n" +
              " c) Solicitarunn´umero,buscarloyborrarlo.Sinoseencuentramuestra un mensaje de error.\n" +
              " d) Convertir el arrayList en un array.\n" +
              " e) Si no esta vacío, mostrar el número de elementos que contiene.\n" +
              " f) Insertar un nuevo elemento por el final.\n" +
              " g) Insertar un nuevo elemento en la posición que te indique el usuario.\n" +
              " h) Borrar un elemento de una posición concreta.\n" +
              " i) Calcular la sumaylamediaaritmética de los valores contenidos.\n" +
              " j) Finalizar.\n");
      menu=menu.toLowerCase();
      /*switch (menu){
          case "a" ->
          case "b" ->
          case "c" ->
          case "d" ->
          case "e" ->
          case "f" ->
          case "g" ->
          case "h" ->
          case "i" ->
          case "j" ->
          default -> JOptionPane.showMessageDialog(null,"Opcion incorrecta");*/


      }

    }


