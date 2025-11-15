package org.example.models;

/**
 * Public class GamePlayer that represents the game player.
 * This class defines the player name and the basket that is controlled by the player in the game.
 * @author amab99
 */
public class GamePlayer {
    private String playerName; // String represents the player's name
    private static Basket basket; // The basket in the game

    /**
     * Public class creates object of the basket in the game that is controlled with the player and the player's name.
     * This constructor gives the initial basket position in the game.
     * @param playerName The player's name
     */
    public GamePlayer(String playerName) {
        this.playerName = playerName;
        basket = new Basket(350);
    }

    /**
     * Public method used to get the player's name
     * @return The player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Public method used to set the player's name of the game
     * @param playerName The set player's name
     */
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    /**
     * Public method used to get basket
     * @return The basket controlled by the player
     */
    public Basket getBasket() {
        return basket;
    }
}