package org.example.models;

/**
 * Observable interface. Classes implementing this interface to add observer to the items or basket or timer and notify the observers about the changes.
 * @author amab99
 */
public interface Observable {

    /**
     * Method is called to add observer.
     * @param observer The observer to be added
     */
    void addObserver(Observer observer);

    /**
     * Method is called to notify the observers about the change of the basket, items or timer in the game.
     * @param arg object containing information about the changes
     */
    void notifyObservers(Object arg);
}
