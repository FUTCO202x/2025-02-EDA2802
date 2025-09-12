package domain;

public class Ahorro extends Cuenta{
    private String fechaCreacion;

    public Ahorro() {
        super();
    }


    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual, String fechaCreacion) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public void mI(){
        super.mI();
        System.out.println("Fecha de creacion: " + fechaCreacion);
    }

    @Override
    public String toString(){
        return super.toString() +
                ", Fecha de creacion: " + fechaCreacion;
    }

    
}
