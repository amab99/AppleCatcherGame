package org.example.controllers;

import org.example.models.*;
import org.example.views.*;

import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

import static java.awt.Font.MONOSPACED;

/**
 * Public class 'Controller' that implements Observer and CustomPainter. This class represents the controller in the game.
 * This class manages the control of the game logic and communication between the game model and the views in the game.
 * This class checks when the position of the basket or other elements such as the timer or the player's score
 * or the position of the objects were updated in the model and creating/writing into the file.
 * @author amab99
 */
public class Controller implements Observer, CustomPainter {

    private final Map<GameItems, Point> position = new HashMap<>(); // Stores the positions of the game items.
    private final GameModel gameModel; // Shared member represents the game model
    private final GameView gameView; // Shared member represents the game view
    private final StartGameMenu startGameMenu; // Shared member represents the start game menu
    private final ScoresView scoresView;  // Shared member represents the scores view
    private Image redApple; // The image that represent the red apple
    private Image greenApple; // The image that represent the green apple
    private Image rottenApple; // The image that represent the rotten apple
    private static final String RED_APPLE = "appleImg.png"; // The red apple item icon image.
    private static final String GREEN_APPLE = "green.png"; // The green apple item icon image.
    private static final String ROTTEN_APPLE = "rottenApple.png"; // The rotten apple item icon image.
    private static final String SOUND = "game_music.wav"; // The game's background sound.
    private static final String FILE_NAME = "playersScores.txt"; // The playersScores file
    private static final String DIRECTORY = "_RepoResources"; // The directory to store the file
    private static final Path FILE_PATH; // The file to store the scores.

    /**
     * Public class constructor that initialize the game model, the game view and start menu view.
     * This constructor adds the model observers and set keybindings for the game.
     * It's also responsible for adding action listeners for the buttons in the start menu view,
     * Initialize and play background sound and loading the items image's from the path.
     */
    public Controller() {
        this.gameModel = new GameModel("player");
        this.gameView = new GameView();
        this.startGameMenu = new StartGameMenu();
        this.scoresView = ScoresView.getInstance();
        this.gameView.setCustomPainter(this);

        // Initialize the add model observers method
        addModelObservers();

        // Add action listener to the show scores button.
        this.startGameMenu.ShowScoreAddButtonListener(new ShowScoreListener());
        // Add action listener to the start button.
        this.startGameMenu.StartAddButtonListener(new StartGameListener(gameView, startGameMenu, this));
        // Add action listener to the instructions button.
        this.startGameMenu.InstructionsAddButtonListener(new InstructionListener());

        // Update the scores view
        updateScoresView();
        // Create the playersScores.txt
        createFile();
        // Initialize and play background sound
        playBgSound();
        // Load the items image's from the path
        LoadItemsImg();
        // Initialize the key bindings method
        setupKeyBindings();
    }

    /**
     * Private method used to play the background sound during the game.
     */
    private void playBgSound() {

        // Get an input stream from the music file
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(SOUND);
        try {
            // Get a clip from the AudioSystem
            Clip clip = AudioSystem.getClip();

            // Create an AudioInputStream from the buffered input stream
            assert inputStream != null;
            AudioInputStream ais = AudioSystem.getAudioInputStream(new BufferedInputStream(inputStream));
            clip.open(ais);

            // Loop the background sound indefinitely
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start(); // start the music

        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            System.err.println("ERROR: Can't play the sound file"); // Print exception msg
            e.printStackTrace();
        }
    }

    /**
     * Private method used to load the images of the items in the game.
     * @throws RuntimeException if error when loading the images
     */
    private void LoadItemsImg(){
        try {
            redApple = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(RED_APPLE)));
            greenApple = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(GREEN_APPLE)));
            rottenApple = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(ROTTEN_APPLE)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Private method to set key bindings for the game panel.
     * If the player press left narrow key then the basket is moved left in the panel.
     * If the player press right narrow key then the basket is moved right in the panel.
     */
    private void setupKeyBindings() {
        // Get the input map for the game panel when it's in focused window.
        gameView.getAppleCatcherPanel().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                // Associate the left arrow key press with the identifier "leftArrow".
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "leftArrow");
        // Get the action map for the game panel in the game view
        gameView.getAppleCatcherPanel().getActionMap().put("leftArrow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameModel.getPlayer().getBasket().moveBasketLeft(); // move the basket left in the panel when the player press on left narrow key
            }
        });

        // Get the input map for the game panel when it's in focused window.
        gameView.getAppleCatcherPanel().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                // Associate the right arrow key press with the identifier "rightArrow".
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "rightArrow");
        gameView.getAppleCatcherPanel().getActionMap().put("rightArrow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameModel.getPlayer().getBasket().moveBasketRight(); // move the basket right in the panel when the player press on right narrow key
            }
        });
    }

    /**
     * Private method that is responsible for drawing the background image, the basket, the items the player score and time on the view.
     * It's also responsible for retrieve the x and y-coordinate of the current item's position from the map and drawing the game's items.
     * @param g the Graphics object
     */
    private void drawItems(final Graphics g) {

        // Draw the background and the basket image's in the panel.
        g.drawImage(gameView.getBackgroundImg().getImage(), 0, 0, gameView.getWidth(), gameView.getHeight(), gameView);
        g.drawImage(gameView.getBasketImg().getImage(), gameView.getBasketPosition(), 400, 100, 200, gameView);

        // Set the color and the font of the text
        g.setColor(Color.BLACK);
        g.setFont(new Font(MONOSPACED, Font.BOLD, 20));

        // Draw strings for the score and the time
        g.drawString("Score: " + gameView.getPlayerScore(), 260, 25);
        g.drawString("time: " + gameView.getGameTimer(), 425, 25);

        for (GameItems item : position.keySet()) {
            // Retrieve the x and y-coordinate of the current item's position from the map
            int x = position.get(item).x;
            int y = position.get(item).y;

            // Draw the red apple, green apple and the rotten apple images to the game
            if (item instanceof RedAppleItem) {
                g.drawImage(redApple, x, y, 50, 50, null);
            } else if (item instanceof GreenAppleItem) {
                g.drawImage(greenApple, x, y,65,55,null);
            } else if (item instanceof RottenAppleItem){
                g.drawImage(rottenApple, x, y, 50, 50, null);
            }
        }
    }

    /**
     * {@inheritDoc}
     * public method that is responsible for render the background image, the basket,
     * the apples and the items the player score and time on the view.
     * @param g the Graphics objects
     */
    @Override
    public void paintComponent(final Graphics g) {
        drawItems(g);
    }

    /**
     * Private method to get the items position from the map
     * @return the item's position
     */
    private Map<GameItems, Point> getPosition() {
        return position;
    }

    /**
     * Private method used to get the game model.
     * @return An instance of the game model
     */
    private GameModel getGameModel() {
        return gameModel;
    }

    /**
     * Private method to add observers to the elements in the game model.
     */
    private void addModelObservers() {

        for (GameItems theItems : this.gameModel.getItemsPool().getTheItemsPool()) {
            theItems.addObserver(this);
        }

        this.gameModel.getGameTimer().addObserver(this);
        this.gameModel.getPlayer().getBasket().addObserver(this);
    }

    /**
     * Private method used to handle the items notifications.
     * It updates the items position and handle the item interaction
     * @param o the object represents the item (red, green or rotten apples).
     * @param arg The items notification
     */
    private void handleItemNotifications(Object o, Object arg) {

        GameItems item;

        // Check and handle items notification
        switch ((GameEnum) arg){
            case RED_APPLE:
                item = (RedAppleItem) o;
                break;
            case GREEN_APPLE:
                item = (GreenAppleItem) o;
                break;
            case ROTTEN_APPLE:
                item = (RottenAppleItem) o;
                break;
            default:
                return;
        }

        // Update the items position
        updateItemPosition(item);
        // Handle the item interactions
        handleItemInteractions(item);
    }

    /**
     * Private method to update the position of the items (red, green and rotten apples) in the map,
     * and update the game view with the item position.
     * @param item The item to update
     */
    private void updateItemPosition(GameItems item) {
        position.put(item, new Point(item.getItemsXPosition(), item.getItemsYPosition()));
        gameView.repaint();  // Trigger repaint in the view
    }

    /**
     * Private method used to handle the item interactions.
     * @param item The item to be handled
     */
    private void handleItemInteractions(GameItems item) {
        int yPosition = item.getItemsYPosition(); // get the items y-coordinate position
        int xPosition = item.getItemsXPosition(); // get the items x-coordinate position
        int basketPosition = gameModel.getPlayer().getBasket().getBasketPosition(); // get the baskets position

        // Check if the item position is between y-coordinate 490 and 550 and the item is caught by the basket
        if (yPosition >= 490 && yPosition <= 550 && xPosition >= basketPosition && xPosition <= basketPosition + 100){
            gameModel.getPlayer().getBasket().caughtItem(item); // update the score with the coughed item
            item.resetItemsPosition(); // Reset item position
            gameModel.getItemsPool().executeFallingItem(item); // execute the item's falling action
            item.playCatchSound(item); // play sound when catch item
        } else if (yPosition > 600){
            item.resetItemsPosition();  // Reset the item position
            gameModel.getItemsPool().executeFallingItem(item); // execute the item's falling action
        }
    }

    /**
     * Private method used to handle the game timer notification.
     * This method updates the game view with the remaining game time.
     * @param arg The notification
     */
    private void handleGameTimerNotifications(Object arg) {
        // Check if the argument is related to the game timer
        if (arg == GameEnum.GAME_TIMER) {
            updateGameTimer(); // update the game timer
        }
    }

    /**
     * Private method used to update the scores view with the player's data.
     * This method uses SwingUtilities.invokeLater() to schedule the update
     * of the view in a thread-safe manner.
     */
    private void updateScoresView() {
        Object[][] data = readFromFile();
        SwingUtilities.invokeLater(() -> scoresView.setData(data));
    }

    /**
     * Private method called when the game is over.
     * This method save the player score to the txt file,
     * resets the game view and displays the gameOver view.
     * This method gives also listeners to the buttons.
     */
    private void gameOver() {
        this.saveScoreToFile();
        updateScoresView();
        this.stop();
        gameView.reset();
        this.getPosition().clear();
        int score = this.getGameModel().getPlayer().getBasket().getScore();
        GameOverView gameOver = new GameOverView(score);
        // Add actionListener to the exit and show scores buttons
        gameOver.addExitGameListener(new ExitGameListener());
        gameOver.addShowScoresListener(new ShowScoreListener());
        gameOver.setVisible(true);
    }

    /**
     * Private method used to update the game timer in the game panel
     * and end the game if the timer reach zero.
     */
    private void updateGameTimer(){

        // get the remaining time
        int remainingTime = gameModel.getGameTimer().getRemainingTime();
        // Update the game timer in the game panel
        gameView.updateTimer(remainingTime);

        // If the game timer reach 0
        if (remainingTime == 0) {
            this.gameOver(); // End the game
            // Shutdown item pool and game timer executor service
            shutdownExecutors();
        }
    }

    /**
     * Private method used to shut down the item pool and game timer executor service
     */
    private void shutdownExecutors() {
        gameModel.getItemsPool().getExecutorService().shutdown();
        gameModel.getGameTimer().getExecutorService().shutdown();
    }

    /**
     * Private method used to handle the basket position and score notifications.
     * This method updates the view with the basket position and the score of the player in the game.
     * @param arg The notification
     */
    private void handleBasketNotifications(Object arg) {

        // Get the basket's position in the game
        int basketPosition = gameModel.getPlayer().getBasket().getBasketPosition();
        // Get the score
        int score = gameModel.getPlayer().getBasket().getScore();

        if (arg instanceof GameEnum gameEnum){
            switch (gameEnum){
                case BASKET:
                    // If the argument is related to the basket, update the basket position in the panel
                    gameView.updateBasketPosition(basketPosition);
                    break;
                case SCORE:
                    // If the argument is related to the score, update the score of the player in the panel
                    gameView.updateScore(score);
                    break;
                default:
            }
        }
    }

    /**
     * {@inheritDoc}
     * Public method that is called when observed object sends notification to the observer.
     * The method first checks if the observed object is an instance of the observer,
     * then it invoke the method to check and handle the notifications.
     * @param o   The observed object
     * @param arg The notification argument passed
     */
    @Override
    public void update(Object o, Object arg) {
        // Check if the observed object is an instance of GameItems model
        if (o instanceof GameItems) {
            // invoke the method to check and handle the item notifications
            handleItemNotifications(o, arg);
            // Else, check if the observed object is an instance of the GameTimer model
        }else if (o instanceof GameTimer) {
            // invoke the method to check and handle the game timer notifications
            handleGameTimerNotifications(arg);
            // Else, check if the observed object is an instance of the Basket model
        }else if (o instanceof Basket) {
            // invoke the method to check and handle the basket notifications
            handleBasketNotifications(arg);
        }
    }

    /*
      Static initializer block that assign the file path
      determined by the determineFilePath method to FILE_PATH.
     */
    static {
        FILE_PATH = determineFilePath();
    }

    /**
     * Private method that checks if the application is running from jar
     * or the IDE and determines the path of the txt file.
     * @return Path determine where the file should be stored
     * @throws RuntimeException if error when determine the file path
     */
    private static Path determineFilePath(){
        try {
            Path dir = runningFromJar() ? getJarDirPath() : getIdeDirPath();
            if (!Files.exists(dir)) {
                Files.createDirectories(dir); // Ensure the directory exists
            }
            return dir.resolve(FILE_NAME);
        }catch (IOException | URISyntaxException e){
            throw new RuntimeException("Error determining file path" + FILE_NAME, e) ;
        }
    }

    /**
     * Check if the application is running from the JAR.
     * @return true if running from jar.
     */
    private static boolean runningFromJar() {
        return Controller.class.getProtectionDomain().getCodeSource().getLocation().toString().endsWith(".jar");
    }

    /**
     * Private method used to get the JAR directory path.
     * @throws URISyntaxException if the url is not correctly formatted
     * @return The JAR directory path.
     */
    private static Path getJarDirPath() throws URISyntaxException {
        String path = Controller.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
        path = URLDecoder.decode(path, StandardCharsets.UTF_8);
        if (path.startsWith("/") && System.getProperty("os.name").toLowerCase().contains("windows")) {
            path = path.substring(1);
        }
        return Paths.get(path).getParent().resolve(DIRECTORY);
    }

    /**
     * Private method used to get the IDE directory path.
     * @throws IOException if error occurs
     * @return The ide directory path.
     */
    private static Path getIdeDirPath() throws IOException {
        Path path = Paths.get("").toAbsolutePath().resolve(DIRECTORY);
        // If the ide directory does not exist, create it
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
        return path;
    }

    /**
     * Private method to create the file if it does not exist in the path.
     * Throws exception if error accords when creating the file.
     * @throws RuntimeException if error when creating the file
     */
    private void createFile() {
        if (!Files.exists(FILE_PATH)) {
            try (InputStream resourceStream = getClass().getResourceAsStream(FILE_NAME)) {
                if (resourceStream == null) {
                    throw new IOException("The file " + FILE_NAME + " is found");
                }
                Files.copy(resourceStream, FILE_PATH);
            } catch (IOException e) {
                throw new RuntimeException("Error creating the file: " + FILE_PATH, e);
            }
        }
    }

    /**
     * Private method to read the players scores from the txt-file and sorts
     * them in descending order based on the scores using Streams-API.
     * @return two-dimensional array that contains the players score data.
     */
    private Object[][] readFromFile() {

        Path filePath = determineFilePath();

        try {
            // Check if the file exists, if not, create a new file
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }

            // Obtain a Stream of lines from the file with the scores
            try (Stream<String> lines = Files.lines(Paths.get(String.valueOf(FILE_PATH)))) {
                // Map each line to array of strings by splitting with ","
                Object[][] scores = lines.map((String line) -> line.split(","))
                        // Sort the resulting array based on the integer value of the second element in reverse order
                        .sorted(Comparator.comparingInt((String[] data) -> Integer.parseInt(data[1].trim())).reversed())
                        // Convert the sorted stream to a two-dimensional array of Objects
                        .toArray(Object[][]::new);
                lines.close(); // Close the stream of lines
                return scores; // Return the players score data
            } catch (IOException e) {
                e.printStackTrace(); // Handle the exception
                return new Object[0][]; // Return an empty array
            }
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception while checking existence or creating the file
        }
        return new Object[0][];
    }

    /**
     * Private method used to save the players score with the name of
     * the player and the date and time to the txt file.
     */
    private void saveScoreToFile() {
        try {

            // Create local date time
            LocalDateTime localDate = LocalDateTime.now();
            // Create DateTimeFormatter for formatting date and time
            DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm a");

            // Format the current date and time
            String currentDate = localDate.format(date);
            String currentTime = localDate.format(time);

            // Format the string include the player name, player score, date and time
            String line = gameModel.getPlayer().getPlayerName() + " , " + gameModel.getPlayer().getBasket().getScore() + " , " + currentDate + " , " + currentTime;

            // Append the new line to the file
            Files.write(FILE_PATH, (line + "\n").getBytes(), StandardOpenOption.APPEND);

        } catch (IOException e) {
            throw new RuntimeException(e); // Catch exception
        }
    }

    /**
     * Public method used to start the game.
     * @param name The player's name
     */
    public void startGame(String name) {
        gameModel.start(); // Start the item pool and game timer
        gameModel.getPlayer().setPlayerName(name); // Get and set the player name
    }

    /**
     * Private method used to end the game.
     */
    private void stop() {
        gameModel.getItemsPool().stopItemFalling(); // Stop the items pool
        gameModel.getGameTimer().stopGameTimer(); // Stop the game timer
    }

    /**
     * Public method to set the start the game menu visible when run the application
     */
    public void StartGameMenu(){
        startGameMenu.setVisible(true);
    }
}
