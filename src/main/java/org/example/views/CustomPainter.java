package org.example.views;

import java.awt.*;

/**
 * Public interface that define a custom painting behavior that can be attached to the JPanel for
 * custom rendering. This interface will be called whenever the jPanel components needs to be rendered or updated visually.
 * @author amab99
 */
public interface CustomPainter {

    /**
     * Method to perform custom component graphics.
     * @param g the {@link Graphics} object
     */
    void paintComponent(Graphics g);
}