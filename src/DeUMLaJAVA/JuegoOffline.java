package DeUMLaJAVA;

public class JuegoOffline extends Videojuego {
    private boolean tieneModoHistoria;

    public JuegoOffline(String titulo, double precio, String genero, boolean historia) {
        super(titulo, precio, genero);
        this.tieneModoHistoria = historia;
    }

    @Override
    public void iniciarPartida() {
        System.out.println(">>> Cargando partida local de " + getTitulo() + ". Modo historia: " + tieneModoHistoria);
    }
}