import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import java.util.List;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            boolean salir = false;
            while (!salir) {
                System.out.println("\nMenú de opciones:");
                System.out.println("a. Listar todas las cuentas Ahorro");
                System.out.println("b. Listar todas las cuentas Corriente");
                System.out.println("c. Crear cuenta de Ahorro");
                System.out.println("d. Crear cuenta Corriente");
                System.out.println("e. Obtener la información de la cuenta por el número de la cuenta");
                System.out.println("f. Salir");
                System.out.print("Seleccione una opción: ");
                String opcion = scanner.nextLine();
                
                switch (opcion.toLowerCase()) {
                    case "a" -> {
                        System.out.println("\nCuentas de Ahorro:");
                        for (Cuenta c : cuentas) {
                            if (c instanceof Ahorro) {
                                c.mI();
                                System.out.println();
                            }
                        }
                    }
                    case "b" -> {
                        System.out.println("\nCuentas Corriente:");
                        for (Cuenta c : cuentas) {
                            if (c instanceof Corriente) {
                                c.mI();
                                System.out.println();
                            }
                        }
                    }
                    case "c" -> {
                        System.out.print("Ingrese número de cuenta: ");
                        String numAhorro = scanner.nextLine();
                        System.out.print("Ingrese DNI del cliente: ");
                        long dniAhorro = Long.parseLong(scanner.nextLine());
                        System.out.print("Ingrese saldo inicial: ");
                        double saldoAhorro = Double.parseDouble(scanner.nextLine());
                        System.out.print("Ingrese fecha de vencimiento (YYYY-MM-DD): ");
                        String fechaVenc = scanner.nextLine();
                        serviceCuenta.crearCuenta(new Ahorro(numAhorro, dniAhorro, saldoAhorro, fechaVenc));
                        System.out.println("Cuenta de Ahorro creada exitosamente.");
                    }
                    case "d" -> {
                        System.out.print("Ingrese número de cuenta: ");
                        String numCorr = scanner.nextLine();
                        System.out.print("Ingrese DNI del cliente: ");
                        long dniCorr = Long.parseLong(scanner.nextLine());
                        System.out.print("Ingrese saldo inicial: ");
                        double saldoCorr = Double.parseDouble(scanner.nextLine());
                        System.out.print("Ingrese impuesto: ");
                        double impuesto = Double.parseDouble(scanner.nextLine());
                        serviceCuenta.crearCuenta(new Corriente(numCorr, dniCorr, saldoCorr, impuesto));
                        System.out.println("Cuenta Corriente creada exitosamente.");
                    }
                    case "e" -> {
                        System.out.print("Ingrese el número de cuenta: ");
                        String numBuscar = scanner.nextLine();
                        Cuenta cuenta = serviceCuenta.obtenernumeroCuenta(numBuscar);
                        if (cuenta != null) {
                            cuenta.mI();
                        } else {
                            System.out.println("Cuenta no encontrada.");
                        }
                    }
                    case "f" -> salir = true;
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
        }
    }
}

