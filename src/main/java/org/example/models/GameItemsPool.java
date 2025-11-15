package org.example.models;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Public class 'GameItemsPool' that represents the pool of the items in the game (good apples and rotten apple) and manage the items falling schedule in the game.
 * @author amab99
 */
public class GameItemsPool {
    private LinkedBlockingQueue<GameItems> theItemsPool; // Queue to hold the items in the game
    private ScheduledExecutorService scheduledExecutorService; // Scheduled executor service used for managing the items in the pool
    private final int itemsPoolSize;  // The size of the items pool

    /**
     * Public class constructor that initialize items pool size,
     * and generate the pool with the initial items
     * @param itemsPoolSize The items pool size
     */
    public GameItemsPool(int itemsPoolSize) {
        this.itemsPoolSize = itemsPoolSize;
        generatePoolItems(itemsPoolSize);
    }

    /**
     * Public method to get the collection of the items in the pool
     * @return The items pool
     */
    public LinkedBlockingQueue<GameItems> getTheItemsPool() {
        return theItemsPool;
    }

    /**
     * Public method to get the scheduled executor service.
     * @return The scheduled executor service used to manage the falling of the items
     */
    public ScheduledExecutorService getExecutorService() {
        return scheduledExecutorService;
    }

    /**
     * Private method used to generate the pool with items.
     * This method uses Stream API.
     * @param itemsPoolSize The items pool size
     */
    private void generatePoolItems(int itemsPoolSize){
        // Use Stream API to generate the game items and collect them into a LinkedBlockQueue,
        // generates items using ItemsFactory::createItem
        theItemsPool = Stream.generate(ItemsFactory::createItem)
                // Limit the stream to the items pool size
                .limit(itemsPoolSize)
                // Collect the game items into a LinkedBlockingQueue
                .collect(Collectors.toCollection(LinkedBlockingQueue::new));
    }

    /**
     * Public method used to start the item's falling in a separate thread.
     * @param theItem The item that is scheduled to be falling
     */
    public void executeFallingItem(GameItems theItem){
        scheduledExecutorService.execute(() -> {
            try {
                theItem.startFallingItem(); // call the fall method to make the item (red apples or green or rotten apple) fall
            } catch (RuntimeException e){
                e.printStackTrace(); // Handle runtime exception
            }
        });
    }

    /**
     * Public method used to schedule falling items in the game,
     * the items is falling with a delay of 1 second between each others.
     * This method uses Stream API.
     */
    public void scheduleFallingItems() {

        // Create scheduled Executor Service with the items pool size
        scheduledExecutorService = Executors.newScheduledThreadPool(itemsPoolSize);

        // Creating new items list arraylist
        List<GameItems> itemList = new ArrayList<>(theItemsPool);

        // Iterate over the items in the pool and schedule them with a delay based on their index
        IntStream.range(0, itemsPoolSize)
                .forEach(i -> {
                    GameItems item = itemList.get(i);
                    int delay = i * 1000;
                    // Schedule the execution of the falling item with the delay of 1 second
                    scheduledExecutorService.schedule(() -> executeFallingItem(item), delay, TimeUnit.MILLISECONDS);
                });
    }

    /**
     * Public method used to stop the item falling and shut down
     * the executor service when the game is end.
     */
    public void stopItemFalling() {
        scheduledExecutorService.shutdownNow();
    }
}