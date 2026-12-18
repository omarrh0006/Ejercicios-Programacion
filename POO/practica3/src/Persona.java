
import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;

public class Persona {

    private String nombre;
    private int diaNacimiento;
    private int mesnacimiento;
    private int anllonacimiento;
    private String direccion;
    private String codigoPostal;
    private String ciudad;

    public Persona() {
    }

    public Persona(String nombre, String ciudad, String codigoPostal,
                   String direccion, int anllonacimiento,
                   int mesnacimiento, int diaNacimiento) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }

        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        }

        if (codigoPostal == null || !codigoPostal.matches("[0-9]{5}")) {
            throw new IllegalArgumentException("El código postal debe tener 5 cifras");
        }

        try {
            LocalDate.of(anllonacimiento, mesnacimiento, diaNacimiento);
        } catch (Exception e) {
            throw new IllegalArgumentException("La fecha de nacimiento no es válida");
        }

        if (LocalDate.of(anllonacimiento, mesnacimiento, diaNacimiento)
                .isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura");
        }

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

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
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

    // 1. Encontrar a la persona de mayor edad
    public static void nombreMayor() {

        if (Main.listaPersonas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay personas");
        } else {

            Persona personaMayor = Main.listaPersonas.get(0);

            for (int i = 1; i < Main.listaPersonas.size(); i++) {

                Persona personaActual = Main.listaPersonas.get(i);

                LocalDate fechaActual = LocalDate.of(
                        personaActual.getAnllonacimiento(),
                        personaActual.getMesnacimiento(),
                        personaActual.getDiaNacimiento()
                );

                LocalDate fechaMayor = LocalDate.of(
                        personaMayor.getAnllonacimiento(),
                        personaMayor.getMesnacimiento(),
                        personaMayor.getDiaNacimiento()
                );

                if (fechaActual.isBefore(fechaMayor)) {
                    personaMayor = personaActual;
                }
            }

            JOptionPane.showMessageDialog(null,
                    "La persona de mayor edad es: " + personaMayor.getNombre());
        }
    }

    // 2. Mostrar las personas que viven en Elche
    public static void residenciaElche() {

        String nombres = "";
        boolean encontrado = false;

        for (int i = 0; i < Main.listaPersonas.size(); i++) {

            Persona persona = Main.listaPersonas.get(i);

            if (persona.getCiudad().equalsIgnoreCase("Elche")) {

                nombres += persona.getNombre() + "\n";
                encontrado = true;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(null,
                    "Personas que viven en Elche:\n" + nombres);
        } else {
            JOptionPane.showMessageDialog(null,
                    "No hay personas que vivan en Elche");
        }
    }

    // 3. Contar las personas mayores de edad
    public static void mayoresEdad() {

        int contador = 0;

        for (int i = 0; i < Main.listaPersonas.size(); i++) {

            Persona persona = Main.listaPersonas.get(i);

            LocalDate fechaNacimiento = LocalDate.of(
                    persona.getAnllonacimiento(),
                    persona.getMesnacimiento(),
                    persona.getDiaNacimiento()
            );

            int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();

            if (edad >= 18) {
                contador++;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Número de personas mayores de edad: " + contador);
    }
}
