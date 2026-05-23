package demo.predicates;

import demo.Card;
import demo.CardPattern;
import demo.CardRequest;
import demo.StraightChecker;

public class FlushPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        Card[] cards = request.getCards();
        if (!request.isAllSameSuit()) {
            return false;
        }
        return !StraightChecker.isStraight(cards);
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.FLUSH;
    }
}
