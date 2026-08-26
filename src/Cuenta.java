public class Cuenta {

    protected double montoActual;

    public Cuenta(double apertura) {
        this.montoActual = apertura;
    }

    public void depositar(double cantidad) {
        montoActual += cantidad;
    }

    public double getMontoActual() {
        return montoActual;
    }
}
