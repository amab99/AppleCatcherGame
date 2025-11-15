package org.example.models;

import java.util.Random;

/**
 * Public class ItemsFactory that is responsible for creating the game items by using Factory design Pattern.
 * @author amab99
 */
public class ItemsFactory {
    private static final Random random = new Random(); // Used to generate random items
    private static final int MIN_RANDOM_NUM = 0; // The minimum random number
    private static final int MAX_RANDOM_NUM = 100; // The maximum random number

    /**
     * Public static method used to create a random game item (a red apple or green apple or a bomb) based on the specified probability.
     * This method generates a random number between 0 and 100, if the generated number is less than 45 then it returns a red apple object,
     * if random number between 45 and 75 return a green apple object, if grater than 75 it returns a rotten apple object.
     * There is 75% chance to get a red or green apple than a rotten apple in the game.
     * @return A randomly generated game item.
     */
    public static GameItems createItem(){

        // Generate random number between 0 and 100
        int random = generateRandomNumber(MIN_RANDOM_NUM,MAX_RANDOM_NUM);

        // Check if generated number is less than 45 (45%)
        if (random < 45)
            return new RedAppleItem(); // if less than 45, Return a red apple object
        else if (random < 75 )
            return new GreenAppleItem(); // If less than 75 and grater than 45, return green apple object (30%)
        else
            return new RottenAppleItem(); // Else if between 75 and 100 then return a rotten apple object (25%)
    }

    /**
     * Method to generate random number between the interval min and max value.
     * @param min The minimum value
     * @param max The maximum value
     * @return Random number between the interval minimum and maximum value
     */
    private static int generateRandomNumber(int min, int max){
        return random.nextInt(max - min + 1) + min;
    }
}
