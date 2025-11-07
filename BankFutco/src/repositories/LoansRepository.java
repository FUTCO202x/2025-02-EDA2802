package repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Loans;

public class LoansRepository {
    private final List<Loans> storage = new ArrayList<>();

    public LoansRepository() {
        initData();
    }

    private void initData() {
        // Datos de ejemplo para préstamos
        storage.add(new Loans(LocalDate.parse("2024-01-01"), "Home", new BigDecimal("150000.00"), new BigDecimal("20000.00"), new BigDecimal("130000.00")));
        storage.add(new Loans(LocalDate.parse("2024-06-15"), "Vehicle", new BigDecimal("30000.00"), new BigDecimal("5000.00"), new BigDecimal("25000.00")));
        storage.add(new Loans(LocalDate.parse("2025-02-01"), "Personal", new BigDecimal("5000.00"), new BigDecimal("1500.00"), new BigDecimal("3500.00")));
        storage.add(new Loans(LocalDate.parse("2023-09-10"), "Home", new BigDecimal("95000.00"), new BigDecimal("45000.00"), new BigDecimal("50000.00")));
        storage.add(new Loans(LocalDate.parse("2025-03-20"), "Personal", new BigDecimal("2000.00"), new BigDecimal("200.00"), new BigDecimal("1800.00")));
    }

    public Loans save(Loans loan) {
        if (loan == null || loan.getDate() == null) {
            throw new IllegalArgumentException("Loan o fecha no puede ser null");
        }
        storage.removeIf(l -> l.getDate().equals(loan.getDate()));
        storage.add(loan);
        return loan;
    }

    public Optional<Loans> findById(String id) {
        if (id == null) return Optional.empty();
        return storage.stream().filter(l -> id.equals(l.getDate().toString())).findFirst();
    }

    public List<Loans> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteById(String id) {
        return findById(id).map(storage::remove).orElse(false);
    }

    public boolean existsById(String id) {
        return storage.stream().anyMatch(l -> id != null && id.equals(l.getDate().toString()));
    }
}