package org.example.views;

import javax.swing.*;
import java.awt.*;

/**
 * Public class that extends GameViewTemplate. This class represents a view with text area containing instructions of the game.
 * @author amab99
 */
public class InstructionsView extends GameViewTemplate {

    private TextArea instructions; // Text area

    /**
     * Class constructor that initializes the UI with the text area with instructions to the game.
     */
    public InstructionsView() {
        setupGameWindow();
    }

    /**
     * {@inheritDoc}
     * Method used to Initialize the components for the game.
     */
    @Override
    void createComponents(){
        // Create JText area with the instructions to the game
        instructions = new TextArea("""
                Welcome to Apple Catcher Game!\s
                 Below you see the Game Instructions:
                
                   - Type your name and then click on "start game" button to start the game.\s
                   - Catch falling apples with the basket to score points.
                   - Use the Right/Left Arrow Keys to move the basket.
                   - Good apples and rotted apples fall randomly. \040
                   - Catch the red apple to increase your score with 1 point. \040
                   - Catch the green apple to increase your score with 2 points.\s
                   - If you catch a rotted apple then your score will decrease with 1 point.
                   - You have 20 seconds to catch apples.
                   - Game ends when the timer hits zero.
                   - Your final score will be displayed on the game over view when the game ends.
                   - Press on the button "score table" to show the scores for all the players, \040
                   you can also search for a specific player.
                   - press on "exit game" button to exit the game
                """);

        // Make the text area not editable
        instructions.setEditable(false);
    }

    /**
     * {@inheritDoc}
     * Method used to set up the frame layout.
     */
    @Override
    void setupLayout(){
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
    }

    /**
     * {@inheritDoc}
     * Method used to add components to the frame
     */
    @Override
    void addComponents() {
        // Add the Text area to the frame
        add(instructions);
    }

    /**
     * {@inheritDoc}
     * Method used to set up properties to the frame.
     */
    @Override
    void setupProperties() {
        setTitle("Game Instructions");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Define the frame width
        int FRAME_WIDTH = 500;
        // Define the frame height
        int FRAME_HEIGHT = 300;
        setSize(FRAME_WIDTH, FRAME_HEIGHT); // Set the frame size
        setLocationRelativeTo(null); // Center the frame on the screen
    }
}



