package repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Balance;

public class BalanceRepository {
    private final List<Balance> storage = new ArrayList<>();

    public BalanceRepository() {
        initData();
    }

    private void initData() {
        // Datos de ejemplo (fechas únicas por registro)
        storage.add(new Balance(LocalDate.parse("2025-01-01"), "Saldo inicial", new BigDecimal("1000.00"), new BigDecimal("0.00"), new BigDecimal("1000.00")));
        storage.add(new Balance(LocalDate.parse("2025-01-15"), "Depósito nómina", new BigDecimal("1500.00"), new BigDecimal("0.00"), new BigDecimal("2500.00")));
        storage.add(new Balance(LocalDate.parse("2025-02-01"), "Pago servicio", new BigDecimal("0.00"), new BigDecimal("200.00"), new BigDecimal("2300.00")));
        storage.add(new Balance(LocalDate.parse("2025-02-10"), "Compra supermercado", new BigDecimal("0.00"), new BigDecimal("120.50"), new BigDecimal("2179.50")));
        storage.add(new Balance(LocalDate.parse("2025-03-01"), "Intereses", new BigDecimal("5.25"), new BigDecimal("0.00"), new BigDecimal("2184.75")));
    }

    public Balance save(Balance balance) {
        if (balance == null || balance.getDate() == null) {
            throw new IllegalArgumentException("Balance o fecha no puede ser null");
        }
        storage.removeIf(b -> b.getDate().equals(balance.getDate()));
        storage.add(balance);
        return balance;
    }

    public Optional<Balance> findById(String id) {
        if (id == null) return Optional.empty();
        return storage.stream().filter(b -> id.equals(b.getDate().toString())).findFirst();
    }

    public List<Balance> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteById(String id) {
        return findById(id).map(storage::remove).orElse(false);
    }

    public boolean existsById(String id) {
        return storage.stream().anyMatch(b -> id != null && id.equals(b.getDate().toString()));
    }
}