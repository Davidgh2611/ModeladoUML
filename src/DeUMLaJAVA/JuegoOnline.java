package DeUMLaJAVA;

public class JuegoOnline extends Videojuego {
    private int servidores;

    public JuegoOnline(String titulo, double precio, String genero, int servidores) {
        super(titulo, precio, genero);
        this.servidores = servidores;
    }

    @Override
    public void iniciarPartida() {
        System.out.println(">>> Conectando a los " + servidores + " servidores de " + getTitulo() + "...");
    }
}