package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;


public class HighCardPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isHighCardHand();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.HIGH_CARD;
    }
}
