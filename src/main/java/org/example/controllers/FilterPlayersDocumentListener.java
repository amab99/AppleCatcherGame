package org.example.controllers;

import org.example.views.ScoresView;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * Public class implements DocumentListener for changes in the filter text field.
 * This listener is triggered when the user write or change text in the filter text field.
 * @author amab99
 */
public class FilterPlayersDocumentListener implements DocumentListener {

    private final ScoresView scoresView; // Shared member for easy access

    /**
     * Class constructor initialize the scores view class
     * @param scoresView the scores view
     */
    public FilterPlayersDocumentListener(ScoresView scoresView) {
        this.scoresView = scoresView;
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        filterTable();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        filterTable();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        filterTable();
    }

    /**
     * Method used to filter the players in the game based on the text written in the filter text field.
     */
    private void filterTable() {

        // Get the text from the filer field in the view
        String filterText = scoresView.getFilterTextField();
        // Get the table model from the view
        DefaultTableModel tableModel = scoresView.getTableModel();

        // Create a table row sorter for the table model
        TableRowSorter<DefaultTableModel> tableRowSorter = new TableRowSorter<>(tableModel);
        scoresView.getScoresTable().setRowSorter(tableRowSorter); // Set the table row sorter to the scores table

        // Create a row filter based on the text
        RowFilter<DefaultTableModel, Object> rowFilter = RowFilter.regexFilter("(?i)" + filterText, 0);
        tableRowSorter.setRowFilter(rowFilter); // set the row filter to the sorter
    }
}
