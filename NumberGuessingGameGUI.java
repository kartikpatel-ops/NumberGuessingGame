import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.io.*;

public class NumberGuessingGameGUI extends JFrame implements ActionListener {

    private JComboBox<String> difficultyBox;
    private JTextField guessField;
    private JButton guessButton, resetButton;
    private JLabel messageLabel, attemptsLabel, scoreLabel, highScoreLabel;

    private int numberToGuess, attempts, maxAttempts, maxRange;
    private int highScore = 0;

    private final String FILE_NAME = "highscore.txt";

    public NumberGuessingGameGUI() {
        setTitle("Number Guessing Game");
        setSize(400, 320);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🎯 Difficulty
        add(new JLabel("Select Difficulty:"));
        String[] levels = {"Easy", "Medium", "Hard"};
        difficultyBox = new JComboBox<>(levels);
        add(difficultyBox);

        // 🎮 Input
        add(new JLabel("Enter Guess:"));
        guessField = new JTextField(10);
        add(guessField);

        guessButton = new JButton("Guess");
        add(guessButton);

        resetButton = new JButton("Restart");
        add(resetButton);

        // 📢 Labels
        messageLabel = new JLabel("Start the game!");
        add(messageLabel);

        attemptsLabel = new JLabel("Attempts: 0");
        add(attemptsLabel);

        scoreLabel = new JLabel("Score: 0");
        add(scoreLabel);

        highScoreLabel = new JLabel("High Score: 0");
        add(highScoreLabel);

        guessButton.addActionListener(this);
        resetButton.addActionListener(this);

        loadHighScore();
        startNewGame();

        setVisible(true);
    }

    // 🔄 Start Game
    private void startNewGame() {
        String level = (String) difficultyBox.getSelectedItem();

        switch (level) {
            case "Easy":
                maxRange = 50;
                maxAttempts = 10;
                break;
            case "Medium":
                maxRange = 100;
                maxAttempts = 7;
                break;
            case "Hard":
                maxRange = 500;
                maxAttempts = 5;
                break;
        }

        Random rand = new Random();
        numberToGuess = rand.nextInt(maxRange) + 1;
        attempts = 0;

        messageLabel.setText("Guess between 1 and " + maxRange);
        messageLabel.setForeground(Color.BLACK);

        attemptsLabel.setText("Attempts: 0");
        scoreLabel.setText("Score: 0");
        guessField.setText("");
        guessButton.setEnabled(true);
    }

    // 🎮 Button Actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {
            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;

                if (guess < numberToGuess) {
                    messageLabel.setText("Too Low!");
                    messageLabel.setForeground(Color.RED);
                } else if (guess > numberToGuess) {
                    messageLabel.setText("Too High!");
                    messageLabel.setForeground(Color.RED);
                } else {
                    int score = (maxAttempts - attempts + 1) * 10;

                    messageLabel.setText("🎉 Correct!");
                    messageLabel.setForeground(Color.GREEN);

                    scoreLabel.setText("Score: " + score);

                    // 🏆 High Score Update
                    if (score > highScore) {
                        highScore = score;
                        saveHighScore();
                        highScoreLabel.setText("High Score: " + highScore);
                    }

                    guessButton.setEnabled(false);
                }

                attemptsLabel.setText("Attempts: " + attempts);

                if (attempts >= maxAttempts && guess != numberToGuess) {
                    messageLabel.setText("❌ Game Over! Number was " + numberToGuess);
                    messageLabel.setForeground(Color.RED);
                    guessButton.setEnabled(false);
                }

            } catch (NumberFormatException ex) {
                messageLabel.setText("⚠ Enter valid number!");
                messageLabel.setForeground(Color.RED);
            }
        }

        if (e.getSource() == resetButton) {
            startNewGame();
        }
    }

    // 💾 Save High Score
    private void saveHighScore() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write(String.valueOf(highScore));
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving high score.");
        }
    }

    // 📂 Load High Score
    private void loadHighScore() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                highScore = Integer.parseInt(reader.readLine());
                reader.close();
            }
            highScoreLabel.setText("High Score: " + highScore);
        } catch (Exception e) {
            highScore = 0;
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGameGUI();
    }
}