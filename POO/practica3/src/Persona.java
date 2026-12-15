import javax.swing.*;

public class Persona {
    String nombre;
    int diaNacimiento;
    int mesnacimiento;
    int anllonacimiento;
    String direccion;
    int codigoPostal;
    String ciudad;

    public Persona() {
    }

    public Persona(String nombre, String ciudad, int codigoPostal, String direccion, int anllonacimiento, int mesnacimiento, int diaNacimiento) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.direccion = direccion;
        this.anllonacimiento = anllonacimiento;
        this.mesnacimiento = mesnacimiento;
        this.diaNacimiento = diaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getAnllonacimiento() {
        return anllonacimiento;
    }

    public void setAnllonacimiento(int anllonacimiento) {
        this.anllonacimiento = anllonacimiento;
    }

    public int getMesnacimiento() {
        return mesnacimiento;
    }

    public void setMesnacimiento(int mesnacimiento) {
        this.mesnacimiento = mesnacimiento;
    }

    public int getDiaNacimiento() {
        return diaNacimiento;
    }

    public void setDiaNacimiento(int diaNacimiento) {
        this.diaNacimiento = diaNacimiento;
    }

    public void analizarDatos() {

        int maxAnllo = Main.listaPersonas.get(0).getAnllonacimiento();
        int maxMes = Main.listaPersonas.get(0).getMesnacimiento();
        int maxDay = Main.listaPersonas.get(0).getDiaNacimiento();

        String maxEdad = Main.listaPersonas.get(0).getNombre();

        for (int i = 1; i < Main.listaPersonas.size(); i++) {

            if (Main.listaPersonas.get(i).getAnllonacimiento() < maxAnllo) {

                maxAnllo = Main.listaPersonas.get(i).getAnllonacimiento();
                maxMes = Main.listaPersonas.get(i).getMesnacimiento();
                maxDay = Main.listaPersonas.get(i).getDiaNacimiento();
                maxEdad = Main.listaPersonas.get(i).getNombre();

            } else if (Main.listaPersonas.get(i).getAnllonacimiento() == maxAnllo) {

                if (Main.listaPersonas.get(i).getMesnacimiento() < maxMes) {

                    maxAnllo = Main.listaPersonas.get(i).getAnllonacimiento();
                    maxMes = Main.listaPersonas.get(i).getMesnacimiento();
                    maxDay = Main.listaPersonas.get(i).getDiaNacimiento();
                    maxEdad = Main.listaPersonas.get(i).getNombre();

                } else if (Main.listaPersonas.get(i).getMesnacimiento() == maxMes) {

                    if (Main.listaPersonas.get(i).getDiaNacimiento() < maxDay) {

                        maxAnllo = Main.listaPersonas.get(i).getAnllonacimiento();
                        maxMes = Main.listaPersonas.get(i).getMesnacimiento();
                        maxDay = Main.listaPersonas.get(i).getDiaNacimiento();
                        maxEdad = Main.listaPersonas.get(i).getNombre();

                    }
                }
            }
        }

        JOptionPane.showMessageDialog(null, "La persona de mayor edad es: " + maxEdad);
    }


    }

