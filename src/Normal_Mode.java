import javax.swing.*;
import java.awt.*;

public class Normal_Mode extends JPanel{

    JButton hitButton,stayButton,newGameButton;
    JLabel scoreLabel_player, scoreLabel_dealer,result;
    JPanel dealerPanel,bottomPanel,buttonPanel;
    int cardWidth = 110, cardHeight = 154;
    private  Game game;

    Normal_Mode(){}
    Normal_Mode(Game game){

        this.game = game;
        JFrame frame = new JFrame();
        frame.setTitle("Black Jack");
        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        buttonPanel = new JPanel();
        bottomPanel = new JPanel((new BorderLayout()));
        bottomPanel.setOpaque(false);

        // button
        hitButton = new JButton("Hit");
        hitButton.setFocusable(false);

        stayButton = new JButton("Stay");
        stayButton.setFocusable(false);

        newGameButton = new JButton("New Game");
        newGameButton.setFocusable(false);

        buttonPanel.add(hitButton);
        buttonPanel.add(stayButton);
        buttonPanel.add(newGameButton);



        // score_dealer
        scoreLabel_dealer = new JLabel("Score: 0");
        scoreLabel_dealer.setForeground(Color.YELLOW);
        scoreLabel_dealer.setFont(new Font("Arial",Font.BOLD, 18));

        // score_player
        scoreLabel_player =  new JLabel("Score: 0");
        scoreLabel_player.setForeground(Color.YELLOW);
        scoreLabel_player.setFont(new Font("Arial",Font.BOLD,18));

        dealerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dealerPanel.setOpaque(false);
        dealerPanel.add(scoreLabel_dealer);



        setLayout(new BorderLayout());
        setBackground(new Color(53,101,77));


        bottomPanel.add(scoreLabel_player, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel,BorderLayout.SOUTH);


        add(dealerPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.SOUTH);

        result = new JLabel();
        result.setFont(new Font("Arial",Font.BOLD,18));
        result.setForeground(Color.YELLOW);

        newGameButton.setEnabled(false);

        frame.add(this);
        frame.setVisible(true);



        hitButton.addActionListener(e ->{
            game.hitPlayer();
            System.out.println(game.getPlayerScore());

            if(game.getPlayerScore() > 21){
                System.out.println("You lose!");
                result.setText("You lose!");
                add(result);
                hitButton.setEnabled(false);
                stayButton.setEnabled(false);
                newGameButton.setEnabled(true);
            }

            repaint();

        });

        stayButton.addActionListener(e ->{
            if(game.getPlayerScore() > game.getDealerScore()
                    && game.getPlayerScore() <= 21){
                System.out.println("You win!");
                result.setText("You Win!");

            }
            else if(game.getDealerScore() > 21 && game.getPlayerScore() <= 21){
                result.setText("You Win!");

            }
            else if(game.getPlayerScore() == game.getDealerScore()){
                result.setText("Draw");
            }
            else{
                result.setText("You Lose!");

            }
            hitButton.setEnabled(false);
            stayButton.setEnabled(false);
            newGameButton.setEnabled(true);
            add(result);
            repaint();


        });

        newGameButton.addActionListener(e->{
            System.out.println("New game clicked");
            hitButton.setEnabled(true);
            stayButton.setEnabled(true);
            game.NewGame();
            result.setText("");
            repaint();

        });




    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        try {
            Image hiddenCardImage = new ImageIcon(getClass().getResource("./cards/BACK.png")).getImage();
            Card hiddenCard = game.getHiddenCard();
            if (!hitButton.isEnabled() || !stayButton.isEnabled()) {
                hiddenCardImage = new ImageIcon(getClass().getResource(hiddenCard.getImagePath())).getImage();
                //System.out.println(hiddenCard.getImagePath());
            }
            g.drawImage(hiddenCardImage, 20, 25, cardWidth, cardHeight, null);


            //player
            int yPos = 320;
            for (int i = 0; i < game.getPlayerHand().size(); i++) {
                Card card = game.getPlayerHand().get(i);
                Image img = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();
                if (img == null) {
                    System.out.println("Image is null");
                }
                // System.out.println(card.getImagePath());
                int xPos = (cardWidth + 20) + (cardWidth + 5) * (i - 1);
                g.drawImage(img, xPos, yPos, cardWidth, cardHeight, null);
                scoreLabel_player.setText("Score: " + game.getPlayerScore());
            }


            if(!hitButton.isEnabled() && !stayButton.isEnabled()){System.out.println("End game");}
                for(int i = 1;i<game.getDealerHand().size();i++){
                    Card card = game.getDealerHand().get(i);
                    Image img = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();
                    if(img == null){
                        System.out.println("Image is null");
                    }
                    //System.out.println(card.getImagePath());
                    int xPos = (cardWidth + 25) + (cardWidth + 5) * (i - 1);
                    g.drawImage(img,xPos,25,cardWidth,cardHeight,null);
                    scoreLabel_dealer.setText("Score: " + game.getDealerHand().get(1).getValue());
                    if(stayButton.isEnabled()){break;}
                    else{scoreLabel_dealer.setText("Score: " + (game.getDealerScore()));}
                }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void startPanel(){
        Game game = new Game();
        new Normal_Mode(game);
        game.start();
    }
    public static void main(String[] args){
       Normal_Mode game = new Normal_Mode();
       game.startPanel();
    }


}