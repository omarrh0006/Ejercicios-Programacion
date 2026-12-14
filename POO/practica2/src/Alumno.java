import javax.swing.*;
import java.util.ArrayList;

public class Alumno {
    private int codigo;
    private String nombre;
    private String domicilio;
    private int telefono;

    public Alumno(int codigo, int telefono, String domicilio, String nombre) {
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

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void mostrarDatos(int codigo2) {

        for (Alumno alumno : Main.codigoAlumnos) {

            if (alumno.getCodigo() == codigo2) {
                JOptionPane.showMessageDialog(null, alumno);
            }else {
                JOptionPane.showMessageDialog(null,"Código no encontardo");
            }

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
