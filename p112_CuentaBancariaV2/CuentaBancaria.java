package p112_CuentaBancariaV2;

public abstract class CuentaBancaria {
    protected double saldo;

    public CuentaBancaria(double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad < 0) {
            throw new IllegalArgumentException("Saldo invalido");
        }
        saldo = cantidad;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposita(double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            throw new IllegalArgumentException("Deposito invalido");
        }
        double nuevoSaldo = saldo + cantidad;
        if (!Double.isFinite(nuevoSaldo)) {
            throw new ArithmeticException("El deposito excede el saldo maximo");
        }
        saldo = nuevoSaldo;
    }

    public abstract boolean retira(double cantidad);
}