package org.example.views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Public class that extends GameViewTemplate. This class represents the game-over view of the Apple catcher game.
 * This fram displays when the game is over and shows a game over-text with the player score.
 * The view contains button to show the players scores, and button to exit the game.
 * @author amab99
 */
public class GameOverView extends GameViewTemplate {

    private JButton showScoresBtn; // Button to open scores view
    private JButton exitBtn; // Button to exit the game
    private JPanel mainPanel; // The main panel
    private JPanel componentPanel; // The components panel
    private JLabel gameOver; // Label for game over text
    private GridBagConstraints gbc; // A grid bag constraints
    private final int score; // The player's score

    /**
     * Class constructor, this constructor creates a gameOverView object and initializes the graphical user interface.
     * @param score the players score
     */
    public GameOverView(int score) {
        this.score = score;
        setupGameWindow();
    }

    /**
     * {@inheritDoc}
     * Method used to Initialize the components for the view.
     */
    @Override
    void createComponents() {
        // Create main panel to add the JLabel, JTextField and buttons in it
        mainPanel = new JPanel();
        // Create a panel for the components
        componentPanel = new JPanel();

        // Create JLabel with game over and JText and displaying the score
        gameOver = new JLabel("Game Over, Your score is: " + score);

        // Create JButtons to show the players scores view and to exit the game
        showScoresBtn = new JButton("Scores Table");
        exitBtn = new JButton("Exit game");
        gbc = new GridBagConstraints();
    }

    /**
     * {@inheritDoc}
     * Method used to set up the frame layout.
     */
    @Override
    void setupLayout() {
        // Set BorderLayout to the main panel
        mainPanel.setLayout(new BorderLayout());
        // Set GridBagLayout to the componentPanel
        componentPanel.setLayout(new GridBagLayout());
        gbc.insets = new Insets(10, 20, 10, 20);
    }

    /**
     * {@inheritDoc}
     * Method used to add components to the frame
     */
    @Override
    void addComponents() {
        gbc.gridy = 0;
        // Add the label, show scores button, and the exit button to the component panel.
        componentPanel.add(gameOver, gbc);
        gbc.gridy = 1;
        componentPanel.add(showScoresBtn, gbc);
        gbc.gridy = 2;
        componentPanel.add(exitBtn, gbc);
        // Add the componentPanel to the center of the panel
        mainPanel.add(componentPanel, BorderLayout.CENTER);
        this.getContentPane().add(mainPanel);
    }

    /**
     * {@inheritDoc}
     * Method used to set up properties to the frame.
     */
    @Override
    void setupProperties() {
        Dimension dimension = new Dimension(120, 30);
        showScoresBtn.setPreferredSize(dimension);
        exitBtn.setPreferredSize(dimension);

        // Set background color to the component panel
        componentPanel.setBackground(new Color(102,51,0));
        gameOver.setForeground(Color.white); // Set foreground color to the label text
        gameOver.setFont(new Font("Arial", Font.BOLD, 20)); // Set font to the label text

        // Set the title of the frame
        setTitle("Game Over");
        // Set the size of the JFrame
        setSize(450, 300);
        // To exit the application when click close
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Set the frame to the middle of the screen
        setResizable(false); // Set the frame to not resizable
    }

    /**
     * Public method to add action listener to the show scores button.
     * @param listener the action listener added
     */
    public void addShowScoresListener(ActionListener listener){
        showScoresBtn.addActionListener(listener);
    }

    /**
     * Public method to add action listener to the exit game button.
     * @param listener the action listener added
     */
    public void addExitGameListener(ActionListener listener){
        exitBtn.addActionListener(listener);
    }
}