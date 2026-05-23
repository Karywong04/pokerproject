package demo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CardRequest {

    private static final Set<Card.Rank> ROYAL_RANKS = Set.of(
            Card.Rank.TEN,
            Card.Rank.JACK,
            Card.Rank.QUEEN,
            Card.Rank.KING,
            Card.Rank.ACE
    );

    private final Card[] cards;
    private final Map<Card.Rank, Integer> rankCount;

    public CardRequest(Card[] cards) {
        this.cards = cards;
        this.rankCount = createRankCount(cards);
    }

    private Map<Card.Rank, Integer> createRankCount(Card[] cards) {
        Map<Card.Rank, Integer> histogram = new HashMap<>();

        for (Card card : cards) {
            Card.Rank rank = card.getRank();
            if (histogram.containsKey(rank)) {
                int existingCount = histogram.get(rank);
                histogram.put(rank, existingCount + 1);
            } else {
                histogram.put(rank, 1);
            }
        }

        return histogram;
    }

    public Card[] getCards() {
        return cards;
    }

    public boolean isFiveCards() {
        return cards != null && cards.length == 5;
    }

    public boolean isAllSameSuit() {
        if (!isFiveCards()) {
            return false;
        }
        Card.Suit suit = cards[0].getSuit();
        for (int i = 1; i < cards.length; i++) {
            if (cards[i].getSuit() != suit) {
                return false;
            }
        }
        return true;
    }

    public boolean isRoyalRankSet() {
        if (!isFiveCards()) {
            return false;
        }
        Set<Card.Rank> ranks = new HashSet<>();
        for (Card card : cards) {
            ranks.add(card.getRank());
        }
        return ranks.equals(ROYAL_RANKS);
    }

    public boolean isQuads() {
        return rankCount.size() == 2
                && rankCount.containsValue(4)
                && rankCount.containsValue(1);
    }

    public boolean isFullHouse() {
        return rankCount.size() == 2
                && rankCount.containsValue(3)
                && rankCount.containsValue(2);
    }

    public boolean isThreeOfAKind() {
        int triples = 0;
        for (int count : rankCount.values()) {
            if (count == 3) {
                triples++;
            } else if (count != 1) {
                return false;
            }
        }
        return triples == 1 && rankCount.size() == 3;
    }

    public boolean isTwoPair() {
        int pairs = 0;
        for (int count : rankCount.values()) {
            if (count == 2) {
                pairs++;
            } else if (count != 1) {
                return false;
            }
        }
        return pairs == 2;
    }

    public boolean isOnePair() {
        int pairs = 0;
        for (int count : rankCount.values()) {
            if (count == 2) {
                pairs++;
            } else if (count != 1) {
                return false;
            }
        }
        return pairs == 1 && rankCount.size() == 4;
    }

    public boolean isHighCardHand() {
        if (rankCount.size() != 5) {
            return false;
        }
        for (int count : rankCount.values()) {
            if (count != 1) {
                return false;
            }
        }
        return true;
    }
}
