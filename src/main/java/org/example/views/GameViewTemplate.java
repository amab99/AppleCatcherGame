package org.example.views;

import javax.swing.*;

/**
 * Abstract class that serves as a template for game windows.
 * This class extends {@link JFrame} and provides a structured way to create game windows
 * with a specific setup process and customizable components.
 * @author amab99
 */
public abstract class GameViewTemplate extends JFrame {

    /**
     * Main setup process that sets up the game window.
     * This method follows a series of steps that subclasses should implement.
     */
    public final void setupGameWindow() {
        createComponents();
        setupLayout();
        addComponents();
        setupProperties();
    }

    /**
     * Abstract method that is implemented by the subclasses.
     * This method is responsible to create and initialize the components to be added to the game frame.
     */
    abstract void createComponents();

    /**
     * Abstract method that is implemented by the subclasses.
     * This method is responsible to set up the layout for the game frame and it's components.
     */
    abstract void setupLayout();

    /**
     * Abstract method that is implemented by the subclasses.
     * This method is responsible to add the components to the game frame.
     */
    abstract void addComponents();

    /**
     * Abstract method that is implemented by the subclasses.
     * This method is responsible to set up the properties for the game frame and it's components.
     */
    abstract void setupProperties();
}