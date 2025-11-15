package org.example.views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Public class that extends GameViewTemplate. This class represents the start menu for the Apple catcher game.
 * This view displays a text field to write the player name, button to start the game,
 * button to show the instructions of the game, and button to show the players scores table.
 * @author amab99
 */
public class StartGameMenu extends GameViewTemplate {

    private JTextField playerName; // TextField for the player name
    private JButton startBtn; // Button to start the game
    private JButton showScoresBtn; // Button to show the scores table view
    private JButton instructionsBtn; // Button to show the game instructions view
    private JPanel mainPanel; // The main panel
    private JPanel componentPanel; // Panel for the components
    private JLabel label1; // First label
    private JLabel label2; // Second label
    private JLabel label3; // Third label
    private GridBagConstraints gbc; // A grid bag constraints

    /**
     * Class constructor that constructs a StartGameMenu abject and initializes the user interface components.
     */
    public StartGameMenu(){
        setupGameWindow();
    }

    /**
     * {@inheritDoc}
     * Method used to Initialize the components for the frame.
     */
    @Override
    void createComponents() {
        // Create main panel to add the JLabel, JTextField and buttons in it
        mainPanel = new JPanel();
        // Create a panel for the components
        componentPanel = new JPanel();
        // Create a grid bag constraints
        gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 20, 20, 20);

        // Create JLabel with text and JText field to enter the player name
        label1 = new JLabel("Welcome to Apple catcher game!");
        label2 = new JLabel("Click on the instructions button to read the game instructions.");
        label3 = new JLabel("Then enter your name and start the game!");
        playerName = new JTextField();

        // Create JButtons to start the game, show the instructions view and to show the players scores view
        startBtn = new JButton("Start game");
        instructionsBtn = new JButton("Game Instructions");
        showScoresBtn = new JButton("Scores table");
    }

    /**
     * {@inheritDoc}
     * Method used to set up the frame layout.
     */
    @Override
    void setupLayout() {
        mainPanel.setLayout(new BorderLayout());
        componentPanel.setLayout(new GridBagLayout());
    }

    /**
     * {@inheritDoc}
     * Method used to add components to the frame
     */
    @Override
    void addComponents() {

        // Add the labels, text field, start button, instructions button and
        // show scores button to the component panel.
        componentPanel.add(label1, gbc);
        gbc.gridy = 1;
        componentPanel.add(label2, gbc);
        gbc.gridy = 2;
        componentPanel.add(label3, gbc);
        gbc.gridy = 3;
        componentPanel.add(playerName, gbc);
        gbc.gridy = 4;
        componentPanel.add(startBtn, gbc);
        gbc.gridy = 5;
        componentPanel.add(instructionsBtn, gbc);
        gbc.gridy = 6;
        componentPanel.add(showScoresBtn, gbc);

        // Add the componentPanel to the center of the panel
        mainPanel.add(componentPanel, BorderLayout.CENTER);
        // Get the content pane of the JFrame
        Container contentPane = getContentPane();
        contentPane.add(mainPanel); // Add main panel to the contentPane
    }

    /**
     * {@inheritDoc}
     * Method used to set up properties to the frame.
     */
    @Override
    void setupProperties() {

        // Set preferred size to the components
        Dimension dimension = new Dimension(150,30);
        playerName.setPreferredSize(dimension);
        startBtn.setPreferredSize(dimension);
        instructionsBtn.setPreferredSize(dimension);
        showScoresBtn.setPreferredSize(dimension);

        // Set background color to the component panel
        componentPanel.setBackground(new Color(102,51,0));

        Font font = new Font("Arial", Font.BOLD, 15);
        // Set the properties of the Labels.
        setLabelProperties(label1, font);
        setLabelProperties(label2, font);
        setLabelProperties(label3, font);

        // Set the title of the frame
        setTitle("Apple Catch Game start menu");
        // To exit the application when click close
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        int FRAME_WIDTH = 550; // Define the frame width
        int FRAME_HEIGHT = 600; // Define the frame height
        // Set the size of the JFrame
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setLocationRelativeTo(null); // Set the frame to the middle of the screen
        setResizable(false); // Set the frame to not resizable
    }

    /**
     * Method to set the label properties
     * @param label the label to configure
     * @param font  the font to set
     */
    private void setLabelProperties(JLabel label, Font font) {
        label.setFont(font); // set the label font
        label.setForeground(Color.white); // set the label color
    }

    /**
     * Private method to get the start button
     * @return The start button
     */
    private JButton getStartButton() {
        return startBtn;
    }

    /**
     * Private method to get the button to show scores table view
     * @return The show scores button
     */
    private JButton getShowScoresButton() {
        return showScoresBtn;
    }

    /**
     * Private method to get the button to show the instructions view
     * @return The instructions button
     */
    private JButton getInstructions() {
        return instructionsBtn;
    }

    /**
     * Public method to add action listener to the start game button.
     * @param listener the action listener added
     */
    public void StartAddButtonListener(ActionListener listener) {
        getStartButton().addActionListener(listener);
    }

    /**
     * Public method to add action listener to the show score button.
     * @param listener the action listener added
     */
    public void ShowScoreAddButtonListener(ActionListener listener) {
        getShowScoresButton().addActionListener(listener);
    }

    /**
     * Public method to add action listener to the instructions button.
     * @param listener the action listener added
     */
    public void InstructionsAddButtonListener(ActionListener listener){
        getInstructions().addActionListener(listener);
    }

    /**
     * Public method to get the player name from the text field.
     * @return The player name written in the text field
     */
    public String getPlayerTextField() {
        return playerName.getText();
    }
}