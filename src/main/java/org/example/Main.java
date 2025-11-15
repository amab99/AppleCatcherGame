package org.example;

import org.example.controllers.Controller;
import javax.swing.SwingUtilities;

/**
 * The main starting point for the Apple catcher gam. This class initializes the Controller class.
 * @author amab99
 */
public final class Main {
    /**
     * Private Constructor to prevent instantiation of the utility class
     */
    private Main() { // Utility classes should not have a public or default constructor
        throw new IllegalStateException("Utility class");
    }

    /**
     * Main method that initializes the Controller class and start the game.
     * @param args command arguments.
     */
    public static void main(final String... args) {
        SwingUtilities.invokeLater(() ->
                new Controller().StartGameMenu());
    }
}