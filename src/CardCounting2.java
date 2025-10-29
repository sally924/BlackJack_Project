import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardCounting2 extends JFrame{
    private JLabel cardLabel, infoLabel;
    private JPanel cardPanel;
    private JButton startBtn;

    private volatile  boolean running = false;
    private int count  = 0;
    private int timeleft = 10;
    private List<FloatingNumber> currentScene = new ArrayList<>();
    private Random rand = new Random();

    private static class FloatingNumber{
        int x,y,value;
        FloatingNumber(int x, int y, int value){
            this.x = x;
            this.y = y;
            this.value = value;
        }
    }

    public CardCounting2(){
        setTitle("Card Counting2");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cardPanel = new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.setColor(Color.yellow);
                g.setFont(new Font("Arial", Font.BOLD, 20));
                for(FloatingNumber fn : currentScene){
                    g.drawString(String.valueOf(fn.value), fn.x, fn.y);
                }
            }

        };
        cardPanel.setBackground(new Color(53,101,77));
        cardPanel.setLayout(new BorderLayout());

        cardLabel = new JLabel();
        cardLabel.setHorizontalAlignment(SwingConstants.CENTER);

        infoLabel = new JLabel("Press Start to begin", SwingConstants.CENTER);
        infoLabel.setForeground(Color.yellow);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));

        startBtn = new JButton("Start");

        JPanel bottom = new JPanel();
        bottom.add(startBtn);

        cardPanel.add(infoLabel, BorderLayout.NORTH);
        cardPanel.add(bottom, BorderLayout.SOUTH);
        cardPanel.add(cardLabel, BorderLayout.CENTER);

        add(cardPanel, BorderLayout.CENTER);

        setVisible(true);

        startBtn.addActionListener(e->{
            if(!running){
                System.out.println("Start Click");
                running = true;
                count = 0;
                timeleft = 10;
                startPractice();
            }
        });


    }
    private void  startPractice(){
        Thread thread = new Thread(()->{
            Deck deck = new Deck();
            deck.shuffle();
            int i = 0;
            System.out.print("Yes");

            while(running && timeleft >= 0){
                startBtn.setEnabled(false);
                generateNewScene();
                Card c = deck.drawCard();

                int val = c.getValue();
                if(val >= 2 && val <= 6) count++;
                else if(val >= 10 || val == 1) count--;

                SwingUtilities.invokeLater(()->{
                    infoLabel.setText("Time: " + timeleft + "s");

                    ImageIcon icon = new ImageIcon(getClass().getResource(c.getImagePath()));
                    Image scaled = icon.getImage().getScaledInstance(120, 180, Image.SCALE_SMOOTH);
                    cardLabel.setIcon(new ImageIcon(scaled));

                    cardPanel.repaint();
                });

                try{
                    Thread.sleep(2000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                timeleft--;
                i++;

            }

            if(timeleft <= 0){
                SwingUtilities.invokeLater(()->{
                    String answer = JOptionPane.showInputDialog(null,"What is total Count");
                    if(answer  != null && answer.equals(String.valueOf(count))){
                        JOptionPane.showMessageDialog(null, "Correct!");
                    }else{
                        JOptionPane.showMessageDialog(null,"Wrong! Correct count: " + count);
                    }

                });
                running = false;

            }

        });
        thread.start();

    }

    private void generateNewScene(){
        int numOfNumbers = 10;
        currentScene.clear(); //del all
        for(int j = 0; j<numOfNumbers; j++){
            int x = rand.nextInt(Math.max(cardPanel.getWidth() - 50, 1));
            int y = rand.nextInt(Math.max(cardPanel.getWidth() - 50, 1));
            int value = rand.nextInt(11) - 5; // -5 to 5
            currentScene.add(new FloatingNumber(x,y,value));
        }

    }
    public static  void main(String[] args){
        new CardCounting2();
    }


}