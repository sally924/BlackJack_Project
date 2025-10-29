import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private Deck deck;
    private Player player;
    private Dealer dealer;

    public Game(){
        deck = new Deck();
        player = new Player1("You");
        dealer = new Dealer();
    }

    public void start(){
        deck.shuffle();

        player.hit(deck);
        dealer.hit(deck);
        player.hit(deck);
        dealer.hit(deck);

        System.out.println(player);
        System.out.println("Dealer shows: " + dealer.hand.toString());

        Scanner kb = new Scanner(System.in);


        while(dealer.hand.getValue() < 17 && player.hand.getValue() <= 21) {
             dealer.hit(deck);
        }

        if(player.hand.getValue()<=21 && player.hand.getValue() > dealer.hand.getValue()){
            System.out.println("You win");
        }else{
            System.out.println("You lose");
        }
        System.out.print(getHiddenCard());
        System.out.print("here => "+ getHiddenCard().getValue());
        System.out.println("dealer score -> " + getDealerScore());

    }
    public void NewGame(){
        deck = new Deck();
        player = new Player1("You");
        dealer = new Dealer();
        start();

    }

    public int getPlayerScore(){
        return player.hand.getValue();
    }
    public int getDealerScore(){
        return dealer.hand.getValue();
    }

    public void hitPlayer(){
        player.hit(deck);
    }

    public ArrayList<Card> getPlayerHand(){
        return player.hand.getCards();
    }
    public ArrayList<Card> getDealerHand(){
        return dealer.hand.getCards();
    }
    public Card getHiddenCard(){
        return dealer.hand.getCards().get(0);
    }

}
