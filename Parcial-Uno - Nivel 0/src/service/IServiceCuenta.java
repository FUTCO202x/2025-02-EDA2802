package service;

import java.util.List;

import domain.Cuenta;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas(); // Implementar
    public String obtenernumeroCuenta(String numeroCuenta); // Implementar
    public void crearCuenta(Cuenta cuenta); // Implementar
    public void retirarDinero(String numeroCuenta,double retiro); // NO Implementar
    public void ingresarDinero(String numeroCuenta,double ingreso); // NO Implementar
}
 
