package domain;



public class Menu {

    public static void mostrarMenu(){
        
        System.out.println("-----MENU-----");
        System.out.println("1. Listar cuentas");
        System.out.println("2. Crear cuentas");
        System.out.println("3. Obtener información de cuenta por el numero de la cuenta");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
        
    }

    public void menuListar(){
        System.out.println("-----TIPO DE CUENTA-----");
        System.out.println("1. Listar cuenta de Ahorro");
        System.out.println("2. Listar cuenta Corriente");
        System.out.println("3. Regresar"); 
    }

    public void menuCrear(){
        System.out.println("-----TIPO DE CUENTA A CREAR-----");
        System.out.println("1. Crear cuenta de ahorro");
        System.out.println("2. Crear cuenta corriente");
        System.out.println("3. Regresar");
    }

    public void menuBuscar(){
        System.out.println("Su numero de cuenta es: ");
        System.out.println("1. Corriente");
        System.out.println("2. Ahorro");
        System.out.println("3. Regresar");
    }

}
