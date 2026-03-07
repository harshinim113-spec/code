import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeLadderGUI extends JFrame {

    private static final int BOARD_SIZE = 100;
    private JButton rollBtn;
    private JLabel lblStatus, lblP1, lblP2;
    private int pos1 = 0, pos2 = 0;
    private boolean p1Turn = true;
    private Random rand = new Random();

    public SnakeLadderGUI() {
        setTitle("Snake and Ladders");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5,1));

        lblStatus = new JLabel("Player 1's Turn", SwingConstants.CENTER);
        lblP1 = new JLabel("Player 1: 0", SwingConstants.CENTER);
        lblP2 = new JLabel("Player 2: 0", SwingConstants.CENTER);

        rollBtn = new JButton("Roll Dice");
        rollBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int roll = rand.nextInt(6) + 1;
                if (p1Turn) {
                    pos1 += roll;
                    if (pos1 > BOARD_SIZE) pos1 -= roll; 
                    lblStatus.setText("Player 1 rolled " + roll);
                    lblP1.setText("Player 1: " + pos1);
                } else {
                    pos2 += roll;
                    if (pos2 > BOARD_SIZE) pos2 -= roll;
                    lblStatus.setText("Player 2 rolled " + roll);
                    lblP2.setText("Player 2: " + pos2);
                }
                p1Turn = !p1Turn;
                checkWin();
            }
        });

        add(lblStatus);
        add(lblP1);
        add(lblP2);
        add(rollBtn);

        setVisible(true);
    }

    private void checkWin() {
        if (pos1 == BOARD_SIZE) {
            JOptionPane.showMessageDialog(this, "Player 1 Wins!");
            resetGame();
        }
        if (pos2 == BOARD_SIZE) {
            JOptionPane.showMessageDialog(this, "Player 2 Wins!");
            resetGame();
        }
        lblStatus.setText((p1Turn ? "Player 1" : "Player 2") + "'s Turn");
    }

    private void resetGame() {
        pos1 = 0; pos2 = 0;
        p1Turn = true;
        lblP1.setText("Player 1: " + pos1);
        lblP2.setText("Player 2: " + pos2);
    }

    public static void main(String[] args) {
        new SnakeLadderGUI();
    }
}
