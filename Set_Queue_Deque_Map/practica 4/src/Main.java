import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Map <String, Integer> contactos;
    public static void main(String[] args) {
    contactos =new HashMap<>();

    try{
        mostrarMenu();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,e.getMessage());
    }

    }
    public static void mostrarMenu(){
        int menu=0;
        do {
            try{
                menu=Integer.parseInt(JOptionPane.showInputDialog(null,"--MENU CONTACTOS--\n"+
                        "1) Añadir un nuevo número.\n"+ "2) Borrar un número\n"+ "3) Buscar un número\n"+ "4) Borrar por nombre\n"+
                        "5) Buscar por persona\n"+ "6) salir"));
                switch (menu){
                    case 1-> anadirNumero();
                    case 2-> borrarNuemro();
                    case 3-> buscarNumero();
                    case 4-> borrarPorNombre();
                    case 5-> buscarPorNombre();
                    case 6-> JOptionPane.showMessageDialog(null,"cerrando el programa");
                    default -> JOptionPane.showMessageDialog(null,"opción no válida");

                }

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,e.getMessage());
            }

        }while (menu!=6);
    }
    public static void anadirNumero(){}

    public static void borrarNuemro(){}

    public static void buscarNumero(){}

    public static void borrarPorNombre(){}

    public static void buscarPorNombre(){}

}