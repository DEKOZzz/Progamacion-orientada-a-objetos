package p112_CuentaBancariaV2;

public class CuentaDeAhorro extends CuentaBancaria {
    private final double tasaInteres;

    public CuentaDeAhorro(double cantidad, double tasa) {
        super(cantidad);
        if (!Double.isFinite(tasa) || tasa < 0 || tasa > 1) {
            throw new IllegalArgumentException("Tasa fuera de rango (0 - 1)");
        }
        tasaInteres = tasa;
    }

    public double getTasa() {
        return tasaInteres;
    }

    public void calcularInteres() {
        double nuevoSaldo = saldo + saldo * tasaInteres;
        if (!Double.isFinite(nuevoSaldo)) {
            throw new ArithmeticException("El interes excede el saldo maximo");
        }
        saldo = nuevoSaldo;
    }

    @Override
    public boolean retira(double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }
}