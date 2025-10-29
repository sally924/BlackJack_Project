import javax.swing.*;

public class Dealer extends  Player {
  public Dealer(){ super("Dealer");}



    @Override
    public void playerTurn(Deck deck){
      while(hand.getValue() < 17){
          hit(deck);
      }
    }




}
