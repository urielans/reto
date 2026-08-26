public class TarjetaCredito extends Cuenta {

    public TarjetaCredito(double apertura) {
        super(-Math.abs(apertura)); // Siempre negativo
    }

    public void sumarInteres(double cantidad) {
        double interes = montoActual * 0.15;
        montoActual += interes;
    }
}