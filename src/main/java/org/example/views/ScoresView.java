package org.example.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Public class that extends GameViewTemplate. This class represents a view with a table containing the scores of the game players.
 * In this View there is functionality to search on a specific player name,
 * the table will be filtered and updated depending on the name that is written in the field.
 * @author amab99
 */
public class ScoresView extends GameViewTemplate {

    private JTextField filterTextField; // TextField for the search
    private JTable scoresTable; // Table to the players score
    private DefaultTableModel tableModel; // tableModel used to store the data
    private JPanel tablePanel; // JPanel to the table
    private JLabel filterLabel; // Label for the text filter
    private JPanel footerPanel; // The footer panel
    private JScrollPane scrollPane; // ScrollPane to the table
    private Container contentPane; // Container to the tablePanel
    private Object[][] data; // Array to hold the players data
    private static ScoresView INSTANCE; // Static member instance

    /**
     * Class constructor that initialize the view of the table containing
     * the table with the player's score data.
     */
    public ScoresView() {
        setupGameWindow();
    }

    /**
     * Public method to get single instance of the ScoresView
     * @return ScoresView instance
     */
    public static ScoresView getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ScoresView();
        }
        return INSTANCE;
    }

    /**
     * {@inheritDoc}
     * Method used to Initialize the components for the frame.
     */
    @Override
    void createComponents() {

        // Create inner panel to add the titleLabel and the scrollPane to it
        tablePanel = new JPanel();
        filterLabel = new JLabel("Search ");
        footerPanel = new JPanel();
        filterTextField = new JTextField(15);
        footerPanel = new JPanel();
        // Create the scores table, the scroll pane and the contentPane
        // table used to store the scores
        data = new Object[0][4]; // Adjust the number of columns as necessary

        scoresTable = createTable(data);
        scrollPane = new JScrollPane(scoresTable);
        contentPane = getContentPane();
    }

    /**
     * {@inheritDoc}
     * Method used to set up the frame layout.
     */
    @Override
    void setupLayout() {
        tablePanel.setLayout(new BorderLayout());
        // Set box layout to the footer panel
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.X_AXIS));
        footerPanel.setBorder(new EmptyBorder(2, 10, 2, 10));

    }

    /**
     * {@inheritDoc}
     * Method used to add components to the frame
     */
    @Override
    void addComponents() {
        // Add the scrollPane to the center of the tablePanel
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        // Add the footer panel  to the south of the tablePanel
        tablePanel.add(footerPanel, BorderLayout.SOUTH);
        footerPanel.add(filterLabel); // Add the filter label to the footer panel
        footerPanel.add(filterTextField); // Add the filter text field to the footer panel
        // Add the tablePanel to the contentPanel
        contentPane.add(tablePanel);
    }

    /**
     * {@inheritDoc}
     * Method used to set up properties to the frame.
     */
    @Override
    void setupProperties() {
        // Set the title of the frame
        setTitle("Scores table");
        // Set the size of the JFrame
        setSize(550, 400);
        scoresTable.setBackground(Color.LIGHT_GRAY);
        // Set the frame to not resizable
        setResizable(false);
        setLocationRelativeTo(null); // Set the frame to the middle of the screen

        // To exit the application when click close
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    /**
     * Public method to get the text in lower case from the filter text field.
     * @return The text written in the filter text field
     */
    public String getFilterTextField() {
        return filterTextField.getText().toLowerCase();
    }

    /**
     * Public method to get player's scores table
     * @return table with players score data
     */
    public JTable getScoresTable() {
        return scoresTable;
    }

    /**
     * Public method to get the table model
     * @return The table model with the stored data
     */
    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    /**
     * Public method to add document listener to the filter text field.
     * @param listener the document listener added
     */
    public void addFilterDocumentListener(DocumentListener listener){
        filterTextField.getDocument().addDocumentListener(listener);
    }

    /**
     * Private method used to create and return the JTable with
     * the column headers "Player, Score, Date, Time".
     * This method stores the player's score data in tableModel.
     * @param data The players data to store in the tableModel.
     * @return JTable object with the table model containing the score data
     */
    private JTable createTable(Object[][] data) {
        String[] headers = {"Player", "Score", "Date", "Time"};
        // Use DefaultTableModel to create a JTable
        // tableModel used to store the data
        tableModel = new DefaultTableModel(data, headers);

        // Return the table with the table model data
        return new JTable(tableModel);
    }

    /**
     * Public method to set and update the existing table model with the data
     * @param data Array with the player's data.
     * */
    public void setData(Object[][] data) {
        this.data = data;
        if (tableModel != null){
            tableModel.setRowCount(0);
            for (Object[] row : data)
                tableModel.addRow(row);
        }
    }
}
