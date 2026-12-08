package Lab10;

/**
 * Stores a colour using red, green, and blue component values.
 *
 * <p>This class is provided for the side-scroller game. Students may use it
 * through the {@link Grid} class but should not modify it.</p>
 */
public class Color
{
    private int red;
    private int green;
    private int blue;

    /**
     * Creates a colour with the specified RGB component values.
     *
     * @param red the red component
     * @param green the green component
     * @param blue the blue component
     */
    public Color(int red, int green, int blue)
    {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    /**
     * Returns the red component.
     *
     * @return the red component
     */
    public int getRed()
    {
        return red;
    }

    /**
     * Returns the green component.
     *
     * @return the green component
     */
    public int getGreen()
    {
        return green;
    }

    /**
     * Returns the blue component.
     *
     * @return the blue component
     */
    public int getBlue()
    {
        return blue;
    }

    /**
     * Determines whether another colour has the same RGB values.
     *
     * @param otherColor the colour to compare with this colour
     * @return true when the RGB values match; otherwise false
     */
    public boolean equals(Color otherColor)
    {
        return otherColor != null
            && red == otherColor.getRed()
            && green == otherColor.getGreen()
            && blue == otherColor.getBlue();
    }

    /**
     * Returns the RGB values in the format {@code (red, green, blue)}.
     *
     * @return a string representation of this colour
     */
    public String toString()
    {
        return "(" + red + ", " + green + ", " + blue + ")";
    }
}
