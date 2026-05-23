package demo.predicates;

import demo.Card;
import demo.CardPattern;
import demo.CardRequest;
import demo.StraightChecker;

public class StraightFlushPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        Card[] cards = request.getCards();
        if (!request.isAllSameSuit()) {
            return false;
        }
        if (!StraightChecker.isStraight(cards)) {
            return false;
        }
        return !request.isRoyalRankSet();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.STRAIGHT_FLUSH;
    }
}
