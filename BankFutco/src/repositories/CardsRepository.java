package repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Cards;

public class CardsRepository {
    private final List<Cards> storage = new ArrayList<>();

    public CardsRepository() {
        initData();
    }

    private void initData() {
        // Datos de ejemplo para tarjetas
        storage.add(new Cards("CARD001", "Credit", new BigDecimal("10000.00"), new BigDecimal("2500.00"), new BigDecimal("7500.00")));
        storage.add(new Cards("CARD002", "Debit", new BigDecimal("0.00"), new BigDecimal("0.00"), new BigDecimal("500.00")));
        storage.add(new Cards("CARD003", "Credit", new BigDecimal("5000.00"), new BigDecimal("1200.00"), new BigDecimal("3800.00")));
        storage.add(new Cards("CARD004", "Debit", new BigDecimal("0.00"), new BigDecimal("0.00"), new BigDecimal("150.75")));
        storage.add(new Cards("CARD005", "Credit", new BigDecimal("20000.00"), new BigDecimal("5000.00"), new BigDecimal("15000.00")));
    }

    public Cards save(Cards card) {
        if (card == null || card.getCardNumber() == null) {
            throw new IllegalArgumentException("Card o cardNumber no puede ser null");
        }
        storage.removeIf(c -> c.getCardNumber().equals(card.getCardNumber()));
        storage.add(card);
        return card;
    }

    public Optional<Cards> findById(String cardNumber) {
        if (cardNumber == null) return Optional.empty();
        return storage.stream().filter(c -> cardNumber.equals(c.getCardNumber())).findFirst();
    }

    public List<Cards> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteById(String cardNumber) {
        return findById(cardNumber).map(storage::remove).orElse(false);
    }

    public boolean existsById(String cardNumber) {
        return storage.stream().anyMatch(c -> cardNumber != null && cardNumber.equals(c.getCardNumber()));
    }
}