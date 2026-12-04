package p112_CuentaBancariaV2;

public class CuentaDeCheques extends CuentaBancaria {
    private final double limiteSobregiro;

    public CuentaDeCheques(double cantidad, double limite) {
        super(cantidad);
        if (!Double.isFinite(limite) || limite < 0) {
            throw new IllegalArgumentException("Limite de sobregiro invalido");
        }
        limiteSobregiro = limite;
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public double getDisponible() {
        return saldo + limiteSobregiro;
    }

    @Override
    public boolean retira(double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad <= 0
                || cantidad > getDisponible()) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }
}