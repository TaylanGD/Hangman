import javax.swing.JFrame;

public class Project2Runner {
    
    /*
     * Name: <Taylan Gunesdogdu>
     * Student ID: <501312104>
     * 
     ******** Project Description ********
     * 
     * Describe in plain English the overall program/program in a paragraph or 2.
     * This program is exact same replica of the game Hangman. The user is given the
     * choice of 1 Player or 2 Player. For the 1 Player mode, the user is given a word
     * randomly from an ArrayList. In 2 Player mode, the first player is asked to
     * input a word for the second player to guess. Both modes include amount of guesses 
     * left, already guessed letters, as well as the underscores representing the word's
     * length. As the user gets it right, the underscores get updated to the correct letter.
     * If user wishes to exit the program, they have to hit the Exit Button on the bottom right.
     *
     * 
     ******** Swing Requirement ********
     * 
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least 3 unique components. Be clear to identify in what
     * files and the lines number (just the starting line is fine) that the
     * components are defined on.
     * 
     * This program satisfies the 3 unique components by using JButton, JOptionPane,
     * and JLabel. The JButton is defined in the Hangman constructor at line 55. Multiple JLabel
     * components are used for things such as textLabels(). They are declared between the lines 39 and 42 
     * and later on starting at line 68 they are added to the frame to show the user certain game displays such as 
     * amount of guesses left, the word's underscores, and already guessed letters. JLabel is also
     * used under twoPlayer() and underScores1Player() methods for adding underscores. Lastly, JOptionPane
     * is used for input and output messages. For example in userGameChoice() starting at line 243 and in twoPlayer() on line
     * 216.
     * 
     * 
     ******** 2D Graphics Requirement ********
     *
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least 1 JPanel used for drawing something. Be clear to
     * identify in what files and the line numbers that this panel is defined on.
     * 
     * Hangman class itself overrides the paintComponent() to draw both the hangman figure and the gallows, 
     * and depending on the incorrect guesses, it draws one part of the figure. All the body parts are drawn through
     * draw() methods within paintComponent(), starting at line 391.
     * 
     ******** Event Listener Requirement ********
     *
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least one ActionListener, and there is additionally at least
     * one MouseListener or ActionListener. Be clear to identify in what file
     * and the line numbers that these listeners are defined in.
     * 
     * The ActionListener is implemented in the ButtonListener at line 355 where
     * it listens for a click for the exit button and exits if clicked. 
     * Additionally, the KeyListener is implemented in the KeyTracker class at line 365
     * where it listens to the keyboard inputs from the user.
     */

     // Run the program
    public static void main(String[] args) {
        Hangman havefun = new Hangman();
    }
}

