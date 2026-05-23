package demo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class StraightChecker {

    private static final Set<Card.Rank> SMALLEST_STRAIGHT = new HashSet<>(
            Arrays.asList(
                    Card.Rank.ACE,
                    Card.Rank.TWO,
                    Card.Rank.THREE,
                    Card.Rank.FOUR,
                    Card.Rank.FIVE
            )
    );

    private StraightChecker() {
    }

    public static boolean isStraight(Card[] cards) {
        if (cards.length < 5) {
            return false;
        }

        Set<Card.Rank> cardRanks = new HashSet<>();
        for (Card card : cards) {
            cardRanks.add(card.getRank());
        }

        if (cardRanks.size() < 5) {
            return false;
        }

        if (cardRanks.containsAll(SMALLEST_STRAIGHT)) {
            return true;
        }

        Card.Rank[] ranks = cardRanks.toArray(new Card.Rank[0]);
        Arrays.sort(ranks);

        for (int i = 1; i < ranks.length; i++) {
            if (ranks[i].getValue() - ranks[i - 1].getValue() != 1) {
                return false;
            }
        }
        return true;
    }
}
