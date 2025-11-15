package org.example.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Public class implements Action listener for exit the game.
 * This listener is triggered when click the exit Button.
 * @author amab99
 */
public class ExitGameListener implements ActionListener {

    /**
     * {@inheritDoc}
     * Method to exit the game.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }
}
