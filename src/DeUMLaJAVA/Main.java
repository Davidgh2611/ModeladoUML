package DeUMLaJAVA;

public class Main {
    public static void main(String[] args) {
        Usuario miUsuario = new Usuario("GamerLeyenda", "gamer@mail.com", 60.0);

        Videojuego csgo = new JuegoOnline("Counter Strike", 0.0, "Shooter", 50);
        Videojuego elden = new JuegoOffline("Elden Ring", 59.99, "RPG", true);
        Videojuego fifa = new JuegoOnline("FC 25", 70.0, "Deportes", 20);

        elden.añadirLogro("Vencer a Malenia", 100);

        miUsuario.comprarVideojuego(csgo);  
        miUsuario.comprarVideojuego(elden); 
        miUsuario.comprarVideojuego(fifa);  

        System.out.println("\n--- Iniciando sesión de juego ---");
        csgo.iniciarPartida();
        elden.iniciarPartida();

        System.out.println("\n" + miUsuario);
    }
}