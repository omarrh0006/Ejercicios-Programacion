import javax.swing.*;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Set<String> porteros;
    public static Set<String> defensas;
    public static Set <String> centroCampistas;
    public static Set<String> delanteros;
    public static void main(String[] args) {
        porteros= new HashSet<>();
        defensas= new HashSet<>();
        centroCampistas= new HashSet<>();
        delanteros= new HashSet<>();
            datosPorteros();
            datosDefensas();
            datosDelanteros();
            datosCentroCampistas();
            gestionJugadores();


    }
    public static void datosPorteros(){
        int pregunta=0;
        String nombre;
        do {
            try{
                nombre= JOptionPane.showInputDialog(null,"Teclea el nombre del portero");
                if (nombre.isBlank() || nombre==null){
                    throw new Exception("No puede dejar el nombre en blanco");

                }else {
                    porteros.add(nombre);
                }
                pregunta=JOptionPane.showConfirmDialog(null,"Deseas introducir más porteros?");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+ e.getMessage());
            }

        }while (pregunta==0);
    }

    public static void datosDefensas(){
        int pregunta=0;
        String nombre;
        do {
            try{
                nombre= JOptionPane.showInputDialog(null,"Teclea el nombre de la defensa");
                if (nombre.isBlank() || nombre==null){
                    throw new Exception("No puede dejar el nombre en blanco");

                }else {
                    defensas.add(nombre);
                }
                pregunta=JOptionPane.showConfirmDialog(null,"Deseas introducir más defensas?");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+ e.getMessage());
            }

        }while (pregunta==0);
    }

    public static void datosDelanteros(){
        int pregunta=0;
        String nombre;
        do {
            try{
                nombre= JOptionPane.showInputDialog(null,"Teclea el nombre del delantero");
                if (nombre.isBlank() || nombre==null){
                    throw new Exception("No puede dejar el nombre en blanco");

                }else {
                    delanteros.add(nombre);
                }
                pregunta=JOptionPane.showConfirmDialog(null,"Deseas introducir más delanteros?");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+ e.getMessage());
            }

        }while (pregunta==0);
    }

    public static void datosCentroCampistas(){
        int pregunta=0;
        String nombre;
        do {
            try{
                nombre= JOptionPane.showInputDialog(null,"Teclea el nombre del jugadro centrocampista");
                if (nombre.isBlank() || nombre==null){
                    throw new Exception("No puede dejar el nombre en blanco");

                }else {
                    centroCampistas.add(nombre);
                }
                pregunta=JOptionPane.showConfirmDialog(null,"¿Deseas introducir más jugadores centrocampistas?");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Error: "+ e.getMessage());
            }

        }while (pregunta==0);
    }

    public static void gestionJugadores() {
        String menu = JOptionPane.showInputDialog(null, "¿ Que desa realizar ? \n" +
                "a) Dar de alta a un jugador. \n" + "b) Dar de baja jugadorm \n" + "c) Modificar datos jugador \n" + "c) salir");
        menu = menu.toLowerCase();
        do {
        switch (menu) {

            case "a" -> altaJugador();
            case "b" -> bajaJugador();
            case "c" -> modificarJugador();
            case "d" -> JOptionPane.showMessageDialog(null, "Cerrando el programa");
            default -> JOptionPane.showMessageDialog(null, "Opción no válida");
        }
     }while (menu!="d");
    }

    public static void altaJugador(){
        String nombre= JOptionPane.showInputDialog(null,"Teclea nombre del jugador");
        String posicion= JOptionPane.showInputDialog(null, "En que posición juega el jugador? \n"+
                "a) portero \n"+ "b) defensa \n"+ "c) delantero \n"+ "d) centrocampo ");

        if (posicion.equals("a")){
            if (porteros.contains(nombre)){
                JOptionPane.showMessageDialog(null,"Este nombre ya existe");
            }else{
                porteros.add(nombre);
                JOptionPane.showMessageDialog(null,"el jugador "+ nombre+" ha sido añdido correctamente");
            }

        } else if (posicion.equalsIgnoreCase("b")) {
            if (porteros.contains(nombre)){
                JOptionPane.showMessageDialog(null,"Este nombre ya existe");
            }else{
                defensas.add(nombre);
                JOptionPane.showMessageDialog(null,"el jugador "+ nombre+" ha sido añdido correctamente");
            }
        } else if (posicion.equalsIgnoreCase("c")){
            delanteros.add(nombre);
            JOptionPane.showMessageDialog(null,"el jugador "+ nombre+" ha sido añdido correctamente");
        }else if (posicion.equalsIgnoreCase("d")){

        }else{
            JOptionPane.showMessageDialog(null,"Error: Opción no válida");
        }

    }

    public static void bajaJugador(){
        String nombre= JOptionPane.showInputDialog(null,"Teclea nombre del jugador");
        String posicion= JOptionPane.showInputDialog(null, "En que posición juega el jugador? \n"+
                "a) portero \n"+ "b) defensa \n"+ "c) delantero \n"+ "d) centrocampo ");

        if (posicion.equals("a")){

        } else if (posicion.equalsIgnoreCase("b")) {

        } else if (posicion.equalsIgnoreCase("c")){

        }else if (posicion.equalsIgnoreCase("d")){

        }else{
            JOptionPane.showMessageDialog(null,"Error: Opción no válida");
        }

    }

    public static void modificarJugador(){
        String nombre= JOptionPane.showInputDialog(null,"Teclea nombre del jugador");
        String posicion= JOptionPane.showInputDialog(null, "En que posición juega el jugador? \n"+
                "a) portero \n"+ "b) defensa \n"+ "c) delantero \n"+ "d) centrocampo ");


        if (posicion.equals("a")){

        } else if (posicion.equalsIgnoreCase("b")) {

        } else if (posicion.equalsIgnoreCase("c")){

        }else if (posicion.equalsIgnoreCase("d")){

        }else{
            JOptionPane.showMessageDialog(null,"Error: Opción no válida");
        }

    }




}