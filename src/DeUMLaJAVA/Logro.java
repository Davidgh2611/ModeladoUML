package DeUMLaJAVA;

public class Logro {
    private String nombre;
    private int puntosXP;

    public Logro(String nombre, int puntosXP) {
        this.nombre = nombre;
        this.puntosXP = puntosXP;
    }

    @Override
    public String toString() {
        return nombre + " [" + puntosXP + " XP]";
    }
}