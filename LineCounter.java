/**
 * TMMC Programming Assignment
 * 
 * Counts the number of vertical black lines in a black and white JPG Image
 * 
 * Assumptions based on requirements:
 * 1. images are created in MS Paint
 * 2. background is white
 * 3. The same line will exist on both the top half of the image and the bottom half as a continuous
    straight line (each line must touch middle row)
 */
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class LineCounter {

    public static void main(String[] args) {
        try {
            // Validate argument count to ensure only one argument
            if (args.length != 1) {
                System.out.println("Error: Expected exactly 1 argument.");
                System.out.println("Usage: java LineCounter <absolute_image_path>");
                return;
            }

            String imagePath = args[0];

            int lineCount = countVerticalLines(imagePath);

            System.out.println(lineCount);

        } catch (Exception ex) {
            //throw error if 1 arguement requirement is not met
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static int countVerticalLines(String imagePath) throws IOException {

        File imageFile = new File(imagePath);

        //Validate the path provided as an argument to ensure image exists
        if (!imageFile.exists()) {
            throw new IOException("Image file does not exist.");
        }

        BufferedImage image = ImageIO.read(imageFile);

        if (image == null) {
            throw new IOException("Unable to read image.");
        }

        //Finds width of image
        int width = image.getWidth();
        //Finds middle row of image
        //Each line must be continuous through the image, therefore it must intersect the middle row
        int middleRow = image.getHeight() / 2;

        int lineCount = 0;
        boolean currentlyInsideBlackLine = false;
        
        //Loops through each pixel in middle row to count number of vertical lines
        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, middleRow);

            boolean isBlack = isBlackPixel(rgb);

            //Transition from white to black indicates the start of a new vertical line
            if (isBlack && !currentlyInsideBlackLine) {
                lineCount++;
                currentlyInsideBlackLine = true;
            }

            if (!isBlack) {
                currentlyInsideBlackLine = false;
            }
        }

        return lineCount;
    }

    //Determines whether a pixel should be considered black.
    //JPG compression can modify pixel values, so this method uses
    // threshold insteand of requiring an exact RGB value.
    private static boolean isBlackPixel(int rgb) {

        int red = (rgb >> 16) & 0xFF;
        int green = (rgb >> 8) & 0xFF;
        int blue = rgb & 0xFF;

        // JPG compression can slightly alter colors.
        // Treat very dark pixels as black.
        return red < 50 && green < 50 && blue < 50;
    }
}