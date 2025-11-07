//import java.util.Optional;
import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import model.*;
import services.AccountService;
import services.BalanceService;
import services.CardsService;
import services.LoansService;

public class App {
    private static AccountService accountService = new AccountService();
    private static BalanceService balanceService = new BalanceService();
    private static CardsService cardsService = new CardsService();
    private static LoansService loansService = new LoansService();
    public static void main(String[] args) throws Exception {
        ////accountService.findAll().stream().forEach(a-> System.out.println(a));
        //accountService.findAll().stream().forEach(System.out::println);
        //Account account = new Account("ACC010", "Johanny Valencia", "johanny.valencia@example.com", "3000000001",
        //        "Savings", "Calle 20 de Turbaco-Bolivar");
        //accountService.save(account);
        //System.out.println("*".repeat(100));
        //accountService.findAll().stream().forEach(System.out::println);
        //System.out.println("*".repeat(100));
        ////accountService.findById("ACC009").ifPresentOrElse(
        ////        acc -> System.out.println("Encontrado: " + acc),
        ////        () -> System.out.println(" account number no encontrado."));
        //Optional<Account> a = accountService.findById("ACC009");
        //if(a==null){
        //    System.out.println(" account number no encontrado.");
        //}
        //else{
        //    System.out.println( "Encontrado: " + a);
        //}
        //accountService.deleteById("ACC010");
        //System.out.println("/".repeat(100));
        //accountService.findAll().stream().forEach(System.out::println);

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMainMenu();
                String option = sc.nextLine().trim();
                switch (option) {
                    case "1":
                        runCrudMenu(sc, "Cuenta");
                        break;
                    case "2":
                        runCrudMenu(sc, "Balance");
                        break;
                    case "3":
                        runCrudMenu(sc, "Préstamo");
                        break;
                    case "4":
                        runCrudMenu(sc, "Tarjeta");
                        break;
                    case "0":
                        running = false;
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
        }

    }

        private static void printMainMenu() {
        System.out.println("\n=== Menú Principal ===");
        System.out.println("1. Cuentas");
        System.out.println("2. Balances");
        System.out.println("3. Préstamos");
        System.out.println("4. Tarjetas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void printCrudMenu(String entityName) {
        System.out.println("\n=== Menú " + entityName + " ===");
        System.out.println("1. Crear " + entityName);
        System.out.println("2. Buscar " + entityName);
        System.out.println("3. Listar " + entityName + "s");
        System.out.println("4. Actualizar " + entityName);
        System.out.println("5. Eliminar " + entityName);
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
    }

    private static void runCrudMenu(Scanner sc, String entityName) {
        boolean back = false;
        while (!back) {
            try {
                printCrudMenu(entityName);
                String opt = sc.nextLine().trim();
                switch (opt) {
                    case "1":
                        createEntity(sc, entityName);
                        break;
                    case "2":
                        readEntity(sc, entityName);
                        break;
                    case "3":
                        listEntities(entityName);
                        break;
                    case "4":
                        updateEntity(sc, entityName);
                        break;
                    case "5":
                        deleteEntity(sc, entityName);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Por favor, intente de nuevo.");
            }
            if (!back) {
                System.out.println("\nPresione Enter para continuar...");
                sc.nextLine();
            }
        }
    }

    private static void createEntity(Scanner sc, String entityName) {
        switch (entityName) {
            case "Cuenta":
                System.out.println("[Cuentas] Crear nueva cuenta");
                System.out.print("Número de cuenta: ");
                String accountNumber = sc.nextLine().trim();
                System.out.print("Nombre: ");
                String name = sc.nextLine().trim();
                System.out.print("Email: ");
                String email = sc.nextLine().trim();
                System.out.print("Número móvil: ");
                String mobile = sc.nextLine().trim();
                System.out.print("Tipo de cuenta (Ahorros/Corriente): ");
                String type = sc.nextLine().trim();
                System.out.print("Dirección: ");
                String address = sc.nextLine().trim();
                
                Account account = new Account(accountNumber, name, email, mobile, type, address);
                accountService.save(account);
                System.out.println("Cuenta creada exitosamente.");
                break;

            case "Balance":
                System.out.println("[Balances] Crear nuevo balance");
                System.out.print("Fecha (YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(sc.nextLine().trim());
                System.out.print("Descripción: ");
                String description = sc.nextLine().trim();
                System.out.print("Entrada (cantidad): ");
                BigDecimal cashIn = new BigDecimal(sc.nextLine().trim());
                System.out.print("Salida (cantidad): ");
                BigDecimal cashOut = new BigDecimal(sc.nextLine().trim());
                System.out.print("Saldo de cierre: ");
                BigDecimal closing = new BigDecimal(sc.nextLine().trim());

                Balance balance = new Balance(date, description, cashIn, cashOut, closing);
                balanceService.save(balance);
                System.out.println("Balance creado exitosamente.");
                break;

            case "Tarjeta":
                System.out.println("[Tarjetas] Crear nueva tarjeta");
                System.out.print("Número de tarjeta: ");
                String cardNumber = sc.nextLine().trim();
                System.out.print("Tipo (Crédito/Débito): ");
                String cardType = sc.nextLine().trim();
                System.out.print("Límite total: ");
                BigDecimal limit = new BigDecimal(sc.nextLine().trim());
                System.out.print("Monto usado: ");
                BigDecimal used = new BigDecimal(sc.nextLine().trim());
                System.out.print("Disponible: ");
                BigDecimal available = new BigDecimal(sc.nextLine().trim());

                Cards card = new Cards(cardNumber, cardType, limit, used, available);
                cardsService.save(card);
                System.out.println("Tarjeta creada exitosamente.");
                break;

            case "Préstamo":
                System.out.println("[Préstamos] Crear nuevo préstamo");
                System.out.print("Fecha (YYYY-MM-DD): ");
                LocalDate loanDate = LocalDate.parse(sc.nextLine().trim());
                System.out.print("Tipo (Hogar/Vehiculo/Personal): ");
                String loanType = sc.nextLine().trim();
                System.out.print("Monto total del préstamo: ");
                BigDecimal total = new BigDecimal(sc.nextLine().trim());
                System.out.print("Monto pagado: ");
                BigDecimal paid = new BigDecimal(sc.nextLine().trim());
                System.out.print("Monto pendiente: ");
                BigDecimal outstanding = new BigDecimal(sc.nextLine().trim());

                Loans loan = new Loans(loanDate, loanType, total, paid, outstanding);
                loansService.save(loan);
                System.out.println("Préstamo creado exitosamente.");
                break;
        }
    }

    private static void readEntity(Scanner sc, String entityName) {
        System.out.print("[" + entityName + "] Leer por id - ingrese id: ");
        String id = sc.nextLine().trim();
        
        switch (entityName) {
            case "Cuenta":
                accountService.findById(id).ifPresentOrElse(
                    acc -> System.out.println("Encontrado: " + acc),
                    () -> System.out.println("Cuenta con id=" + id + " no encontrada.")
                );
                break;
            case "Balance":
                balanceService.findById(id).ifPresentOrElse(
                    bal -> System.out.println("Encontrado: " + bal),
                    () -> System.out.println("Balance con id=" + id + " no encontrado.")
                );
                break;
            case "Tarjeta":
                cardsService.findById(id).ifPresentOrElse(
                    card -> System.out.println("Encontrado: " + card),
                    () -> System.out.println("Tarjeta con id=" + id + " no encontrada.")
                );
                break;
            case "Préstamo":
                loansService.findById(id).ifPresentOrElse(
                    loan -> System.out.println("Encontrado: " + loan),
                    () -> System.out.println("Préstamo con id=" + id + " no encontrado.")
                );
                break;
        }
    }

    private static void listEntities(String entityName) {
        System.out.println("[" + entityName + "] Listando todos los registros:");
        switch (entityName) {
            case "Cuenta":
                accountService.findAll().stream().forEach(a -> System.out.println(a));
                break;
            case "Balance":
                balanceService.findAll().stream().forEach(b -> System.out.println(b));
                break;
            case "Tarjeta":
                cardsService.findAll().stream().forEach(c -> System.out.println(c));
                break;
            case "Préstamo":
                loansService.findAll().stream().forEach(l -> System.out.println(l));
                break;
        }
    }

    private static void updateEntity(Scanner sc, String entityName) {
        System.out.print("[" + entityName + "] Actualizar - ingrese id: ");
        String id = sc.nextLine().trim();
        
        switch (entityName) {
            case "Cuenta":
                accountService.findById(id).ifPresentOrElse(
                    account -> {
                        System.out.println("Datos actuales: " + account);
                        System.out.println("Ingrese los nuevos datos:");
                        System.out.print("Nombre (actual: " + account.getName() + "): ");
                        String name = sc.nextLine().trim();
                        System.out.print("Email (actual: " + account.getEmail() + "): ");
                        String email = sc.nextLine().trim();
                        System.out.print("Número móvil (actual: " + account.getMobileNumber() + "): ");
                        String mobile = sc.nextLine().trim();
                        System.out.print("Tipo de cuenta (actual: " + account.getAccountType() + "): ");
                        String type = sc.nextLine().trim();
                        System.out.print("Dirección (actual: " + account.getAddress() + "): ");
                        String address = sc.nextLine().trim();
                        
                        Account updatedAccount = new Account(id, name, email, mobile, type, address);
                        accountService.save(updatedAccount);
                        System.out.println("Cuenta actualizada exitosamente.");
                    },
                    () -> System.out.println("Cuenta con id=" + id + " no encontrada.")
                );
                break;
            case "Balance":
                balanceService.findById(id).ifPresentOrElse(
                    balance -> {
                        System.out.println("Datos actuales: " + balance);
                        System.out.println("Ingrese los nuevos datos:");
                        System.out.print("Fecha (actual: " + balance.getDate() + "): ");
                        LocalDate date = LocalDate.parse(sc.nextLine().trim());
                        System.out.print("Descripción (actual: " + balance.getDescription() + "): ");
                        String description = sc.nextLine().trim();
                        System.out.print("Entrada (actual: " + balance.getCashIn() + "): ");
                        BigDecimal cashIn = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Salida (actual: " + balance.getCashOut() + "): ");
                        BigDecimal cashOut = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Saldo de cierre (actual: " + balance.getClosingBalance() + "): ");
                        BigDecimal closing = new BigDecimal(sc.nextLine().trim());

                        Balance updatedBalance = new Balance(date, description, cashIn, cashOut, closing);
                        balanceService.save(updatedBalance);
                        System.out.println("Balance actualizado exitosamente.");
                    },
                    () -> System.out.println("Balance con id=" + id + " no encontrado.")
                );
                break;
            case "Tarjeta":
                cardsService.findById(id).ifPresentOrElse(
                    card -> {
                        System.out.println("Datos actuales: " + card);
                        System.out.println("Ingrese los nuevos datos:");
                        System.out.print("Tipo (actual: " + card.getType() + "): ");
                        String cardType = sc.nextLine().trim();
                        System.out.print("Límite total (actual: " + card.getLimit() + "): ");
                        BigDecimal limit = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Monto usado (actual: " + card.getUsed() + "): ");
                        BigDecimal used = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Disponible (actual: " + card.getAvailable() + "): ");
                        BigDecimal available = new BigDecimal(sc.nextLine().trim());

                        Cards updatedCard = new Cards(id, cardType, limit, used, available);
                        cardsService.save(updatedCard);
                        System.out.println("Tarjeta actualizada exitosamente.");
                    },
                    () -> System.out.println("Tarjeta con id=" + id + " no encontrada.")
                );
                break;
            case "Préstamo":
                loansService.findById(id).ifPresentOrElse(
                    loan -> {
                        System.out.println("Datos actuales: " + loan);
                        System.out.println("Ingrese los nuevos datos:");
                        System.out.print("Fecha (actual: " + loan.getDate() + "): ");
                        LocalDate loanDate = LocalDate.parse(sc.nextLine().trim());
                        System.out.print("Tipo (actual: " + loan.getType() + "): ");
                        String loanType = sc.nextLine().trim();
                        System.out.print("Monto total (actual: " + loan.getTotal() + "): ");
                        BigDecimal total = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Monto pagado (actual: " + loan.getPaid() + "): ");
                        BigDecimal paid = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Monto pendiente (actual: " + loan.getOutstanding() + "): ");
                        BigDecimal outstanding = new BigDecimal(sc.nextLine().trim());

                        Loans updatedLoan = new Loans(loanDate, loanType, total, paid, outstanding);
                        loansService.save(updatedLoan);
                        System.out.println("Préstamo actualizado exitosamente.");
                    },
                    () -> System.out.println("Préstamo con id=" + id + " no encontrado.")
                );
                break;
        }
    }

    private static void deleteEntity(Scanner sc, String entityName) {
        System.out.print("[" + entityName + "] Eliminar - ingrese id: ");
        String id = sc.nextLine().trim();
        
        boolean deleted = false;
        switch (entityName) {
            case "Cuenta":
                deleted = accountService.deleteById(id);
                break;
            case "Balance":
                deleted = balanceService.deleteById(id);
                break;
            case "Tarjeta":
                deleted = cardsService.deleteById(id);
                break;
            case "Préstamo":
                deleted = loansService.deleteById(id);
                break;
        }
        
        if (deleted) {
            System.out.println(entityName + " eliminado exitosamente.");
        } else {
            System.out.println(entityName + " con id=" + id + " no encontrado.");
        }
    }


}
