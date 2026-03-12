public class Game {

    Deck deck = new Deck();
    Player[] players;
    int rounds;

    Game(String[] names,int rounds){

        players = new Player[names.length];

        for(int i=0;i<names.length;i++)
            players[i] = new Player(names[i]);

        this.rounds = rounds;

        deck.shuffle();
    }

    public void playGame(){

        for(int r=1;r<=rounds;r++){

            System.out.println("\nRound " + r);

            int highest = -1;

            for(Player p:players){

                p.draw(deck);

                System.out.println(p);

                if(p.getCardValue() > highest)
                    highest = p.getCardValue();
            }

            for(Player p:players){

                if(p.getCardValue() == highest){
                    p.score++;
                    System.out.println(p.name + " wins the round!");
                }
            }
        }
    }

    public void showWinner(){

        int highestScore = -1;
        Player winner = null;

        for(Player p:players){

            if(p.score > highestScore){
                highestScore = p.score;
                winner = p;
            }

            System.out.println(p.name + " score: " + p.score);
        }

        System.out.println("\nWinner is: " + winner.name);
    }
}