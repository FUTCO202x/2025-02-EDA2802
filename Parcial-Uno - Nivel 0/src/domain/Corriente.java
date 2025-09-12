package domain;

public class Corriente extends Cuenta{

    //Atributos
    private double impuesto;

    //Constructor
    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.impuesto = impuesto;
    }
    
    //Constructor vacio
    public Corriente(String numeroCuenta, long dniCliente, double saldoActual) {
        super(" ", 0, 0);
    }


    //Getters y Setters
    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }


    //Metodo toString
    @Override
    public String toString() {
        return "Corriente [impuesto=" + impuesto + ", getImpuesto()=" + getImpuesto() + ", getClass()=" + getClass()
                + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }
}
