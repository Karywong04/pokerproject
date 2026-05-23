package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;


public class RoyalFlushPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isAllSameSuit() && request.isRoyalRankSet();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.ROYAL_FLUSH;
    }
}
