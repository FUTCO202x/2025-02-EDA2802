import java.util.List;
import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    /**
     * @param args
     * @throws Exception
     */
   public static void main(String[] args) throws Exception {
    ServiceCuenta serviceCuenta = new ServiceCuenta();
    Scanner scanner = new Scanner(System.in);

    List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();  

    int opcion = 0;

    do {
        System.out.println("menu");
        System.out.println("1. Crear cuenta");
        System.out.println("2. Listar cuentas");
        System.out.println("3. crear cuenta ahorro");
        System.out.println("4. Crear cuenta corriente");
        System.out.println("5. Buscar cuenta porId");
        System.out.println("6. Salir ");
        System.out.print("Ingrese una o ");

        opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Crear cuent");
              
                break;

            case 2:
                System.out.println("Listar cuentas:");
                for (Cuenta c : cuentas) {
                    System.out.println(c);
                }
                break;

            case 3:
                System.out.println("Mostrar cuentas de ahorro:");
                for (Cuenta c : cuentas) {
                    if (c instanceof Ahorro) {
                        System.out.println(c.getNumeroCuenta());
                    }
                }
                break;

            case 4:
                System.out.println("Crear cuenta corriente");
               
                break;

            case 5:
            break;
        

            case 6:
                System.out.println("");
                break;

            default:
                System.out.println("");
        }

    } while (opcion != 6);

    scanner.close();
   }
   

   }
