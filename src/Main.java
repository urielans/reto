//Nombre: Hayro Uriel Jimenez Alvares 
//Fecha: 31/01/2026
//Nombre del Asesor: Manuel Gerardo
//Nombre del Modulo: Programacion Orientada a Objetos

public class Main {
    
  public static void main(String[] args) {

        TarjetaCredito credito = new TarjetaCredito(1000);
        credito.sumarInteres(0);
        System.out.println("Deuda tarjeta crédito: " + credito.getMontoActual());

        TarjetaDebito debito = new TarjetaDebito(2000);
        debito.depositar(500);
        debito.retirar(300);
        System.out.println("Saldo tarjeta débito: " + debito.getMontoActual());

        CuentaAhorro ahorro = new CuentaAhorro(5000);
        ahorro.invertir(5000);
        System.out.println("Saldo cuenta ahorro: " + ahorro.getMontoActual());
    }  
    
}