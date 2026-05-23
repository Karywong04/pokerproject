package demo;

import java.util.Arrays;

public class PokerCardController {
    public static void main(String[] arg){
        Card[] cards;

//         cards = SampleHands.cardsFor(CardPattern.ROYAL_FLUSH);
//         cards = SampleHands.cardsFor(CardPattern.STRAIGHT_FLUSH);
//         cards = SampleHands.cardsFor(CardPattern.QUADS);
//         cards = SampleHands.cardsFor(CardPattern.FULL_HOUSE);
//         cards = SampleHands.cardsFor(CardPattern.FLUSH);
//         cards = SampleHands.cardsFor(CardPattern.STRAIGHT);
//         cards = SampleHands.cardsFor(CardPattern.THREE_OF_A_KIND);
//         cards = SampleHands.cardsFor(CardPattern.TWO_PAIRS);
//         cards = SampleHands.cardsFor(CardPattern.ONE_PAIR);
//         cards = SampleHands.cardsFor(CardPattern.HIGH_CARD);

        // For random hand
        Deck deck = Deck.create();
        deck.shuffle();
        cards = new Card[5];

        for (int i = 0; i < cards.length; i++){
           cards[i] = deck.deal();
        }
        //

        System.out.println(Arrays.toString(cards));

        CardRequest request = new CardRequest(cards);

        PatternDetector detector = new PatternDetector();
        CardPattern pattern = detector.detect(request);
        System.out.println(pattern);

    }
}
