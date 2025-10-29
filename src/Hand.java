import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards = new ArrayList<>();

    public  void addCard(Card card){
        cards.add(card);
    }

    public int getValue(){
        int total = 0;
        int aceCount = 0;

        for(Card c : cards){
            total += c.getValue();
            if(c.getValue() == 11) aceCount++;
        }

        while(total>21 && aceCount > 0){
            total -= 10;
            aceCount--;
        }
        return total;
    }
    public int getHiddenCard(){
        return cards.get(0).getValue();
    }

    public ArrayList<Card> getCards(){
        return cards;
    }
    public String toString(){
        return cards.toString() + "Total: " + getValue();
    }
}
