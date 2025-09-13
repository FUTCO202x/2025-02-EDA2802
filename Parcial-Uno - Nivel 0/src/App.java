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
        while (true){


            //Mostramos el menú con su opcion de entrada y capturamos los datos de entrada
            menu.mostrarMenu();
            Scanner scanner = new Scanner(System.in);
            opcion = scanner.nextInt();

            //Validamos los datos ingresados por el usuario basandonos en el menú
            if (opcion < 1 || opcion>4){
                System.out.println("Opción no valida, intente nuevamente");
            }

            //Si la opcion ingresada es valida, procesamos lo escogido por el usuario
            switch (opcion) {
                case 1:
                    while (true) {
                        menu.menuListar();
                        System.out.println("Selecciona una opción:");
                        opcion = scanner.nextInt();

                        //Mediante un for recorrelos la lista y las mostramos
                        if(opcion!=3 && opcion>0){
                            for (Cuenta cuenta: cuentas){
                                if(opcion==1 && cuenta instanceof Ahorro){
                                    System.out.println(cuenta);
                                }else if(opcion==2 && cuenta instanceof Corriente){
                                    System.out.println(cuenta);
                                } //validamos con instanceof el tipo de cuenta
                            }
                            
                        } else if (opcion==3){
                            break;
                        } else {
                            System.out.println("Opción no válida");
                        }
                    }
                    break;

                case 2:
                    while (true) {
                        menu.menuCrear();
                        System.out.println("Selecciona una opción:");
                        int  SubOpcion=scanner.nextInt();

                        if(SubOpcion!=3 && SubOpcion>0 && SubOpcion<4){
                            if (SubOpcion==1){
                                scanner.nextLine();
                                while (true) {
                                    
                                    System.out.println("Porfavor ingrese la siguiente información separada por espacios: número de cuenta, CC, Saldo de apertura de la cuenta y fecha de creación en formato (YYYY-MM-DD)");
                                    
                                    String DatosNueva_Cuenta= scanner.nextLine();
                                    String [] NuevaCuenta = DatosNueva_Cuenta.split(" ");

                                    if (NuevaCuenta.length ==4){

                                        String numeroCuenta = NuevaCuenta[0];
                                        long dniCliente = Long.parseLong(NuevaCuenta [1]);
                                        double saldoActual = Double.parseDouble(NuevaCuenta [2]);
                                        String fechaCreacion = NuevaCuenta [3];

                                        Ahorro CuentaAhorro1 = new Ahorro(numeroCuenta, dniCliente, saldoActual, fechaCreacion);

                                        serviceCuenta.crearCuenta(CuentaAhorro1);
                                        System.out.println("Cuenta de ahorro creada con exito");
                                        break;

                                    }else{
                                        System.out.println("Datos insuficientes para crear la cuenta o sobrepasaste el limite de los datos necesarios, porfavor revise");
                                    }
                                }
                            }else if (SubOpcion==2){
                                scanner.nextLine();
                                while (true) {

                                    System.out.println("Porfavor ingrese la siguiente información separada por espacios: número de cuenta, CC, Saldo de apertura de la cuenta y el impuesto a aplicar");

                                    String DatosNueva_Cuenta= scanner.nextLine();
                                    String[] NuevaCuenta = DatosNueva_Cuenta.split(" ");

                                    if (NuevaCuenta.length == 4 ){

                                        String numeroCuenta = NuevaCuenta[0];
                                        long dniCliente = Long.parseLong(NuevaCuenta [1]);
                                        double saldoActual = Double.parseDouble(NuevaCuenta [2]);
                                        double impuesto = Double.parseDouble(NuevaCuenta [3]);

                                        Corriente CuentaCorriente1 = new Corriente (numeroCuenta, dniCliente, saldoActual, impuesto);
                                        serviceCuenta.crearCuenta(CuentaCorriente1);

                                        System.out.println("Cuenta corriente creada con exito");
                                        break;

                                    }else{
                                        System.out.println("Datos insuficientes para crear la cuenta o sobrepasaste el limite de los datos necesarios, porfavor revise");
                                    }
                                }
                            }
                        } else if (SubOpcion==3){
                            break; 
                        } else{
                            System.out.println("Opción no valida");
                        }
                    }

                    break; 

                case 3: 

                    while (true){

                        menu.menuBuscar();
                        System.out.println("Selecciona una opción: ");
                        opcion = scanner.nextInt();
                        
                        if (opcion != 3 && opcion >0 && opcion <4){
                            scanner.nextLine();
                            System.out.println("porfavor ingrese el numero de cuenta a buscar o ingrese la palabra CANCELAR para regresar: ");
                            String buscarCuenta = scanner.nextLine();

                            //Validamos el ingreso de la palabra clave
                            if (buscarCuenta.equalsIgnoreCase("CANCELAR")){
                                break;
                            }

                            for (Cuenta cuenta: cuentas){
                                if(opcion==1 && cuenta instanceof Corriente && cuenta.getNumeroCuenta(). equals(buscarCuenta)){
                                    System.out.println(cuenta);
                                    break;

                                } else if (opcion==2 && cuenta instanceof Ahorro && cuenta.getNumeroCuenta().equals(buscarCuenta)){
                                    System.out.println(cuenta);
                                    break;
                                }
                            }
                        } else if (opcion==3){
                            break;
                        } else{
                            System.out.println("Opción no válida");
                        }
                    }
                    break;
                case 4:
                    System.out.println("Gracias por usar el programa");
                    System.exit(0);
                    break;
            }
        }
    }
}
