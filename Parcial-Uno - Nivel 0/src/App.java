import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import domain.Menu;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {

        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

        //Creamos el objeto Menú
        Menu menu= new Menu();
        int opcion= 0;

        //Ponemos a funcionar el Menú
        while (opcion == 0){

            //Mostramos el menú con su opcion de entrada
            menu.mostrarMenu();
            Scanner scanner = new Scanner(System.in);
            opcion = scanner.nextInt();

            //La opcion 1 despliega un segundo menú
            if (opcion==1){
                //Mostramos el menú2
                menu.menuListar();
                System.out.println("Selecciona una opción:");
                opcion=scanner.nextInt();
                if (opcion==1){
                    //Realizamos un for que recorra el vector cuentas de tipo Cuenta e imprima solo las cuentas de ahorro mediante instanceof
                    for (Cuenta cuenta: cuentas){
                        if (cuenta instanceof Ahorro){
                            System.out.println(cuenta);
                        }
                    }
                }
                if (opcion==2){
                    //Realizamos un for que recorra el vector cuentas de tipo Cuenta e imprima solo las cuentas corrientes mediante instanceof
                    for (Cuenta cuenta: cuentas){
                        if (cuenta instanceof Corriente){
                            System.out.println(cuenta);
                        }
                    }
                }
                if (opcion==3){
                    break; //Hacer que funcione el regresar al menú principal
                }
            }
            
            //La opcion 2 despliega otro menú
            if (opcion==2){

                //Mostramos el menú2
                menu.menuCrear();
                System.out.println("Selecciona una opción:");
                opcion=scanner.nextInt();

                if (opcion==1){
                    //Crear una cuenta de ahorro pidiendo datos por consola
                    System.out.println("Ingrese el número de cuenta:");
                    String numeroCuenta= scanner.next();
                    System.out.println("Ingrese el DNI del cliente:");
                    long dniCliente= scanner.nextLong();
                    System.out.println("Ingrese el saldo de apertura:");
                    double saldoActual= scanner.nextDouble();
                    System.out.println("Ingrese la fecha de creación (YYYY-MM-DD):");  
                    String fechaCreacion= scanner.next();
                    Ahorro ahorro1= new Ahorro(numeroCuenta, dniCliente, saldoActual, fechaCreacion);
                    serviceCuenta.crearCuenta(ahorro1);
                    System.out.println("Cuenta de ahorro creada exitosamente.");
                    
                }
            }

            if (opcion == 4){
                System.out.println("Cerrando el programa...");
                break;
            }
        
        }
    }
}
