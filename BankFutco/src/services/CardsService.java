package services;

import java.util.List;
import java.util.Optional;

import model.Cards;
import repositories.CardsRepository;

public class CardsService implements ICardsService {
    private final CardsRepository cardsRepository;

    public CardsService() {
        this(new CardsRepository());
    }

    public CardsService(CardsRepository cardsRepository) {
        this.cardsRepository = cardsRepository;
    }

    @Override
    public Cards save(Cards card) {
        return cardsRepository.save(card);
    }

    @Override
    public Optional<Cards> findById(String cardNumber) {
        return cardsRepository.findById(cardNumber);
    }

    @Override
    public List<Cards> findAll() {
        return cardsRepository.findAll();
    }

    @Override
    public boolean deleteById(String cardNumber) {
        return cardsRepository.deleteById(cardNumber);
    }
}