package com.mizzalini;

import java.util.Scanner;

/**
 * Main game class that handles the game flow.
 */
public class Game {

    private final UserInterface ui;

    /**
     * Constructs a new {@code Game} instance.
     */
    public Game() {
        this.ui = new UserInterface(new Scanner(System.in));
    }

    /**
     * Starts the game by welcoming the player and initiating the game loop.
     */
    public void run() {
        ui.welcomePlayer();
        startGame();
    }

    // TODO: continue to implement
    // Note that right now, it will only suggest one word, to keep things simple
    private void startGame() {
        int numberOfGuesses = ui.getNumberOfGuesses();

        ui.print("Starting game with " + numberOfGuesses + " guesses already made...");

        // ask for each word and the results. store in the user data.
        if (numberOfGuesses > 0) {
            for (int i = 0; i < numberOfGuesses; i++) {
                switch (i) {
                    case 0:
                        ui.print("Please type your first guess: ");
                    case 1:
                        ui.print("Please type your second guess: ");
                    case 2:
                        ui.print("Please type your third guess: ");
                    case 3:
                        ui.print("Please type your fourth guess: ");
                    default:
                        ui.print("Error! Shouldn't reach here!");
                        break;
                }
            }
        }

        // suggest next word
    }
}
