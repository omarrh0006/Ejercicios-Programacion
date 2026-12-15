import javax.swing.*;
import java.util.ArrayList;

public class Alumno {
    private String codigo;
    private String nombre;
    private String domicilio;
    private int telefono;

    public Alumno() {
    }

    public Alumno(String codigo, int telefono, String domicilio, String nombre) {
        this.codigo = codigo;
        this.telefono = telefono;
        this.domicilio = domicilio;
        this.nombre = nombre;
    }



    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void mostrarDatos(String codigo2) {
        boolean encontrado=false;
        for (int i=0;i<Main.codigoAlumnos.size();i++){
            Alumno alumno = Main.codigoAlumnos.get(i);
            if (alumno.codigo.equals(codigo2)){
                JOptionPane.showMessageDialog(null,alumno.getNombre());
                encontrado=true;
            }
        }
        if (encontrado==false){
            JOptionPane.showMessageDialog(null,"Nombre no encontrado");
        }
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
