import java.util.List;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();
        int Opciones= 0;
        do {
            System.out.println("Menu de opciones");
            System.out.println("1. Mostrar todas las cuentas");
            System.out.println("2. Buscar cuenta por numero de cuenta");
            System.out.println("3. Crear nueva cuenta");
            System.out.println("4. Retirar dinero");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            Opciones = new java.util.Scanner(System.in).nextInt();

            switch (Opciones) {
                case 1:
                    System.out.println("Todas las cuentas:");
                    for (Cuenta cuenta : cuentas) {
                        System.out.println(cuenta);
                    }
                    break;
                case 2:
                    System.out.print("Ingrese el numero de cuenta a buscar: ");
                    String numeroCuenta = new java.util.Scanner(System.in).nextLine();
                    try {
                        Cuenta cuentaBuscada = serviceCuenta.obtenernumeroCuenta(numeroCuenta);
                        System.out.println("Cuenta encontrada: " + cuentaBuscada);
                    } catch (UnsupportedOperationException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Crear nueva cuenta:");
                
                    Cuenta nuevaCuenta = new Ahorro("1021", 143, 5000.00, "2025-06-01");
                    try {
                        serviceCuenta.crearCuenta(nuevaCuenta);
                        System.out.println("Cuenta creada: " + nuevaCuenta);
                    } catch (UnsupportedOperationException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Ingrese el numero de cuenta para retirar dinero: ");
                    String numCuentaRetiro = new java.util.Scanner(System.in).nextLine();
                    System.out.print("Ingrese la cantidad a retirar: ");
                    double montoRetiro = new java.util.Scanner(System.in).nextDouble();
                    try {
                        serviceCuenta.retirarDinero(numCuentaRetiro, montoRetiro);
                        System.out.println("Retiro realizado.");
                    } catch (UnsupportedOperationException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opcion no valida, intente de nuevo.");
            
            }
        } while (Opciones != 5);
    }
}
