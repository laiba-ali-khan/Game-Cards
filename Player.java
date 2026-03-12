public class Player {

    String name;
    int score;
    Cards card;

    Player(String name){
        this.name = name;
        score = 0;
    }

    public void draw(Deck deck){
        card = deck.drawCard();
    }

    public int getCardValue(){
        return card.getValue();
    }

    public String toString(){
        return name + " drew " + card;
    }
}