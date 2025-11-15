package org.example.models;

/**
 * Public class that represents the game model.
 * This game model takes care of managing the player in the game,
 * the items pool, the game timer, and the start of the game.
 * @author amab99
 */
public class GameModel {
    private final GamePlayer gamePlayer; // The player in the game
    private final GameItemsPool itemsPool; // The game's items pool
    private final GameTimer gameTimer; // The game timer

    /**
     * Public class constructor that initialize the player name, the game timer,
     * and the items pool with size of 15,
     * @param name The player name
     */
    public GameModel(String name) {
        gamePlayer = new GamePlayer(name);
        gameTimer = new GameTimer();
        itemsPool = new GameItemsPool(15);
    }

    /**
     * Public method used to get the player of the game.
     * @return the player
     */
    public GamePlayer getPlayer() {
        return gamePlayer;
    }

    /**
     * Public method used to get the items pool in the game
     * @return the items pool
     */
    public GameItemsPool getItemsPool() {
        return itemsPool;
    }


    /**
     * Public method used to get the time of the game
     * @return the game timer
     */
    public GameTimer getGameTimer() {
        return gameTimer;
    }

    /**
     * Public method used to start the game by start the game timer and the items Pool schedule.
     */
    public void start() {
        itemsPool.scheduleFallingItems();
        gameTimer.startGameTimer();
    }
}

