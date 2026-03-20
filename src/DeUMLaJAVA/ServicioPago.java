package DeUMLaJAVA;

public class ServicioPago {
    public static boolean procesarPago(Usuario usuario, double importe) {
        if (usuario.getSaldo() >= importe) {
            usuario.setSaldo(usuario.getSaldo() - importe);
            return true;
        }
        return false;
    }
}