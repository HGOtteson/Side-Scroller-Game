package Lab10;



/**
 * Name: Hunter Otteson
 * Student Number: 300389092
 * Date: December 7, 2026
 * Description: This is a side scroller game, using a grid for the game board.
 *              Players can use the up and down arrows, and it has a chance to
 *              enemies and treasure
 */

/**
 * Runs a simple side-scroller game on a two-dimensional grid.
 *
 * <p>Complete the marked methods and customize the game with an appropriate
 * theme, images, title, scoring system, and game-over condition.</p>
 */
public class Game //comment
{
    private Grid grid;
    private int userRow;
    private int msElapsed;
    private int timesGet;
    private int timesAvoid;

    /**
     * Creates a new game and places the user image at the left edge.
     */
    public Game()
    {
        grid = new Grid(5, 10);
        userRow = 0;
        msElapsed = 0;
        timesGet = 0;
        timesAvoid = 0;

        updateTitle();
        grid.setImage(new Location(userRow, 0), "Player.png");
    }

    /**
     * Runs the game until the game-over condition is reached.
     */
    public void play()
    {
        while (!isGameOver())
        {
            grid.pause(100);
            handleKeyPress();

            if (msElapsed % 300 == 0)
            {
                scrollLeft();
                populateRightEdge();
            }

            updateTitle();
            msElapsed += 100;
        }
    }

    /**
     * Responds to an up-arrow or down-arrow key press.
     *
     * <p>The user must remain inside the grid. Remember to remove the image
     * from its old location, check the destination for a collision, update
     * {@code userRow}, and place the image in its new location.</p>
     */
    public void handleKeyPress() {
        int inputKey = grid.checkLastKeyPressed();

        if (inputKey == 38 && userRow > 0){ //38 is the upp arrow
            grid.setImage(new Location(userRow, 0), null); //Clears the previous spot of player "sprite"
            handleCollision((new Location(userRow - 1, 0))); //Sends the current location to the handleCollision object
            userRow--; //Updates outr current row
            grid.setImage(new Location(userRow, 0), "Player.png"); //Draws the user "sprite" in the new position
        }

        else if (inputKey == 40 && userRow < grid.getNumRows() - 1){ //Checks down arrow
            grid.setImage(new Location(userRow, 0), null); 
            handleCollision((new Location(userRow + 1, 0))); //Like the other if branch, it adds one to the row (up/down)
            userRow++; //Updates outr current row
            grid.setImage(new Location(userRow, 0), "Player.png"); //Draws the user "sprite" in the new position
        }
    }

    /**
     * Randomly adds get and avoid images to the rightmost column.
     *
     * <p>Use {@code Math.random()} and the grid dimensions so that the method
     * continues to work if the size of the grid changes.</p>
     */
    public void populateRightEdge(){
        int lastColumn = grid.getNumCols() - 1;

        for (int i = 0; i < grid.getNumRows(); i++){
            double randomItem = Math.random(); //Chance for what will fill the space

            if (randomItem < 0.15){ //Runs 15% of the time
                grid.setImage(new Location(i, lastColumn), "Item.png"); //Sets as Item.png
            }

            else if (randomItem < 0.3){ //Separate 15% of the time, since the range of it is 0.15 to 0.3
                grid.setImage(new Location(i, lastColumn), "Enemy.png"); //Sets as Enemy.png
            }

            else{ //Sets as nothing for the other 70% of the time
                grid.setImage(new Location(i, lastColumn), null);
            }
        }
    }

    /**
     * Moves non-user images one column to the left.
     *
     * <p>Images that move beyond the left edge disappear, the rightmost
     * column becomes empty, and the user remains in column 0.</p>
     */
    public void scrollLeft()
    {
        int lastColumn = grid.getNumCols() - 1; //Always contains the grid size, even if it changes

        for (int i = 0; i < grid.getNumRows(); i++){ //Handles rows
            int firstColumn = 1; //Copy start
            if (i == userRow){ //The player row check so it can't be overwritten
                handleCollision(new Location(i, 1)); //Handles collision
                firstColumn = 2; //Column one was just handled so we move to column two
            }
            
            for (int j = firstColumn; j <= lastColumn; j++){ //Column loop
                String image = grid.getImage(new Location(i,j)); //Reads the current position at both of the loops, i being rows, and j being columns
                grid.setImage(new Location(i,j-1), image); //Writes that images to the left of the current position
            }

            grid.setImage(new Location(i, lastColumn), null); //Clears position
        }
    }

    /**
     * Handles a possible collision at the specified location.
     *
     * @param location the location that the user may collide with
     */
    public void handleCollision(Location location){
        String image = grid.getImage(location); //Asks what is in the location
        if (image != null){ //Makes sure it is NOT empty
            if (image.equals("Item.png")){ // .equals compares the .gif string
                timesGet++; //Very good items
            }
        
            else if (image.equals("Enemy.png")){ //Compares the string again
                timesAvoid++; //Bad bad items
            }

            grid.setImage(location, null); //Sets the current position to nothing
        }
    }

    /**
     * Calculates and returns the current score.
     *
     * @return the current game score
     */
    public int getScore(){  
        return ((timesGet * 10) - (timesAvoid * 5)); //Outputs score
    }

    /**
     * Updates the window title with the game's title and current score.
     */
    public void updateTitle(){
        grid.setTitle("Totally Project Zomboid: Your score is " + getScore());
    }

    /**
     * Determines whether the game should end.
     *
     * @return true when the game-over condition has been reached;
     *         otherwise false
     */
    public boolean isGameOver(){
        if (timesAvoid >= 3 || timesGet >= 20){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * Creates and starts a game for testing.
     */
    public static void test()
    {
        Game game = new Game();
        game.play();
    }

    /**
     * Starts the program.
     *
     * @param args command-line arguments; not used by this program
     */
    public static void main(String[] args)
    {
        test();
    }
}
