package HerenciaAplicada;

public class CuentaCorriente extends Cuenta {
    private double limite;

    public CuentaCorriente(double saldo, double limite) {
        super(saldo);
        this.limite = limite;
    }

    @Override
    public void retirar(double monto) {
        if (saldo + limite >= monto) {
            super.retirar(monto);
        } else {
            System.out.println("Límite excedido");
        }
    }
}