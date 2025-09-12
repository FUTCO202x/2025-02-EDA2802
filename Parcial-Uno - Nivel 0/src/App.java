import java.sql.SQLOutput;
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

        Scanner sc =new Scanner(System.in);
        int opcion;

        do{
            System.out.println("=================================MENU=============================================");
            System.out.println("1. Listar las cuentas de ahorro.");
            System.out.println("2. Listar todas las cuentas corriente.");
            System.out.println("3. Crear cuenta de ahorro.");
            System.out.println("4. Crear cuenta corriente.");
            System.out.println("5. Obtener la información de la cuenta por el numero de la cuenta.");
            System.out.println("6. Salir.");
            System.out.println("Elige una opcion:");
            opcion=sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1 :
                    service.listarCuentasAhorro();
                    break;



                case 2:
                    service.listarCuentasCorriente();
                    break;


                case 3 :


            }


        }
    }

}
