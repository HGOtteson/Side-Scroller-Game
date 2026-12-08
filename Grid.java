package Lab10;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * Displays a grid whose cells can contain colours and images.
 *
 * <p>The grid also records the most recent key press and mouse click. This
 * class is provided for the side-scroller game and should not be modified.</p>
 */
@SuppressWarnings("serial")
public class Grid extends JComponent implements KeyListener, MouseListener
{
    /** The cells displayed in the grid. */
    private Cell[][] cells;

    /** The window that displays the grid. */
    private JFrame frame;

    /** The key code recorded by the most recent key press. */
    private int lastKeyPressed;

    /** The location recorded by the most recent mouse press. */
    private Location lastLocationClicked;

    /** The optional colour used to draw cell borders. */
    private Color lineColor;

    /**
     * Creates an empty grid with the specified dimensions.
     *
     * @param numRows the number of rows
     * @param numCols the number of columns
     */
    public Grid(int numRows, int numCols)
    {
        init(numRows, numCols);
    }

    /**
     * Creates a grid from an image file.
     *
     * @param imageFileName the image file to load
     */
    public Grid(String imageFileName)
    {
        BufferedImage image = loadImage(imageFileName);
        init(image.getHeight(), image.getWidth());
        showImage(image);
        setTitle(imageFileName);
    }

    /**
     * Loads an image resource.
     *
     * @param imageFileName the image file to load
     * @return the loaded image
     * @throws RuntimeException if the file cannot be found or read
     */
    private BufferedImage loadImage(String imageFileName)
    {
        URL url = getClass().getResource(imageFileName);
        if (url == null)
        {
            throw new RuntimeException("Cannot find file: " + imageFileName);
        }

        try
        {
            return ImageIO.read(url);
        }
        catch (IOException exception)
        {
            throw new RuntimeException("Unable to read file: " + imageFileName,
                exception);
        }
    }

    /**
     * Returns the number of rows in the grid.
     *
     * @return the number of rows
     */
    public int getNumRows()
    {
        return cells.length;
    }

    /**
     * Returns the number of columns in the grid.
     *
     * @return the number of columns
     */
    public int getNumCols()
    {
        return cells[0].length;
    }

    /**
     * Initializes the cells and window.
     *
     * @param numRows the number of rows
     * @param numCols the number of columns
     */
    private void init(int numRows, int numCols)
    {
        lastKeyPressed = -1;
        lastLocationClicked = null;
        lineColor = null;

        cells = new Cell[numRows][numCols];
        for (int row = 0; row < numRows; row++)
        {
            for (int col = 0; col < numCols; col++)
            {
                cells[row][col] = new Cell();
            }
        }

        frame = new JFrame("Grid");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(this);

        int cellSize = Math.max(
            Math.min(500 / getNumRows(), 500 / getNumCols()), 1);
        setPreferredSize(new Dimension(cellSize * numCols, cellSize * numRows));
        addMouseListener(this);
        frame.getContentPane().add(this);

        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    /**
     * Displays an image by sampling one colour for each grid cell.
     *
     * @param image the image to display
     */
    private void showImage(BufferedImage image)
    {
        for (int row = 0; row < getNumRows(); row++)
        {
            for (int col = 0; col < getNumCols(); col++)
            {
                int x = col * image.getWidth() / getNumCols();
                int y = row * image.getHeight() / getNumRows();
                int rgb = image.getRGB(x, y);
                int red = (rgb & 0x00ff0000) >> 16;
                int green = (rgb & 0x0000ff00) >> 8;
                int blue = rgb & 0x000000ff;
                cells[row][col].setColor(new Color(red, green, blue));
            }
        }
        repaint();
    }

    /**
     * Returns the display size of one square cell.
     *
     * @return the cell size in pixels
     */
    private int getCellSize()
    {
        int cellWidth = getWidth() / getNumCols();
        int cellHeight = getHeight() / getNumRows();
        return Math.max(Math.min(cellWidth, cellHeight), 1);
    }

    /**
     * Records the code of the most recently pressed key.
     *
     * @param event the key event
     */
    @Override
    public void keyPressed(KeyEvent event)
    {
        lastKeyPressed = event.getKeyCode();
    }

    /**
     * Handles a released key. No action is required by this grid.
     *
     * @param event the key event
     */
    @Override
    public void keyReleased(KeyEvent event)
    {
        // No action is required.
    }

    /**
     * Handles a typed key. No action is required by this grid.
     *
     * @param event the key event
     */
    @Override
    public void keyTyped(KeyEvent event)
    {
        // No action is required.
    }

    /**
     * Records the grid location of the most recent mouse press.
     *
     * @param event the mouse event
     */
    @Override
    public void mousePressed(MouseEvent event)
    {
        int cellSize = getCellSize();
        int row = event.getY() / cellSize;
        int col = event.getX() / cellSize;

        if (row >= 0 && row < getNumRows()
            && col >= 0 && col < getNumCols())
        {
            lastLocationClicked = new Location(row, col);
        }
    }

    /**
     * Handles a released mouse button. No action is required by this grid.
     *
     * @param event the mouse event
     */
    @Override
    public void mouseReleased(MouseEvent event)
    {
        // No action is required.
    }

    /**
     * Handles a mouse click. No action is required by this grid.
     *
     * @param event the mouse event
     */
    @Override
    public void mouseClicked(MouseEvent event)
    {
        // No action is required.
    }

    /**
     * Handles the mouse entering the component. No action is required.
     *
     * @param event the mouse event
     */
    @Override
    public void mouseEntered(MouseEvent event)
    {
        // No action is required.
    }

    /**
     * Handles the mouse leaving the component. No action is required.
     *
     * @param event the mouse event
     */
    @Override
    public void mouseExited(MouseEvent event)
    {
        // No action is required.
    }

    /**
     * Converts the provided colour to an AWT colour.
     *
     * @param color the colour to convert
     * @return the equivalent AWT colour
     */
    private static java.awt.Color toJavaColor(Color color)
    {
        return new java.awt.Color(
            color.getRed(), color.getGreen(), color.getBlue());
    }

    /**
     * Draws the grid, its images, and optional grid lines.
     *
     * @param graphics the drawing surface
     */
    @Override
    public void paintComponent(Graphics graphics)
    {
        super.paintComponent(graphics);

        for (int row = 0; row < getNumRows(); row++)
        {
            for (int col = 0; col < getNumCols(); col++)
            {
                Location location = new Location(row, col);
                Cell cell = cells[location.getRow()][location.getCol()];
                int cellSize = getCellSize();
                int x = col * cellSize;
                int y = row * cellSize;

                Color color = cell.getColor();
                graphics.setColor(toJavaColor(color));
                graphics.fillRect(x, y, cellSize, cellSize);

                String imageFileName = cell.getImageFileName();
                if (imageFileName != null)
                {
                    drawImage(graphics, imageFileName, x, y, cellSize);
                }

                if (lineColor != null)
                {
                    graphics.setColor(toJavaColor(lineColor));
                    graphics.drawRect(x, y, cellSize, cellSize);
                }
            }
        }
    }

    /**
     * Draws one image centred inside a grid cell.
     *
     * @param graphics the drawing surface
     * @param imageFileName the image file to draw
     * @param x the left edge of the cell
     * @param y the top edge of the cell
     * @param cellSize the width and height of the cell
     */
    private void drawImage(Graphics graphics, String imageFileName,
        int x, int y, int cellSize)
    {
        URL url = getClass().getResource(imageFileName);
        if (url == null)
        {
            System.out.println("File not found: " + imageFileName);
            return;
        }

        Image image = new ImageIcon(url).getImage();
        int width = image.getWidth(null);
        int height = image.getHeight(null);

        if (width > height)
        {
            int drawHeight = cellSize * height / width;
            graphics.drawImage(image, x, y + (cellSize - drawHeight) / 2,
                cellSize, drawHeight, null);
        }
        else
        {
            int drawWidth = cellSize * width / height;
            graphics.drawImage(image, x + (cellSize - drawWidth) / 2, y,
                drawWidth, cellSize, null);
        }
    }

    /**
     * Sets the title displayed by the grid window.
     *
     * @param title the new window title
     */
    public void setTitle(String title)
    {
        frame.setTitle(title);
    }

    /**
     * Determines whether a location is inside the grid.
     *
     * @param location the location to check
     * @return true when the location is valid; otherwise false
     */
    public boolean isValid(Location location)
    {
        int row = location.getRow();
        int col = location.getCol();
        return row >= 0 && row < getNumRows()
            && col >= 0 && col < getNumCols();
    }

    /**
     * Sets the background colour of a grid location.
     *
     * @param location the location to change
     * @param color the new background colour
     * @throws RuntimeException if the location is outside the grid
     */
    public void setColor(Location location, Color color)
    {
        if (!isValid(location))
        {
            throw new RuntimeException(
                "Cannot set colour at invalid location " + location);
        }

        cells[location.getRow()][location.getCol()].setColor(color);
        repaint();
    }

    /**
     * Returns the background colour at a grid location.
     *
     * @param location the location to examine
     * @return the background colour at the location
     * @throws RuntimeException if the location is outside the grid
     */
    public Color getColor(Location location)
    {
        if (!isValid(location))
        {
            throw new RuntimeException(
                "Cannot get colour from invalid location " + location);
        }

        return cells[location.getRow()][location.getCol()].getColor();
    }

    /**
     * Sets or removes the image at a grid location.
     *
     * @param location the location to change
     * @param imageFileName the image filename, or null to remove the image
     * @throws RuntimeException if the location is outside the grid
     */
    public void setImage(Location location, String imageFileName)
    {
        if (!isValid(location))
        {
            throw new RuntimeException(
                "Cannot set an image at invalid location " + location);
        }

        cells[location.getRow()][location.getCol()]
            .setImageFileName(imageFileName);
        repaint();
    }

    /**
     * Returns the image filename at a grid location.
     *
     * @param location the location to examine
     * @return the image filename, or null when the location has no image
     * @throws RuntimeException if the location is outside the grid
     */
    public String getImage(Location location)
    {
        if (!isValid(location))
        {
            throw new RuntimeException(
                "Cannot get an image from invalid location " + location);
        }

        return cells[location.getRow()][location.getCol()]
            .getImageFileName();
    }

    /**
     * Pauses the current thread for the specified number of milliseconds.
     *
     * @param milliseconds the length of the pause
     */
    public void pause(int milliseconds)
    {
        try
        {
            Thread.sleep(milliseconds);
        }
        catch (InterruptedException exception)
        {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Returns and clears the most recent key code.
     *
     * @return the last key code, or -1 if no key has been pressed
     */
    public int checkLastKeyPressed()
    {
        int key = lastKeyPressed;
        lastKeyPressed = -1;
        return key;
    }

    /**
     * Returns and clears the most recently clicked location.
     *
     * @return the last clicked location, or null if no location was clicked
     */
    public Location checkLastLocationClicked()
    {
        Location location = lastLocationClicked;
        lastLocationClicked = null;
        return location;
    }

    /**
     * Loads and displays an image as grid colours.
     *
     * @param imageFileName the image file to load
     */
    public void load(String imageFileName)
    {
        showImage(loadImage(imageFileName));
        setTitle(imageFileName);
    }

    /**
     * Saves the current grid display to an image file.
     *
     * @param imageFileName the destination image filename
     * @throws RuntimeException if the filename is invalid or cannot be written
     */
    public void save(String imageFileName)
    {
        try
        {
            BufferedImage image = new BufferedImage(getWidth(), getHeight(),
                BufferedImage.TYPE_INT_RGB);
            paintComponent(image.getGraphics());

            int extensionIndex = imageFileName.lastIndexOf('.');
            if (extensionIndex == -1)
            {
                throw new RuntimeException(
                    "Invalid image filename: " + imageFileName);
            }

            String format = imageFileName.substring(extensionIndex + 1);
            ImageIO.write(image, format, new File(imageFileName));
        }
        catch (IOException exception)
        {
            throw new RuntimeException(
                "Unable to save image file: " + imageFileName, exception);
        }
    }

    /**
     * Sets the colour used to draw grid lines.
     *
     * @param color the line colour, or null to hide the lines
     */
    public void setLineColor(Color color)
    {
        lineColor = color;
        repaint();
    }

    /**
     * Displays a message dialog.
     *
     * @param message the message to display
     */
    public void showMessageDialog(String message)
    {
        JOptionPane.showMessageDialog(this, message);
    }

    /**
     * Displays an input dialog and returns the user's response.
     *
     * @param message the prompt to display
     * @return the user's response, or null if the dialog is cancelled
     */
    public String showInputDialog(String message)
    {
        return JOptionPane.showInputDialog(this, message);
    }
}
