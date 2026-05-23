package demo;

public final class SampleHands {

    private SampleHands() {
    }

    public static Card[] cardsFor(CardPattern pattern) {
        return switch (pattern) {
            case ROYAL_FLUSH -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.TEN),
                    Card.of(Card.Suit.SPADES, Card.Rank.JACK),
                    Card.of(Card.Suit.SPADES, Card.Rank.QUEEN),
                    Card.of(Card.Suit.SPADES, Card.Rank.KING),
                    Card.of(Card.Suit.SPADES, Card.Rank.ACE)
            };
            case STRAIGHT_FLUSH -> new Card[]{
                    Card.of(Card.Suit.CLUBS, Card.Rank.TWO),
                    Card.of(Card.Suit.CLUBS, Card.Rank.THREE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.FOUR),
                    Card.of(Card.Suit.CLUBS, Card.Rank.FIVE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.SIX)
            };
            case QUADS -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.ACE),
                    Card.of(Card.Suit.HEARTS, Card.Rank.ACE),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.ACE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.ACE),
                    Card.of(Card.Suit.SPADES, Card.Rank.KING)
            };
            case FULL_HOUSE -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.KING),
                    Card.of(Card.Suit.HEARTS, Card.Rank.KING),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.KING),
                    Card.of(Card.Suit.CLUBS, Card.Rank.SEVEN),
                    Card.of(Card.Suit.SPADES, Card.Rank.SEVEN)
            };
            case FLUSH -> new Card[]{
                    Card.of(Card.Suit.HEARTS, Card.Rank.TWO),
                    Card.of(Card.Suit.HEARTS, Card.Rank.FIVE),
                    Card.of(Card.Suit.HEARTS, Card.Rank.EIGHT),
                    Card.of(Card.Suit.HEARTS, Card.Rank.JACK),
                    Card.of(Card.Suit.HEARTS, Card.Rank.ACE)
            };
            case STRAIGHT -> new Card[]{
                    Card.of(Card.Suit.HEARTS, Card.Rank.FOUR),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.FIVE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.SIX),
                    Card.of(Card.Suit.SPADES, Card.Rank.SEVEN),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.EIGHT)
            };
            case THREE_OF_A_KIND -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.NINE),
                    Card.of(Card.Suit.HEARTS, Card.Rank.NINE),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.NINE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.TWO),
                    Card.of(Card.Suit.SPADES, Card.Rank.FOUR)
            };
            case TWO_PAIRS -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.QUEEN),
                    Card.of(Card.Suit.HEARTS, Card.Rank.QUEEN),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.THREE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.THREE),
                    Card.of(Card.Suit.SPADES, Card.Rank.JACK)
            };
            case ONE_PAIR -> new Card[]{
                    Card.of(Card.Suit.SPADES, Card.Rank.TEN),
                    Card.of(Card.Suit.HEARTS, Card.Rank.TEN),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.FOUR),
                    Card.of(Card.Suit.CLUBS, Card.Rank.SIX),
                    Card.of(Card.Suit.SPADES, Card.Rank.KING)
            };
            case HIGH_CARD -> new Card[]{
                    Card.of(Card.Suit.HEARTS, Card.Rank.TWO),
                    Card.of(Card.Suit.DIAMONDS, Card.Rank.FIVE),
                    Card.of(Card.Suit.CLUBS, Card.Rank.EIGHT),
                    Card.of(Card.Suit.SPADES, Card.Rank.JACK),
                    Card.of(Card.Suit.HEARTS, Card.Rank.ACE)
            };
        };
    }
}
