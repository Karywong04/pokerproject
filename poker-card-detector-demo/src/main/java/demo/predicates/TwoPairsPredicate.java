package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;


public class TwoPairsPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isTwoPair();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.TWO_PAIRS;
    }
}
