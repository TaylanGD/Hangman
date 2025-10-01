// Import necessary packages
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

// Main Hangman class that extends JPanel for  drawing
public class Hangman extends JPanel {

    // Body part objects for drawing the hangman (in Turkish)
    Head kafa = new Head(375, 300);
    Chest vucut = new Chest(400, 350);
    LeftArm solkol = new LeftArm(600, 600);
    RightArm sagkol = new RightArm(600, 600);
    LeftLeg solbacak = new LeftLeg(800, 800);
    RightLeg sagbacak = new RightLeg(800, 800);

    // GUI elements and game state variables
    private JFrame frame = new JFrame("Hangman");
    private JOptionPane input = new JOptionPane();
    private ArrayList<JLabel> underScoresLabels = new ArrayList<>();
    private ArrayList<Character> guessedLetter = new ArrayList<>();

    // List of words for single-player mode
    private ArrayList<String> words = new ArrayList<>(Arrays.asList(
            "mango", "squirrel", "notebook", "garden", "elephant", "keyboard", "pencil", "apple",
            "window", "chocolate", "bicycle", "sunflower", "ocean", "computer", "mountain",
            "jungle", "rabbit", "piano", "forest", "guitar", "dolphin", "laptop", "picture",
            "climate", "giraffe", "snowfall", "airplane", "fluffy", "drums", "chicken",
            "grasshopper", "orange", "butterfly", "campus", "mobile", "whistle", "pendulum",
            "notebook", "sunset", "vintage", "glasses", "reliable", "shipwreck", "pajamas",
            "scorpion", "hiking", "rocket", "airline", "cactus", "telescope", "basketball",
            "calculation", "narrow", "arctic", "aviator", "paper", "harmony", "space", "detective",
            "phantom", "famous", "whale", "wizard", "glow", "breeze", "diamond", "vibrant",
            "peach", "journey", "whisker", "celestial", "rainbow", "moose", "epic", "continent"));
    private Random rand = new Random();
    private int randomNum = rand.nextInt(words.size()); // Random index for selecting word for 1 Player mode

    // Labels to show current word, remaining guesses, and guessed letters
    private JLabel word = new JLabel("Word:");
    private JLabel amountOfGuesses = new JLabel("Guesses Left: ");
    private JLabel guessedLetters = new JLabel("Guessed Letters: ");
    private int totalGuesses = 6;
    private boolean isTwoPlayerMode = false;

    private String playerWord; // Word entered by player 1 for 2 Player mode
    private String onePlayerWord; // // Random word for 1 Player mode
    private int incorrectGuesses = 6 - totalGuesses;;
    private int counter = 0; // Correct letter to show if user has won

    // Constructor to set up the game
    public Hangman() {

        // Create an exit button
        JButton exit = new JButton();
        exit.setText("Click to Exit");
        exit.setBounds(1600, 930, 100, 50);
        exit.addActionListener(new ButtonListener());

        userGameChoice(); // Ask the user for the Game Mode

        // Set up frame layout and add components
        frame.setLayout(new BorderLayout());
        this.setLayout(null);
        this.setPreferredSize(new Dimension(1700, 1400));
        frame.add(exit);
        frame.add(this, BorderLayout.CENTER);
        frame.pack();

        // Set up text labels on the panel
        textLabels();

        // show the user the frame and exit on closing of the program
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add key listener for the letters within the word
        this.addKeyListener(new KeyTracker());
        this.setFocusable(true);
        this.requestFocusInWindow();

    }

    // Method to show the user how many guesses they have left, the word label next
    // to the underscores, and already guessed letters
    private void textLabels() {
        this.setLayout(null);

        amountOfGuesses.setForeground(Color.MAGENTA);
        amountOfGuesses.setText("Guesses left: " + totalGuesses);
        amountOfGuesses.setFont(new Font("Arial", Font.BOLD, 20));
        amountOfGuesses.setBounds(870, 530, 400, 30);
        this.add(amountOfGuesses);

        guessedLetters.setForeground(Color.RED);
        guessedLetters.setText("GuessedLetters: "); // Make sure to add the listener
        guessedLetters.setFont(new Font("Arial", Font.BOLD, 20));
        guessedLetters.setBounds(870, 460, 400, 30);
        this.add(guessedLetters);

        word.setText("Word: ");
        word.setFont(new Font("Arial", Font.BOLD, 20));
        word.setBounds(970, 397, 4000, 30);
        this.add(word);

    }

    // Class for the Head of the hangman
    public class Head {
        int myX, myY;

        public Head(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawOval(myX, myY, 50, 50);

        }
    }

    // Class for the Chest(torso) of the hangman
    public class Chest {
        int myX, myY;

        public Chest(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.BLACK);
            g2d.fillRect(myX, myY, 3, 170);
        }

    }

    // Class for the left arm of the hangman
    public class LeftArm {
        int myX, myY;

        public LeftArm(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;

            g2d.setColor(Color.BLACK);
            g2d.drawLine(400, 380, 360, 440);
        }

    }

    // Class for the right arm of the hangman
    public class RightArm {
        int myX, myY;

        public RightArm(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;

            g2d.setColor(Color.BLACK);
            g2d.drawLine(402, 380, 442, 440);
        }

    }

    // Class for the left leg of the hangman
    public class LeftLeg {
        int myX, myY;

        public LeftLeg(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;

            g2d.setColor(Color.BLACK);
            g2d.drawLine(400, 519, 360, 579);
        }

    }

    // Class for the right leg of the hangman
    public class RightLeg {
        int myX, myY;

        public RightLeg(int x, int y) {
            myX = x;
            myY = y;
        }

        public void draw(Graphics g) {

            Graphics2D g2d = (Graphics2D) g;

            g2d.setColor(Color.BLACK);
            g2d.drawLine(402, 519, 442, 579);
        }
    }

    // Prompt the user to pick a game mode and methods are called depending on the mode
    public void userGameChoice() {
        String[] gameMode = { "2 Player", "1 Player", };
        int choiceIndex = JOptionPane.showOptionDialog(null, "Select Game Mode", "Game Mode",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, gameMode, null);
        if (choiceIndex == 0) {
            isTwoPlayerMode = true;
            twoPlayer();
        } else {
            isTwoPlayerMode = false;
            onePlayer();
        }

    }

    /*
     * Setup for 2 Player mode where player 1 inputs the word
     * and if it's empty, they are asked to put again, if null
     * they have chose cancel which exits the program
     */
    public void twoPlayer() {

        playerWord = input.showInputDialog("Please enter a word").toLowerCase();

        if (playerWord == null) {
            System.exit(0);
        }
        while (playerWord == null || playerWord.trim().isEmpty()) {
            if (playerWord.trim().isEmpty()) {
                input.showMessageDialog(null, "Please enter a valid word!");
                playerWord = input.showInputDialog("Please enter a word").toLowerCase();
            }
        }

        for (int i = 0; i < playerWord.length(); i++) {
            JLabel underScores = new JLabel("-");
            underScores.setBounds(1100 + (i * 50), 380, 50, 50);
            underScores.setFont(new Font("Verdana", Font.BOLD, 40));
            underScores.setOpaque(true);
            this.add(underScores);
            underScoresLabels.add(underScores);
        }
        this.repaint();

    }

    // Setup for 1 Player mode where a random word gets selected
    public void onePlayer() {
        randomNum = rand.nextInt(words.size());
        //System.out.println(words.get(randomNum)); // uncomment this to check which word you got
        underScores1Player(); // call underScores1Player() method
    }

    // Displays the underscores based on the length of the word
    public void underScores1Player() {

        onePlayerWord = words.get(randomNum);
        for (int i = 0; i < onePlayerWord.length(); i++) {
            JLabel underScores = new JLabel("-");
            underScores.setBounds(1100 + (i * 50), 380, 50, 50);
            // underScores.setBackground((Color.WHITE));
            underScores.setFont(new Font("Verdana", Font.BOLD, 40));
            underScores.setOpaque(true);
            this.add(underScores);
            underScoresLabels.add(underScores);
        }
        this.repaint();
    }

    // Shows all the guessed letters that do not exist within the word
    public void showGuessedLetters(char guess) {
        if (guessedLetter.contains((Character) guess)) {
            return;
        }
        guessedLetter.add(guess);
        StringBuilder sb = new StringBuilder();
        for (Character c : guessedLetter) {
            sb.append(c).append(" ");
        }
        guessedLetters.setBackground(Color.BLACK);
        guessedLetters.setText("Guessed letters: " + sb.toString());
    }

    // Check if guess is correct and update the underscore by setting a letter
    // instead
    public void checkGuess(char guess) {
        boolean correctGuess = false;
        if (isTwoPlayerMode) { // Check if the mode is 2 Player
            for (int i = 0; i < playerWord.length(); i++) {
                if (playerWord.charAt(i) == guess) { // check if the letter exists within
                    underScoresLabels.get(i).setText(String.valueOf(guess)); // change from underscore to the letter
                    correctGuess = true;
                    counter++;
                }
            }
        } else { // Same idea for 1 Player
            for (int i = 0; i < onePlayerWord.length(); i++) {
                if (onePlayerWord.charAt(i) == guess) {
                    underScoresLabels.get(i).setText(String.valueOf(guess));
                    correctGuess = true;
                    counter++;
                }
            }
        }
        if (correctGuess) { // check everytime if all the letters have been guessed for 2 Player mode
            if (isTwoPlayerMode) {
                if (counter == playerWord.length()) {
                    input.showMessageDialog(null, "You have guessed it right!");
                    System.exit(0); // Exit if the user wins
                }
            } else { // 1 Player Mode
                if (counter == onePlayerWord.length()) { // check if all the letters have been guessed
                    input.showMessageDialog(null, "You have guessed it right!");
                    System.exit(0); // Exit if the user wins
                }
            }
        } else { // Show the amount of guesses they have every incorrect guess
            showGuessedLetters(guess);
            totalGuesses--;
            incorrectGuesses = 6 - totalGuesses;
            amountOfGuesses.setText("Guesses left: " + totalGuesses);
            if (incorrectGuesses >= 6) {
                repaint();
                SwingUtilities.invokeLater(() -> { // method to ensure body part is drawn before program terminates
                    JOptionPane.showMessageDialog(null, "Game Over!");
                    System.exit(0);
                });
            }
            repaint();
        }
    }

    // Listener for exit button
    public class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    }

    // Key listener to get the user input from the keyboard
    public class KeyTracker implements KeyListener {

        @Override
        public void keyTyped(KeyEvent e) {
            char guess = Character.toLowerCase(e.getKeyChar());
            if (Character.isLetter(guess) && !guessedLetter.contains(guess)) {
                checkGuess(guess);
            }
            Hangman.this.repaint();
        }

        @Override
        public void keyPressed(KeyEvent e) {
            // TODO Auto-generated method stub
        }

        @Override
        public void keyReleased(KeyEvent e) {
            // TODO Auto-generated method stub
        }
    }

    // Draw the gallows and body parts based on incorrect guesses
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2d = (Graphics2D) g;
        super.paintComponent(g);

        if (incorrectGuesses >= 1)
            kafa.draw(g);
        if (incorrectGuesses >= 2)
            vucut.draw(g);
        if (incorrectGuesses >= 3)
            solkol.draw(g);
        if (incorrectGuesses >= 4)
            sagkol.draw(g);
        if (incorrectGuesses >= 5)
            solbacak.draw(g);
        if (incorrectGuesses >= 6)
            sagbacak.draw(g);

        // Draw the Gallow
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(150, 250, 150, 800);
        g2d.drawLine(100, 250, 400, 250);
        g2d.drawLine(400, 250, 400, 300);
        g2d.drawLine(200, 250, 150, 300);

        g2d.setStroke(new BasicStroke(5));
        g2d.setColor(Color.GRAY);
        g2d.drawLine(850, 0, 850, 1400);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(100, 800, 200, 800);

    }

}
