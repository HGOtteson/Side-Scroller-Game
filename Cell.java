package Lab10;

/**
 * Stores the background colour and optional image for one cell in a grid.
 *
 * <p>This class is provided for the side-scroller game. Students should not
 * modify it.</p>
 */
public class Cell
{
    private Color color;
    private String imageFileName;

    /**
     * Creates a black cell with no image.
     */
    public Cell()
    {
        color = new Color(0, 0, 0);
        imageFileName = null;
    }

    /**
     * Sets the background colour of this cell.
     *
     * @param color the new background colour
     */
    public void setColor(Color color)
    {
        this.color = color;
    }

    /**
     * Returns the background colour of this cell.
     *
     * @return the cell's background colour
     */
    public Color getColor()
    {
        return color;
    }

    /**
     * Returns the name of the image displayed in this cell.
     *
     * @return the image filename, or null when the cell has no image
     */
    public String getImageFileName()
    {
        return imageFileName;
    }

    /**
     * Sets the image displayed in this cell.
     *
     * @param imageFileName the image filename, or null to remove the image
     */
    public void setImageFileName(String imageFileName)
    {
        this.imageFileName = imageFileName;
    }
}
