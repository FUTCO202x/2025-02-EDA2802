import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

    }

    public class menu {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ServiceCuenta service = new ServiceCuenta();
            int opcion;
            do {
                System.out.println("********MENU******");
                System.out.println("1. LISTAR TODAS LAS CUENTAS ");
                System.out.println("2.LISTAR TODAS LAS CUENTAS CORRINETES");
                System.out.println("3. CREAR CUENTA DE AHORRO");
                System.out.println("4.crear cuenta corriente");
                System.out.println("obtener  informacion de la cuenta por numero de cuenta");
            }

        }

    
        
    }
}


