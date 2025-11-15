package org.example.views;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

/**
 * Public class that extends GameViewTemplate. This class represents the game's graphical user interface.
 * @author amab99
 */
public class GameView extends GameViewTemplate {

    private CustomPainter customPainter; // Shared member to the customPainter
    private ImageIcon basketImg; // The game's basket image
    private ImageIcon backgroundImg; // The game's background image
    private JPanel appleCatcherPanel; // The game's JPanel
    private static final String BACKGROUND_IMAGE = "/background.png"; // The game's background image.
    private static final String BASKET_ICON = "/basket.png"; // The basket item icon image.
    private int score; // The player's score
    private int basketPosition; // The basket's X position
    private int gameTimer; // The remaining game time

    /**
     * Class constructor, this constructor initializes and creates the game's graphical user interface
     * and setting up the required UI components and properties.
     */
    public GameView() {
        setupGameWindow();
    }

    /**
     * {@inheritDoc}
     * Method used to Initialize the components for the game view.
     */
    @Override
    void createComponents() {

        // load the background image and the basket image
        backgroundImg = new ImageIcon(Objects.requireNonNull(getClass().getResource(BACKGROUND_IMAGE)));
        basketImg = new ImageIcon(Objects.requireNonNull(getClass().getResource(BASKET_ICON)));

        // Initialize the JPanel
        appleCatcherPanel = new JPanel() {
            @Override
            protected void paintComponent(final Graphics g) {
                super.paintComponent(g);
                if (customPainter != null) {
                    customPainter.paintComponent(g);
                }
            }
        };
    }

    /**
     * {@inheritDoc}
     * Method used to set up the frame layout.
     */
    @Override
    void setupLayout(){
        this.setLayout(new BorderLayout());
    }

    /**
     * {@inheritDoc}
     * Method used to add components to the frame
     */
    @Override
    void addComponents() {
        // Add the apple Catcher panel to the center of the frame with borderLayout
        this.add(appleCatcherPanel, BorderLayout.CENTER);
    }

    /**
     * {@inheritDoc}
     * Method used to set up properties to the frame.
     */
    @Override
    void setupProperties() {
        setTitle("Apple Catcher Game");
        basketPosition = 350; // The basket's start position, in the middle of the panel
        // To exit the application when click close
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        // Set the size of the JFrame
        setSize(800, 650);
        setLocationRelativeTo(null); // Set the frame to the middle of the screen
    }

    /**
     * Public method to get the player's score in the game
     * @return the player's score
     */
    public int getPlayerScore() {
        return score;
    }

    /**
     * Public method used to set and update the player's score in the view
     * @param score The player's score
     */
    public void updateScore(int score) {
        this.score = score;
        repaint();
    }

    /**
     * Public method to get the remaining time in the game
     * @return the remaining time
     */
    public int getGameTimer() {
        return gameTimer;
    }

    /**
     * Public method used to set and update the remaining game time in the view
     * @param time The game time
     */
    public void updateTimer(int time) {
        this.gameTimer = time;
        repaint();
    }

    /**
     * Public method to get the background image in the game
     * @return the background image
     */
    public ImageIcon getBackgroundImg() {
        return backgroundImg;
    }

    /**
     * Public method to get the basket image in the game
     * @return the basket image
     */
    public ImageIcon getBasketImg() {
        return basketImg;
    }

    /**
     * Public method to get the basket's x-position in the game
     * @return the basket's position
     */
    public int getBasketPosition() {
        return basketPosition;
    }

    /**
     * Public method used to update the basket position in the panel
     * @param position The basket position
     */
    public void updateBasketPosition(int position) {
        this.basketPosition = position;
        repaint();
    }

    /**
     * Public method Retrieve the apple catcher panel component.
     * @return the apple catcher panel
     */
    public JPanel getAppleCatcherPanel() {
        return appleCatcherPanel;
    }

    /**
     * Public method to set the custom painter for the game view.
     * @param painter the CustomPainter implementation
     */
    public void setCustomPainter(final CustomPainter painter) {
        this.customPainter = painter;
    }

    /**
     * Public method used to reset the player score to zero.
     */
    public void reset() {
        score = 0;
        repaint();
    }
}