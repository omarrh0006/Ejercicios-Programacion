import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static String[] asignaturasValidas={"PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};
    public static ArrayList<String> nombre;
    public static ArrayList<ArrayList<String>> asignaturas;
    public static ArrayList<ArrayList<Integer>> notas;


    public static void main(String[] args) {
        nombre= new ArrayList<>();
        asignaturas= new ArrayList<>();
        notas= new ArrayList<>();
        try{
            pedirDatosAlumno();
            pedirAsignaturas();
            pedirNotas();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error: " + e.getMessage());
        }

    }
    public static void pedirDatosAlumno(){
        String nombreAlumno ="";
        int pregunta=0;
        do {
            try{
                nombreAlumno=JOptionPane.showInputDialog(null,"teclea el nombre");
                if (nombreAlumno.isBlank() || nombreAlumno==null){
                    throw new Exception("el nombre no puede estar vacío");
                }else{
                    nombre.add(nombreAlumno);
                    pregunta=JOptionPane.showConfirmDialog(null,"deseas añadir más nombres?");

                }
            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+e.getMessage());
            }
        }while(pregunta==0);

    }

   /* public static void pedirAsignaturas(){

        String asig="";
        int pregunta=0;
        do {
            try{
                asig=JOptionPane.showInputDialog(null,"tecla la asignatura");
                if (asig==null || asig.isBlank()){
                    throw new Exception("No puedes dejar la asignatura vacía");
                }
                for (int i=0; i<asignaturasValidas.length;i++){
                    if (asig.equalsIgnoreCase(asignaturasValidas[i])){


                    }else {
                        JOptionPane.showMessageDialog(null,"asignatura incorrecta");
                    }
                }
                pregunta=JOptionPane.showConfirmDialog(null,"Deseas añadir más asignaturas?");
            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+e.getMessage());
            }
        }while (pregunta==0);

    }*/


    public static void pedirNotas(){}
    public static void pedirAsignaturas(){

        String asig="";
        int pregunta=0;
        ArrayList<String> listaAsignaturas = new ArrayList<>();

        do {
            try{
                asig=JOptionPane.showInputDialog(null,"Teclea la asignatura");

                if (asig==null || asig.isBlank()){
                    throw new Exception("No puedes dejar la asignatura vacía");
                }

                int i=0;

                while (i<asignaturasValidas.length && !asig.equalsIgnoreCase(asignaturasValidas[i])){
                    i++;
                }

                if (i==asignaturasValidas.length){
                    throw new Exception("Asignatura incorrecta");
                }

                listaAsignaturas.add(asig);

                pregunta=JOptionPane.showConfirmDialog(null,
                        "¿Deseas añadir más asignaturas?");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+e.getMessage());
                pregunta=0;
            }

        }while (pregunta==0);

        asignaturas.add(listaAsignaturas);
    }
}