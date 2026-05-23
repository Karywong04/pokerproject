package demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Deck {

    public static final int DEFAULT_DECK_SIZE = 52;

    private static final Comparator<Card> DEFAULT_CARD_ORDER = (o1, o2) -> {
        int suitCmp = Integer.compare(o2.getSuit().getValue(), o1.getSuit().getValue());
        if (suitCmp != 0) {
            return suitCmp;
        }
        if (o1.getRank() == Card.Rank.ACE && o2.getRank() != Card.Rank.ACE) {
            return -1;
        }
        if (o2.getRank() == Card.Rank.ACE && o1.getRank() != Card.Rank.ACE) {
            return 1;
        }
        return Integer.compare(o1.getRank().getValue(), o2.getRank().getValue());
    };

    private List<Card> cards;

    private Deck(List<Card> cards) {
        this.cards = cards;
    }


    public static Deck create() {
        List<Card> cards = new ArrayList<>(DEFAULT_DECK_SIZE);
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.Rank rank : Card.Rank.values()) {
                cards.add(Card.of(suit, rank));
            }
        }
        cards.sort(DEFAULT_CARD_ORDER);
        return new Deck(cards);
    }


    public void reset() {
        cards.sort(DEFAULT_CARD_ORDER);
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public void sort() {
        reset();
    }

    public Card deal() {
        return cards.isEmpty() ? null : cards.remove(cards.size() - 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Deck deck = (Deck) o;
        return Objects.equals(cards, deck.cards);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cards);
    }
}
