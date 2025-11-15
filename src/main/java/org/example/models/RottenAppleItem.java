package org.example.models;

/**
 * Public class that extends GameItems class.
 * This class represents the rotten apple item in the game.
 * @author amab99
 */
public class RottenAppleItem extends GameItems {

    /**
     * Public class constructor that resets the rotten apple's position.
     */
    public RottenAppleItem() {
        resetItemsPosition();
    }

    /**
     * {@inheritDoc}
     * Public method that get the score value associated with collecting a rotten apple.
     * @return The score value for collecting a rotten apple, (-1 point).
     */
    @Override
    public int getScore() {
        return -1;
    }

    /**
     * {@inheritDoc}
     * Method that notifies the observers about the current rotten apple's position
     */
    @Override
    void notifyPositionToObservers() {
        notifyObservers(GameEnum.ROTTEN_APPLE);
    }
}
