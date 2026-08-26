public class CuentaAhorro extends Cuenta {
    
    public CuentaAhorro(double apertura) {
        super(apertura);
    }

    public void invertir(double cantidad) {
        double ganancia = cantidad * 0.10;
        montoActual += ganancia;
    }
}