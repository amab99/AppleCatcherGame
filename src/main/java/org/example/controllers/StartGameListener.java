package org.example.controllers;

import org.example.views.GameView;
import org.example.views.StartGameMenu;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Public class implements Action listener for opening the game view.
 * This listener is triggered when click the start Button.
 * @author amab99
 */
public class StartGameListener implements ActionListener {
    private final GameView gameView; // Shared member for east access
    private final Controller controller; // Shared member for east access
    private final StartGameMenu startGameMenu; // Shared member for east access

    /**
     * Class constructor that initialize the GameView, StartGameMenu, and Controller classes
     * @param gameView The main game view
     * @param startGameMenu The start menu view of the game
     * @param controller The controller of the game
     */
    public StartGameListener(GameView gameView, StartGameMenu startGameMenu, Controller controller) {
        this.controller  = controller;
        this.gameView = gameView;
        this.startGameMenu = startGameMenu;
    }

    /**
     * {@inheritDoc}
     * Method to get the player name from the text field and start the game.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        // The player name from the text field
        String playerName = startGameMenu.getPlayerTextField();

        // If the text field is not empty and the player have written the name
        // then start the game and open the game view.
        if(!playerName.trim().isEmpty()) {
            controller.startGame(playerName);
            startGameMenu.setVisible(false);
            gameView.setVisible(true);
        } else {
            // Else display an option dialog with the message
            JOptionPane.showOptionDialog(null, "Please enter a name", "Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE, null, null, null);
        }
    }
}
