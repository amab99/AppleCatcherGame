package org.example.models;

/**
 * Observer interface. Classes implementing this interface can be notified when basket or items are updated.
 * @author amab99
 */
public interface Observer {

    /**
     * Method is called when an observed element sends a notification.
     * @param o   The observed object
     * @param arg The notification argument passed.
     */
     void update(Object o, Object arg);
}
