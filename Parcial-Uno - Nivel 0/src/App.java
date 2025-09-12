import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMENU");
            System.out.println("1. Listar todas las cuentas ahorro");
            System.out.println("2. Listar todas las cuentas corriente");
            System.out.println("3. Crear una cuenta de ahorro");
            System.out.println("4. Crear una cuenta de corriente");
            System.out.println("5. Obtener información de la cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("\nCuentas de ahorro:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro) {
                            System.out.println(cuenta);
                        }
                    }
                    break;
                case 2:
                    System.out.println("\nCuentas de corriente:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente) {
                            System.out.println(cuenta);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Ingrese el número de cuenta: ");
                    String numeroCuentaAhorro = scanner.nextLine();
                    System.out.print("Ingrese el DNI del cliente: ");
                    long dniAhorro = scanner.nextLong();
                    System.out.print("Ingrese el saldo actual: ");
                    double saldoAhorro = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Ingrese la fecha de creación (YYYY-MM-DD): ");
                    String fechaCreacion = scanner.nextLine();
                    Ahorro nuevoAhorro = new Ahorro(numeroCuentaAhorro, dniAhorro, saldoAhorro, fechaCreacion);
                    serviceCuenta.crearCuenta(nuevoAhorro);
                    System.out.println("Cuenta de ahorro creada exitosamente.");
                    break;
                case 4:
                    System.out.print("Ingrese el número de cuenta: ");
                    String numeroCuentaCorriente = scanner.nextLine();
                    System.out.print("Ingrese el DNI del cliente: ");
                    long dniCorriente = scanner.nextLong();
                    System.out.print("Ingrese el saldo actual: ");
                    double saldoCorriente = scanner.nextDouble();
                    System.out.print("Ingrese el impuesto: ");
                    double impuesto = scanner.nextDouble();
                    scanner.nextLine();
                    Corriente nuevaCorriente = new Corriente(numeroCuentaCorriente, dniCorriente, saldoCorriente, impuesto);
                    serviceCuenta.crearCuenta(nuevaCorriente);
                    System.out.println("Cuenta de corriente creada exitosamente.");
                    break;
                case 5:
                    System.out.print("Ingrese el número de cuenta a buscar: ");
                    String buscarNumero = scanner.nextLine();
                    Cuenta cuentaEncontrada = serviceCuenta.obtenernumeroCuenta(buscarNumero);
                    if (cuentaEncontrada != null) {
                        System.out.println("Información de la cuenta:");
                        System.out.println(cuentaEncontrada);
                    } else {
                        System.out.println("No se encontró la cuenta.");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}


