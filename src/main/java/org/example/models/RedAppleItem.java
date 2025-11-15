package org.example.models;

/**
 * Public class that extends GameItems class.
 * This class represents the red apple item in the game.
 * @author amab99
 */
public class RedAppleItem extends GameItems {

    /**
     * Public class constructor that resets the red apples position.
     */
    public RedAppleItem() {
        resetItemsPosition();
    }

    /**
     * {@inheritDoc}
     * Public method that get the score value associated with collecting a red apple.
     * @return The score value for collecting a red apple, (1 point).
     */
    @Override
    public int getScore() {
        return 1;
    }

    /**
     * {@inheritDoc}
     * Method that notifies the observers about the current red apple's position
     */
    @Override
    void notifyPositionToObservers() {
        notifyObservers(GameEnum.RED_APPLE);
    }
}
