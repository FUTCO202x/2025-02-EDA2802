
package domain;

public class Corriente extends Cuenta {
    private double impuesto;

    public Corriente() {}

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto) {
        super(numeroCuenta, dniCliente, saldoActual); // Llamamos al constructor de Cuenta
        this.impuesto = impuesto;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }
    
    @Override
    public String toString() {
        return "Cuenta Corriente [NumeroCuenta=" + getNumeroCuenta() + ", DNICliente=" + getDniCliente() + ", SaldoActual=" + getSaldoActual() + ", Impuesto=" + impuesto + "]";
    }
}