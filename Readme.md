# Number Guessing Game (Java)

A simple console-based Java game where the computer picks a random number between **1 and 100**, and the player guesses until they find the correct number.

## Features
* Generates a random secret number from `1` to `100`.
* Provides feedback (`Too high!` or `Too low!`) after each guess.
* Tracks and displays the total number of attempts once you win.

## Prerequisites
* **Java Development Kit (JDK)** 8 or higher installed on your system.

## How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd AscentLabs_Java_Task1
   ```

2. **Compile the Java program:**
   ```bash
   javac NumberGuessingGame.java
   ```

3. **Run the program:**
   ```bash
   java NumberGuessingGame
   ```

## Example Output
```text
I'm thinking of a number between 1 and 100.
Enter your guess: 50
Too high!
Enter your guess: 25
Too low!
Enter your guess: 37
Correct! You got it in 3 attempts.
```
