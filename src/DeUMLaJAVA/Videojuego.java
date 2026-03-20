package DeUMLaJAVA;

import java.util.ArrayList;
import java.util.List;

public abstract class Videojuego implements IJugable {
    private String titulo;
    protected double precio;
    private String genero;
    private List<Logro> logros; 

    public Videojuego(String titulo, double precio, String genero) {
        this.titulo = titulo;
        this.precio = precio;
        this.genero = genero;
        this.logros = new ArrayList<>();
    }

    public void añadirLogro(String nombre, int puntos) {
        this.logros.add(new Logro(nombre, puntos));
    }

    public String getTitulo() { return titulo; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return titulo + " (" + genero + ") - " + precio + "€";
    }
}