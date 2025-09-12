package service;

import java.util.List;

import domain.Cuenta;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas(); // Implementar
    Cuenta obtenernumeroCuenta(String numeroCuenta, long dniCliente, double saldoInicial, String fechaCreacion); // Implementar
    void crearCuenta(Cuenta cuenta,long dniCliente, double saldoInicial, double impuesto); // Implementar
    void retirarDinero(String numeroCuenta,double retiro); // NO Implementar
    void ingresarDinero(String numeroCuenta,double ingreso); // NO Implementar
}
