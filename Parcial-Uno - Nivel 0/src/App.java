import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta(); 
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();  
        Scanner scanner = new Scanner(System.in);  
        int opcion;

        while (true) {
            // Menú de opciones
            System.out.println("\nMenú:");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener la información de la cuenta por el número de cuenta");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();  

            switch (opcion) {
                case 1:
      
                    System.out.println("Cuentas Ahorro:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro) {
                            System.out.println(cuenta);
                        }
                    }
                    break;

                case 2:
          
                    System.out.println("Cuentas Corriente:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente) {
                            System.out.println(cuenta);
                        }
                    }
                    break;

                case 3:
                 
                    System.out.print("Número de cuenta: ");
                    String numCuentaAhorro = scanner.nextLine();
                    System.out.print("DNI del cliente: ");
                    long dniAhorro = scanner.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoAhorro = scanner.nextDouble();
                    scanner.nextLine(); 
                    System.out.print("Fecha de creación (YYYY-MM-DD): ");
                    String fechaCreacionAhorro = scanner.nextLine();
                    Ahorro cuentaAhorro = new Ahorro(numCuentaAhorro, dniAhorro, saldoAhorro, fechaCreacionAhorro);
                    cuentas.add(cuentaAhorro); 
                    break;

                case 4:
                   
                    System.out.print("Número de cuenta: ");
                    String numCuentaCorriente = scanner.nextLine();
                    System.out.print("DNI del cliente: ");
                    long dniCorriente = scanner.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoCorriente = scanner.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = scanner.nextDouble();
                    Corriente cuentaCorriente = new Corriente(numCuentaCorriente, dniCorriente, saldoCorriente, impuesto);
                    cuentas.add(cuentaCorriente);
                    break;

                case 5:
                   
                    System.out.print("Número de cuenta: ");
                    String numCuentaBuscar = scanner.nextLine();
                    Cuenta cuentaEncontrada = null;
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta.getNumeroCuenta().equals(numCuentaBuscar)) {
                            cuentaEncontrada = cuenta;
                            break;
                        }
                    }
                    if (cuentaEncontrada != null) {
                        System.out.println("Información de la cuenta: " + cuentaEncontrada);
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;

                case 6:
                    System.out.println("¡Hasta luego!");
                    return;  // Terminar el programa

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}

