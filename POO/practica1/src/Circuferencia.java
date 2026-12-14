public class Circuferencia {
    private double radio;

    public Circuferencia(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double longitud(){
        double longitud= 2*Math.PI*radio;
        return longitud;
    }

    public double area(){
        double area= Math.PI * radio * radio;
        return area;
    }

    public double volumen(){
        double volumen= Math.PI * radio * radio * radio /3;
        return volumen;
    }



    @Override
    public String toString() {
        return "Circuferencia{" +
                "radio=" + radio +
                "la longitud= "+ longitud() + "el volumen= "+ volumen();
    }
}
