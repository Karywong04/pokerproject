package demo.predicates;

import demo.Card;
import demo.CardPattern;
import demo.CardRequest;
import demo.StraightChecker;

public class StraightPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        Card[] cards = request.getCards();
        if (!StraightChecker.isStraight(cards)) {
            return false;
        }
        return !request.isAllSameSuit();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.STRAIGHT;
    }
}
