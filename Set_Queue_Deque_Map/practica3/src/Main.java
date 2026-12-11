import javax.swing.*;
import java.util.ArrayDeque;
import java.util.Deque;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static Deque <String> libros;
    public static void main(String[] args) {
        libros= new ArrayDeque<>();
        mostrarMenu();

    }

    public static void mostrarMenu(){
        String menu="";
        do {
             menu= JOptionPane.showInputDialog(null,"--GESTION DE LIBROS-- \n"+
                     "a) Añadir un libro a la pila\n"+
                     "b) Consultar el libro en la parte superior\n"+
                     "c) Retirar el libro\n"+
                      "d) Mostrar todos los libros\n"+
                     "e) verificar si la pila esta vacía\n"+
                     "f) salir del programa");

             menu=menu.toLowerCase();
             switch (menu){
                 case "a"-> anadirLibro();
                 case "b" -> consultarLibro();
                 case "c"-> retirarLibro();
                 case "d" -> mostrarTodosLibros();
                 case "e" -> pilaVacia();
                 case "f"-> JOptionPane.showMessageDialog(null,"Cerrando el programa");
                 default -> JOptionPane.showMessageDialog(null,"Opción no válida");
             }

        }while(!menu.equalsIgnoreCase("f"));

    }

    public static void anadirLibro(){
        int pregunta=0;
        String nombreLibro;
      do {
          try{
              nombreLibro=JOptionPane.showInputDialog(null,"Teclea el nombre del libro");
              if (nombreLibro.isEmpty() || nombreLibro==null){
                  throw new Exception("No puede dejar el nombre del libro en blanco");
              }else {
                  libros.push(nombreLibro);
                  pregunta=JOptionPane.showConfirmDialog(null,"¿Deseas introducir más nombre?");
              }

          } catch (Exception e) {
              JOptionPane.showMessageDialog(null,e.getMessage());
          }


      }while (pregunta==0);
    }

    public static void consultarLibro(){
       JOptionPane.showMessageDialog(null,libros.peek());
    }

    public static void retirarLibro(){
        if (!libros.isEmpty()){
            String libroBorrado= libros.pop();
            JOptionPane.showMessageDialog(null,libroBorrado);
        }else{
            JOptionPane.showMessageDialog(null,"la cadena no conitene el libro");
        }
    }

    public static void mostrarTodosLibros(){
        if (!libros.isEmpty()){
            for (String dato: libros){
                JOptionPane.showMessageDialog(null,libros);
            }
        }else {
            JOptionPane.showMessageDialog(null,"cadena de libro vacía");
        }
    }

    public static void pilaVacia(){
        if (libros.isEmpty()){
            JOptionPane.showMessageDialog(null,"la pila esta vacía");
        }else {
            JOptionPane.showMessageDialog(null,"La pila si que contiene nombres");
        }
    }
}