package demo;

import demo.predicates.FlushPredicate;
import demo.predicates.FullHousePredicate;
import demo.predicates.HighCardPredicate;
import demo.predicates.OnePairPredicate;
import demo.predicates.PatternPredicate;
import demo.predicates.QuadsPredicate;
import demo.predicates.RoyalFlushPredicate;
import demo.predicates.StraightFlushPredicate;
import demo.predicates.StraightPredicate;
import demo.predicates.ThreeOfAKindPredicate;
import demo.predicates.TwoPairsPredicate;

public class PatternDetector {

    private final PatternPredicate[] predicates = {
            new RoyalFlushPredicate(),
            new StraightFlushPredicate(),
            new QuadsPredicate(),
            new FullHousePredicate(),
            new FlushPredicate(),
            new StraightPredicate(),
            new ThreeOfAKindPredicate(),
            new TwoPairsPredicate(),
            new OnePairPredicate(),
            new HighCardPredicate()
    };

    public CardPattern detect(CardRequest request) {
        for (PatternPredicate predicate : predicates) {
            if (predicate.detect(request)) {
                return predicate.getPattern();
            }
        }
        return CardPattern.HIGH_CARD;
    }
}
