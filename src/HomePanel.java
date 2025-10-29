import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    public HomePanel() {
        JFrame frame1 = new JFrame();
        frame1.setLayout(new BorderLayout());
        frame1.setBackground(new Color(34, 139, 34)); // เขียวโต๊ะไพ่
        frame1.setSize(600,600);

        JLabel title = new JLabel("Blackjack Trainer", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.black);
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        frame1.add(title, BorderLayout.NORTH);

        // กลุ่มปุ่มหลักตรงกลาง
        JPanel center = new JPanel(new GridLayout(0, 1, 10, 10));
        center.setOpaque(true); // ให้เห็นพื้นหลังของ panel หลัก
        center.setBorder(BorderFactory.createEmptyBorder(20, 160, 20, 160));

        JButton normalMode_Btn = new JButton("Normal Mode");
        JButton practiceBtn = new JButton("Card Counting1");
        JButton practiceBtn2 =  new JButton("Card Counting2");
        JButton rule_Btn = new JButton("Rule of Blackjack");
        JButton exitBtn = new JButton("Exit");



        // ปรับขนาดตัวหนังสือของปุ่ม
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);

        for (JButton b : new JButton[]{normalMode_Btn, practiceBtn,practiceBtn2, rule_Btn,exitBtn}) {
            b.setFont(btnFont);
            b.setFocusPainted(false);
            center.add(b);
        }

        frame1.add(center, BorderLayout.CENTER);

        normalMode_Btn.addActionListener(e ->{
             Normal_Mode L1 = new Normal_Mode();
             L1.startPanel();
        });
        practiceBtn.addActionListener(e->{
            new CardCounting1();

        });

        practiceBtn2.addActionListener(e->{
            new CardCounting2();
        });

        rule_Btn.addActionListener(e->{
            String rules = "Rules of Blackjack:\n"
                    + "1. Value of each card: 2-10 are face value, J/Q/K = 10, A = 1 or 11\n"
                    + "2. The player with total score closest to 21 without going over wins\n"
                    + "3. You can choose Hit (draw a card) or Stand (keep current hand)\n"
                    + "4. Dealer will hit until their score is 17 or higher\n"
                    + "5. Blackjack: a total of 21 with the first 2 cards only\n"
                    +"\nCard values (Hi-Lo):\n"
                    +"2, 3, 4, 5, 6 → +1\n"
                    +"7, 8, 9 → 0\n"
                    +"10, J, Q, K, A → −1\n"
                    + "\nAdvice about Gambling:\n"
                    + "***Gambling is the road to ruin***\n";
            JOptionPane.showMessageDialog(null,rules,"Black Jack Rules",JOptionPane.INFORMATION_MESSAGE);
        });
        exitBtn.addActionListener(e->{
            System.exit(0);
        });



        frame1.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame1.setVisible(true);


    }
    public static  void main(String[] args){
      new HomePanel();

    }
}
