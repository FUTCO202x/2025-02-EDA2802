package domain;

public class Ahorro extends Cuenta{
    
    //Atributos
    private String fechaCreacion;

    //Constructor
    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual, String fechaCreacion) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = fechaCreacion;
    }

    //Constructor vacio
    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual) {
        super(" ", 0, 0);
    }

    
    //Getters y setters
    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    
    //Metodo toString
    @Override
    public String toString() {
        return "Ahorro [fechaCreacion=" + fechaCreacion + ", getFechaCreacion()=" + getFechaCreacion() + ", getClass()="
                + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }
    
}
