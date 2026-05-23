package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;

public class QuadsPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isQuads();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.QUADS;
    }
}
