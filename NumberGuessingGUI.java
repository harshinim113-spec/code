import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGUI extends JFrame {

    private int randomNumber;
    private int attempts;

    private JLabel instructionLabel;
    private JTextField guessField;
    private JButton guessButton;
    private JLabel resultLabel;

    public NumberGuessingGUI() {
        // Generate a random number between 1 and 100
        Random random = new Random();
        randomNumber = random.nextInt(100) + 1;
        attempts = 0;

        // Set up the window
        setTitle("Number Guessing Game");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Components
        instructionLabel = new JLabel("Guess a number between 1 and 100:");
        guessField = new JTextField(10);
        guessButton = new JButton("Guess");
        resultLabel = new JLabel("");

        // Add components
        add(instructionLabel);
        add(guessField);
        add(guessButton);
        add(resultLabel);

        // Button action
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int guess = Integer.parseInt(guessField.getText());
                    attempts++;
                    if (guess < randomNumber) {
                        resultLabel.setText("Too low! Try again.");
                    } else if (guess > randomNumber) {
                        resultLabel.setText("Too high! Try again.");
                    } else {
                        resultLabel.setText("Correct! Attempts: " + attempts);
                        guessButton.setEnabled(false);
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter a valid number.");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new NumberGuessingGUI();
    }
}
