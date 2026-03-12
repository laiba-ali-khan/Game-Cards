public class Demo {

    public static void main(String[] args){

        String[] players = {"Ali","Sara","Ahmed"};

        Game game = new Game(players,5);

        game.playGame();

        game.showWinner();
    }
}