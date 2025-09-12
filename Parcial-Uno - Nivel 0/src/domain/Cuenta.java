package domain;

public class Cuenta {
    private String numeroCuenta;
    private long dniCliente;
    private double saldoActual;

    public Cuenta(String numeroCuenta, long dniCliente, double saldoActual) {
        this.numeroCuenta = numeroCuenta;
        this.dniCliente = dniCliente;
        this.saldoActual = saldoActual;
    
    }  

    public long getDniCliente() {
        return dniCliente;
    }
public String getNumeroCuenta() {
    return numeroCuenta;
}
public double getSaldoActual() {
    return saldoActual;
}
public void setDniCliente(long dniCliente) {
    this.dniCliente = dniCliente;
}
public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
}
public void setSaldoActual(double saldoActual) {
    this.saldoActual = saldoActual;
}
}
