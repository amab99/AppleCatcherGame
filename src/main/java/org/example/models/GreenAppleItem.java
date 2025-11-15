package org.example.models;

/**
 * Public class that extends GameItems class.
 * This class represents the green apple item in the game.
 * @author amab99
 */
public class GreenAppleItem extends GameItems {

    /**
     * Public class constructor that resets the green apple's position.
     */
    public GreenAppleItem() {
        resetItemsPosition();
    }

    /**
     * {@inheritDoc}
     * Public method that get the score value associated with collecting a green apple.
     * @return The score value for collecting a green apple, (2 points).
     */
    @Override
    public int getScore() {
        return 2;
    }

    /**
     * {@inheritDoc}
     * Method that notifies the observers about the current green apple's position
     */
    @Override
    void notifyPositionToObservers() {
        notifyObservers(GameEnum.GREEN_APPLE);
    }
}
