package models;

public class VolumeData {
    private String nombre;
    private double volumen;

    public VolumeData(String nombre, double volumen) {
        this.nombre = nombre;
        this.volumen = volumen;
    }

    public VolumeData() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    @Override
    public String toString() {
        return "VolumeData{" + "nombre=" + nombre + ", volumen=" + volumen + '}';
    }
    
    
}
