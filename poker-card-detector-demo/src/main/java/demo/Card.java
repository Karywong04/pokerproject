package demo;

import java.util.Objects;

public class Card {
        private final Suit suit;
        private final Rank rank;

        public Card(Suit suit, Rank rank){
            this.suit = suit;
            this.rank = rank;
        }

        public static Card of(Suit suit, Rank rank) {
            return new Card(suit, rank);
        }

        public Suit getSuit(){
            return suit;
        }

        public Rank getRank(){
            return rank;
        }

        @Override
        public String toString(){
            return this.rank + "of" + this.suit;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Card card = (Card) o;
            return suit == card.suit && rank == card.rank;
        }

        @Override
        public int hashCode() {
            return Objects.hash(suit, rank);
        }

    public enum Rank {
        TWO(2), THREE(3), FOUR(4), FIVE(5),
        SIX(6), SEVEN(7), EIGHT(8), NINE(9),
        TEN(10), JACK(11), QUEEN(12), KING(13), ACE(14);

        private final int value;

        Rank(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    public enum Suit {
        DIAMONDS(1), CLUBS(2), HEARTS(3), SPADES(4);

        private final int value;

        Suit(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }
}