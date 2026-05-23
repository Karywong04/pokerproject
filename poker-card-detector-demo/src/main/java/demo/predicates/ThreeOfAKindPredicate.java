package demo.predicates;

import demo.CardPattern;
import demo.CardRequest;

public class ThreeOfAKindPredicate implements PatternPredicate {

    @Override
    public boolean detect(CardRequest request) {
        return request.isThreeOfAKind();
    }

    @Override
    public CardPattern getPattern() {
        return CardPattern.THREE_OF_A_KIND;
    }
}
