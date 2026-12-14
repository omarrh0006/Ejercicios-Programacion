import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static ArrayList<Alumno> codigoAlumnos= new ArrayList<>();
    public static void main(String[] args) {


        Alumno alumno1= new Alumno(6789,6024477,"Vitoria","iker");
        codigoAlumnos.add(alumno1);
        Alumno alumno2 = new Alumno(101112,6024477,"Vitoria","iker");
        codigoAlumnos.add(alumno2);
        Alumno alumno3=new Alumno(123,6024477,"Vitoria","iker");
        codigoAlumnos.add(alumno3);

        int codigo2 = Integer.parseInt(
                JOptionPane.showInputDialog(null, "Teclea el código del alumno")
        );

        alumno1.mostrarDatos(codigo2);











    }
}