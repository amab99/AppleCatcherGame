package org.example.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Public class Basket implements Observable that represents the basket that the player in the game controls and moves to catch the apples in the game.
 * @author amab99
 */
public class Basket implements Observable {
    private final List<Observer> observers = new ArrayList<>(); // List of observers
    private int basketPosition; // The current position of the basket
    private int score; // The score in the game.
    private static final int MOVEMENT_SPEED = 15; // The basket movement speed

    /**
     * Public class constructor that initialize the basket's initial position.
     * @param basketPosition the initial basket position
     */
    public Basket(int basketPosition) {
        this.basketPosition = basketPosition;
    }

    /**
     * Public synchronized method to add observer to the list of observers
     * @param observer The observer added
     */
    public synchronized void addObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Public synchronized method to notify the observers about the change of the basket
     * @param arg object containing information about the basket changes
     */
    public synchronized void notifyObservers(Object arg) {
        for (Observer observer : observers) {
            observer.update(this, arg);
        }
    }

    /**
     * Public method to get the basket position
     * @return The current basket position
     */
    public int getBasketPosition() {
        return basketPosition;
    }

    /**
     * Public method to get the score
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Public method to update the score and notify the observers about the caught of the items score
     * @param item The apple item that is caught
     */
    public void caughtItem(GameItems item) {
        // Update the score
        score += item.getScore();
        // Notify the observers about caught of item score
        notifyObservers(GameEnum.SCORE);
    }

    /**
     * Public method to move the basket to the right.
     * This method notifies the observer about the basket new position.
     */
    public void moveBasketRight() {
        // Calculate the new position when moving the basket right
        basketPosition = Math.min(getBasketPosition() + MOVEMENT_SPEED, 700);
        // Notify the observers about the new position of the basket
        notifyObservers(GameEnum.BASKET);
    }

    /**
     * Public method to move the basket to the left.
     * This method notifies the observer about the basket new position.
     */
    public void moveBasketLeft() {
        // Calculate the new position when moving the basket left
        basketPosition = Math.max(getBasketPosition() - MOVEMENT_SPEED, 0);
        // Notify the observers about the new position of the basket
        notifyObservers(GameEnum.BASKET);
    }
}

