package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;

public class OnePairPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isOnePair();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.ONE_PAIR;
    }
}
