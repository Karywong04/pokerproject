package demo.predicates;

import demo.Card;
import demo.CardPattern;
import demo.CardRequest;

public interface PatternPredicate {
    boolean detect(CardRequest request);

    CardPattern getPattern();
}
