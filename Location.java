package Lab10;

/**
 * Represents a row and column location in a {@link Grid}.
 *
 * <p>This class is provided for the side-scroller game. Students may create
 * Location objects but should not modify this class.</p>
 */
public class Location
{
    private int row;
    private int col;

    /**
     * Creates a location with the specified row and column.
     *
     * @param row the row index
     * @param col the column index
     */
    public Location(int row, int col)
    {
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the row index.
     *
     * @return the row index
     */
    public int getRow()
    {
        return row;
    }

    /**
     * Returns the column index.
     *
     * @return the column index
     */
    public int getCol()
    {
        return col;
    }

    /**
     * Determines whether another location has the same row and column.
     *
     * @param otherLocation the location to compare with this location
     * @return true when both locations have the same row and column;
     *         otherwise false
     */
    public boolean equals(Location otherLocation)
    {
        return otherLocation != null
            && row == otherLocation.getRow()
            && col == otherLocation.getCol();
    }

    /**
     * Returns the location in the format {@code (row, col)}.
     *
     * @return a string representation of this location
     */
    public String toString()
    {
        return "(" + row + ", " + col + ")";
    }
}
