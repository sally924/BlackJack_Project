public abstract class Player {
    public  Hand hand = new Hand();
    protected String  name;

    public  Player(String name){
        this.name = name;
    }

    public void hit(Deck deck){
        hand.addCard(deck.drawCard());
    }

    @Override
    public String toString(){
        return name + " got " + hand.getValue();
    }

    public abstract void playerTurn(Deck deck);

}
