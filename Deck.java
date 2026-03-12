import java.util.Random;

public class Deck{

    private Cards cards[];
    private int top = 0;

    private String SUITS[]={"spades","clubs","hearts","diamonds"};
    private String RANKS[]={"ace","2","3","4","5","6","7","8","9","10","jack","queen","king"};

    Deck(){

        cards = new Cards[52];

        int counter = 0;

        for (int i = 0; i < SUITS.length; i++)
            for(int j = 0; j < RANKS.length; j++)
                cards[counter++] = new Cards(SUITS[i], RANKS[j],j+1);

    }

    public void shuffle(){

        Random random = new Random();

        for(int i = 0; i < 10000; i++){

            int tempIndex = random.nextInt(52);

            Cards temp = cards[0];
            cards[0] = cards[tempIndex];
            cards[tempIndex] = temp;
        }
    }
 public Cards drawCard(){

        if(top < cards.length){
            return cards[top++];
        }
        return null;
    }

    public String toString(){

        StringBuilder deckDetails = new StringBuilder();

        for(int i = 0; i < cards.length; i++)
            deckDetails.append(cards[i] + "\n");

        return deckDetails.toString();
    }
}