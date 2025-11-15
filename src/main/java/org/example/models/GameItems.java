package org.example.models;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Public abstract class GameItems implements Observable. This class represents the items in the game.
 * This class have methods manages start falling item and method to notify the observers about the item's position in the frame.
 * This class also have method to manage the sound played when an item is cached in the game and to reset the item position.
 * @author amab99
 */
public abstract class GameItems implements Observable {
    private final List<Observer> observers = new ArrayList<>(); // List of observers
    private static final Random random = new Random(); // Used to generate random values
    private int itemsXPosition; // The X-coordinate of the item's position
    private int itemsYPosition; // The Y-coordinate of the item's position
    private int fallingSpeed; // The falling speed of the items
    private static final String CATCH_GOOD_APPLE_SOUND = "success.wav"; // Sounds for catch red or green apples
    private static final String CATCH_ROTTEN_APPLE_SOUND = "loose_point.wav"; // Sounds for catch rotten apples

    /**
     * Public synchronized method to add observer to the list of observers
     * @param observer The observer added
     */
    public synchronized void addObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Public synchronized method to notify the observers about the items position
     * @param arg object containing information about the falling items positions
     */
    public synchronized void notifyObservers(Object arg) {
        for (Observer observer : observers) {
            observer.update(this, arg);
        }
    }

    /**
     * Abstract method used to get the score of the items
     * The score value for collecting a red apple is +1 point.
     * The score value for collecting a green apple is +2 points.
     * The score value for collecting a rotted apple is -1 point.
     * @return The score values for the item
     */
    abstract int getScore();

    /**
     * Public method to get the x-coordinate position of the item
     * @return The x-coordinate position of the item
     */
    public int getItemsXPosition() {
        return itemsXPosition;
    }

    /**
     * Public method to get the y-coordinate position of the item
     * @return The y-coordinate position of the item
     */
    public int getItemsYPosition() {
        return itemsYPosition;
    }

    /**
     * Public method used to make the items fall in the game.
     * This method gives the items falling delay 5 seconds and catches InterruptedException.
     */
    public void startFallingItem(){
        while (true) {
            itemsYPosition += 5;
            notifyPositionToObservers();
            try {
                Thread.sleep(fallingSpeed);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Public method used to play sound when catch items in the game.
     * The red apples and green apples have the same sound and the rotten apple have a unique sound.
     * @param o The object
     */
    public void playCatchSound(Object o) {
        try {
            InputStream sound;
            if (o instanceof RedAppleItem) {
                sound = getClass().getClassLoader().getResourceAsStream(CATCH_GOOD_APPLE_SOUND);
            } else if (o instanceof GreenAppleItem) {
                sound = getClass().getClassLoader().getResourceAsStream(CATCH_GOOD_APPLE_SOUND);
            } else if (o instanceof RottenAppleItem) {
                sound = getClass().getClassLoader().getResourceAsStream(CATCH_ROTTEN_APPLE_SOUND);
            } else {
                return;
            }

            // Get a clip from the AudioSystem
            Clip clip = AudioSystem.getClip();

            // Create an AudioInputStream from the buffered input stream
            assert sound != null;
            AudioInputStream ais = AudioSystem.getAudioInputStream(new BufferedInputStream(sound));
            clip.open(ais);

            clip.start(); // start the music

        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            System.err.println("ERROR: Can't play the sound file"); // Print exception msg
            e.printStackTrace();
        }
    }

    /**
     * Public method used to reset the items position in the game
     * This method notifies the observer about the items updated position.
     */
    public void resetItemsPosition() {
        fallingSpeed = 40;
        itemsXPosition = generateRandomNumber(50, 750);
        itemsYPosition = 0;
        notifyPositionToObservers();
    }

    /**
     * Method to generate random number between the interval min and max value.
     * @param min The minimum value
     * @param max The maximum value
     * @return Random number between the interval minimum and maximum value
     */
    private int generateRandomNumber(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * Abstract method that notifies the observers about the current item's position
     */
    abstract void notifyPositionToObservers();
}
