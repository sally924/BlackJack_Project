import javax.swing.*;
import java.awt.*;

public class CardCounting1 extends JFrame{
    private JLabel cardLabel,infoLabel;
    private JButton startBtn, stopBtn;

    private  volatile  boolean running = false;
    private int count = 0;
    private int timeleft = 10;
    public CardCounting1(){

        JPanel panel  = new JPanel(new BorderLayout());
        setTitle("Card Counting Practice");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cardLabel = new JLabel();
        cardLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel = new JLabel("Press Start to begin",SwingConstants.CENTER);

        startBtn = new JButton("start");
        stopBtn = new JButton("stop");

        JPanel bottom = new JPanel();
        bottom.add(startBtn);
        bottom.add(stopBtn);

        infoLabel.setForeground(Color.YELLOW);
        infoLabel.setFont(new Font("Arial",Font.BOLD,18));
        panel.add(infoLabel, BorderLayout.NORTH);
        panel.add(bottom, BorderLayout.SOUTH);
        panel.add(cardLabel,BorderLayout.CENTER);
        panel.setBackground(new Color(53,101,77));;

        add(panel);

        startBtn.addActionListener(e ->{
            if(!running){
                running = true;
                startPractice();
            }
        });

        stopBtn.addActionListener(e->{
            if(running){
                running = false;
            }
        });


        setVisible(true);



    }
    // 2 3 4 5 6 -> lo (+1)
    // 7 8 9 -> (0)
    // 10 J Q K A -> hi (-1)
    private void startPractice(){
        Thread thread = new Thread(()->{
            Deck deck = new Deck();
            deck.shuffle();


            while(running && timeleft > 0){
                Card c = deck.drawCard();

                SwingUtilities.invokeLater(()->{
                    ImageIcon icon = new ImageIcon(getClass().getResource(c.getImagePath()));
                    System.out.println(c.getImagePath());
                    Image scaled = icon.getImage().getScaledInstance(120,180,Image.SCALE_SMOOTH);
                    cardLabel.setIcon(new ImageIcon(scaled));

                    String n;
                    if(c.getValue() >= 2 && c.getValue() <= 6) n = "+1";
                    else if(c.getValue() >= 10 || c.getValue() == 1) n = "-1";
                    else n = "0";
                    infoLabel.setText("Time: " + timeleft + "s " + "  | Value:   " +  n + "  |Total Count:" + count);

                });

                int val = c.getValue();
                if(val >= 2 && val <= 6) count++;
                else if(val >= 10 || val == 1) count--;

                timeleft--;

                try{
                    Thread.sleep(1000);
                }catch (InterruptedException ex){
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            if(timeleft == 0){
                String answer = JOptionPane.showInputDialog(null,"What is total Count",JOptionPane.QUESTION_MESSAGE);
                if(answer.equals(String.valueOf(count))){
                    JOptionPane.showMessageDialog(null,"Correct!");
                }else{
                    JOptionPane.showMessageDialog(null,"Wrong! Try again");
                }
            }



        });
        thread.start();




    }



    public static  void main(String[] args){
        new CardCounting1();
    }
}