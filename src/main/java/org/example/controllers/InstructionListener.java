package org.example.controllers;

import org.example.views.InstructionsView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Public class implements Action listener for opening the instructions view.
 * This listener is triggered when click the instructions Button.
 * @author amab99
 */
public class InstructionListener implements ActionListener {

    /**
     * {@inheritDoc}
     * Method to creates new object of the instructionsView and set the view to visible.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        InstructionsView instructionsView = new InstructionsView();
        instructionsView.setVisible(true);
    }
}
