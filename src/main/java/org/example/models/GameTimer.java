package org.example.models;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Public class GameTimer implements Observable, represents the game timer that is used to track
 * the timer of the game and include method to notify the observers about the change of the timer
 * @author amab99
 */
public class GameTimer implements Observable {
    private final List<Observer> observers = new ArrayList<>(); // List of observers
    private int remainingTime; // The remaining time on the game timer
    private ScheduledExecutorService scheduledExecutorService; // Scheduled executor service used for managing the timer

    /**
     * Public synchronized method to add observer to the list of observers
     * @param observer The observer added
     */
    public synchronized void addObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Public synchronized method to notify the observers about the change of the timer
     * @param arg object containing information about the timer changes
     */
    public synchronized void notifyObservers(Object arg) {
        for (Observer observer : observers) {
            observer.update(this, arg);
        }
    }

    /**
     * Public method get the remaining game timer
     * @return The remaining game time
     */
    public int getRemainingTime() {
        return remainingTime;
    }

    /**
     * Public method used to start the game timer in initial duration of 20 seconds.
     * This method notifies the observer every second about the remaining game time if the time is not 0 .
     */
    public void startGameTimer() {
        remainingTime = 20; // Initial of the game timer in seconds

        // Creating a single thread scheduled executor service
        scheduledExecutorService = Executors.newScheduledThreadPool(1);

        // Schedule to run every 1 second
        scheduledExecutorService.scheduleAtFixedRate(() -> {
            if (remainingTime != 0) { //If the game timer is grater than 0
                remainingTime--; // Decrease the time with one second
                notifyObservers(GameEnum.GAME_TIMER); // Notify the observers about the updated time
            } else {
                stopGameTimer();
            }
        }, 0, 1, TimeUnit.SECONDS);

    }

    /**
     * Public method used to stop the game timer, it shut down the scheduled executor service
     */
    public void stopGameTimer() {
        scheduledExecutorService.shutdownNow();
    }

    /**
     * Public method to get the scheduled executor service
     * @return The scheduled executor service used to manage the game timer
     */
    public ScheduledExecutorService getExecutorService() {
        return scheduledExecutorService;
    }
}
