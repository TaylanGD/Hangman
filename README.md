# Hangman 🎮

A Java Swing implementation of the classic **Hangman** game.  
Players can guess letters to reveal a hidden word before the hangman drawing is completed.  
The game supports both **1-player mode** (random word from a list) and **2-player mode** (one player sets the word, the other guesses).

---

## ✨ Features

- **Two Game Modes**:
  - **1 Player Mode**: The program selects a random word from a built-in word list.
  - **2 Player Mode**: Player 1 enters a word for Player 2 to guess.
- **Graphical UI with Swing**:
  - Underscores displayed for each letter in the word.
  - Labels showing guessed letters and remaining attempts.
  - Incrementally drawn hangman figure with head, torso, arms, and legs.
- **Interactive Gameplay**:
  - Real-time keyboard input for guessing letters.
  - Incorrect guesses reduce attempts and draw body parts.
  - Alerts for **win** or **game over** conditions.
- **Exit Button** for quickly ending the game.

---

## 🖼️ Gameplay Preview

- Start the game by choosing **1 Player** or **2 Player**.
- In **2 Player Mode**, the first player enters a secret word.
- In **1 Player Mode**, the program selects a random word.
- Player 2 guesses letters:
  - Correct guesses reveal letters in the word.
  - Incorrect guesses reduce attempts and draw the hangman.
- The game ends when:
  - The word is guessed ✅
  - All attempts are used and the hangman is fully drawn ❌

---

## 🛠️ Technologies Used

- **Java SE 8+**
- **Swing** (`JFrame`, `JPanel`, `JLabel`, `JOptionPane`)
- **AWT** (`Graphics`, `Graphics2D` for drawing)

---

## 🚀 How to Run

1. **Clone or download** this repository.
2. Open the project in your preferred IDE (**IntelliJ IDEA, Eclipse, NetBeans, or VS Code**).
3. Compile and run the main class:

   ```bash
   javac Hangman.java
   java Hangman
   ```
4. Play the game by selecting a mode and guessing letters.

📂 Project Structure
Hangman.java        # Main class with game logic and GUI


Note: The game currently contains all logic inside one class file (Hangman.java),
with inner classes for drawing body parts (Head, Chest, LeftArm, RightArm, LeftLeg, RightLeg).

🔮 Possible Improvements

Add difficulty levels (easy/medium/hard word lists).

Enhance UI design with colors, themes, or animations.

Show hint system (e.g., reveal one random letter).

Track scoreboard across multiple rounds.

Modularize code into separate files for better maintainability.

👤 Author

Developed by Taylan Gunesdogdu
