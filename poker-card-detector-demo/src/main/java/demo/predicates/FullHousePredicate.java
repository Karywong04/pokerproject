package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;

public class FullHousePredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isFullHouse();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.FULL_HOUSE;
    }
}
