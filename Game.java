/**
 * Name: Hunter Otteson
 * Student Number: 300389092
 * Date: November 22, 2026
 * Description: This is a side scroller game, where we keep out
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
        grid.setImage(new Location(userRow, 0), "user.gif");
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
    public void handleKeyPress()
    {
        // TODO: Move the user up or down when the corresponding arrow is pressed.
    }

    /**
     * Randomly adds get and avoid images to the rightmost column.
     *
     * <p>Use {@code Math.random()} and the grid dimensions so that the method
     * continues to work if the size of the grid changes.</p>
     */
    public void populateRightEdge()
    {
        // TODO: Create an interesting distribution of themed images.
    }

    /**
     * Moves non-user images one column to the left.
     *
     * <p>Images that move beyond the left edge disappear, the rightmost
     * column becomes empty, and the user remains in column 0.</p>
     */
    public void scrollLeft()
    {
        // TODO: Check for a collision, then scroll every row to the left.
    }

    /**
     * Handles a possible collision at the specified location.
     *
     * @param location the location that the user may collide with
     */
    public void handleCollision(Location location)
    {
        // TODO: Update timesGet or timesAvoid and remove the collided image.
    }

    /**
     * Calculates and returns the current score.
     *
     * @return the current game score
     */
    public int getScore()
    {
        // TODO: Calculate a score using the game's counters and/or elapsed time.
        return 0;
    }

    /**
     * Updates the window title with the game's title and current score.
     */
    public void updateTitle()
    {
        grid.setTitle("Game: " + getScore());
    }

    /**
     * Determines whether the game should end.
     *
     * @return true when the game-over condition has been reached;
     *         otherwise false
     */
    public boolean isGameOver()
    {
        // TODO: Define a reachable game-over condition.
        return false;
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
