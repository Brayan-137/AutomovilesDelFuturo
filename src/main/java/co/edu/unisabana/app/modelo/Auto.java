package co.edu.unisabana.app.modelo;

public class Auto {
    String id;
    String modelo;
    String marca;
    int anio;
    double precio;
    boolean disponible;

    public Auto(String id, String modelo, String marca, int anio, double precio, boolean disponible) {
        this.id = id;
        this.modelo = modelo;
        this.marca = marca;
        this.anio = anio;
        this.precio = precio;
        this.disponible = disponible;
    }

    public String obtenerInformacion() {
        return "Auto [id=" + id + ", modelo=" + modelo + ", marca=" + marca + ", anio=" + anio + ", precio=" + precio + ", disponible=" + disponible + "]";
    }

    public String actualizarPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
        return "El precio del auto " + id + " ha sido actualizado a: " + this.precio;
    }
}
