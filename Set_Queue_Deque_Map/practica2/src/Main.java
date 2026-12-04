import javax.swing.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Queue<LocalDate> fechaCaducidad;
    public static Queue<String> nombreProducto;
    public static void main(String[] args) {
        fechaCaducidad= new LinkedList<>();
        nombreProducto= new LinkedList<>();

        try{
            solicitarDatos();
            eliminarProducto();


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }


    }
    public static void solicitarDatos(){
        int pregunta=0;
        String fecha;
        DateTimeFormatter formato= DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate fechaProducto;
        LocalDate hoy= LocalDate.now();
        String nombre;
        do {
            try {
                fecha = JOptionPane.showInputDialog(null, "Teclea le fecha de caducidad");
                if (fecha == null || fecha.isBlank()) {
                    throw new Exception("No puedes dejar la fecha en blanco");
                } else {
                    fechaProducto =LocalDate.parse(fecha,formato);

                        fechaCaducidad.add(fechaProducto);


                }
                nombre=JOptionPane.showInputDialog(null,"teclea el nombre del producto");
                if (nombre.isBlank()|| nombre==null){
                    throw new Exception("No puedes dejar el nombre en blanco");
                }else{
                    nombreProducto.add(nombre);
                }
                pregunta=JOptionPane.showConfirmDialog(null,"¿deseas introducir más productos?");


            }catch (DateTimeException e){
                JOptionPane.showMessageDialog(null,"La fecha debe de coincidir con este formato (dd-MM-yyyy)");
            }catch (Exception e){
                JOptionPane.showMessageDialog(null,e.getMessage());
            }

        }while (pregunta==0);
    }

        public static void eliminarProducto() {

            boolean valido = false;
            String fecha;

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate fechaIntroducida = null;

            while (!valido) {
                try {
                    fecha = JOptionPane.showInputDialog(null, "Teclea la fecha para eliminar los productos caducados");

                    if (fecha == null || fecha.isBlank()) {
                        throw new Exception("No puedes dejar la fecha en blanco");
                    } else {
                        fechaIntroducida = LocalDate.parse(fecha, formato);
                        valido = true;
                    }

                } catch (DateTimeException e) {
                    JOptionPane.showMessageDialog(null, "La fecha debe coincidir con este formato (dd-MM-yyyy)");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage());
                }
            }

            Queue<LocalDate> fechaCaducidadAux = new LinkedList<>();
            Queue<String> nombreProductoAux = new LinkedList<>();

            while (!fechaCaducidad.isEmpty()) {

                LocalDate fechaActual = fechaCaducidad.poll();
                String nombreActual = nombreProducto.poll();

                if (fechaActual.isAfter(fechaIntroducida)) {
                    fechaCaducidadAux.add(fechaActual);
                    nombreProductoAux.add(nombreActual);
                }
            }

            fechaCaducidad.addAll(fechaCaducidadAux);
            nombreProducto.addAll(nombreProductoAux);

            JOptionPane.showMessageDialog(null, "Productos restantes: " + nombreProducto);
        }




}