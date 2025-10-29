import java.util.Scanner;

public class Player1 extends Player {
    public Player1(String name){
        super(name);

    }
    @Override
    public void playerTurn(Deck deck){
        Scanner kb = new Scanner(System.in);
        while(hand.getValue() < 21){
            System.out.println("Hit or Stand");
            if(kb.nextLine().equalsIgnoreCase("hit")){
                hit(deck);
            }else{
                break;
            }
        }
    }

}
