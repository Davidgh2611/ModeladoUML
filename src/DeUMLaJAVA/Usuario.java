package DeUMLaJAVA;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nickname;
    private String email;
    private double saldo;
    private List<Videojuego> biblioteca; 

    public Usuario(String nickname, String email, double saldo) {
        this.nickname = nickname;
        this.email = email;
        this.saldo = saldo;
        this.biblioteca = new ArrayList<>();
    }

    public void comprarVideojuego(Videojuego juego) {
        if (ServicioPago.procesarPago(this, juego.getPrecio())) {
            biblioteca.add(juego);
            System.out.println("[COMPRA] " + nickname + " ha adquirido " + juego.getTitulo());
        } else {
            System.out.println("[ERROR] Saldo insuficiente para " + juego.getTitulo());
        }
    }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    @Override
    public String toString() {
        return "Usuario: " + nickname + " | Saldo: " + saldo + "€ | Juegos: " + biblioteca.size();
    }
}