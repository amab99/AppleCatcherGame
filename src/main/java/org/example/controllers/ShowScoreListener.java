package org.example.controllers;

import org.example.views.ScoresView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Public class implements Action listener for opening the show score view.
 * This listener is triggered when click the show Scores Button.
 * @author amab99
 */
public class ShowScoreListener implements ActionListener {

    /**
     * {@inheritDoc}
     * Method to creates new object of the ScoresView,
     * add documentation listener to the filter text field, and set the view to visible.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        ScoresView scoresView = ScoresView.getInstance();
        // Add documentation listener to the filter text field.
        scoresView.addFilterDocumentListener(new FilterPlayersDocumentListener(scoresView));
        scoresView.setVisible(true);
    }
}