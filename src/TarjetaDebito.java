public class TarjetaDebito extends Cuenta{
    
     public TarjetaDebito(double apertura) {
        super(apertura);
    }

    public void retirar(double cantidad) {
        if (cantidad <= montoActual) {
            montoActual -= cantidad;
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
    
}
