import java.awt.Color;

public class Editor4 {

    public static void main(String[] args) {

        // Read command-line arguments
        String fileName = args[0];
        int n = Integer.parseInt(args[1]);

        // Read original image
        Color[][] source = Runigram.read(fileName);

        // Create grayscale target image
        Color[][] target = Runigram.grayScaled(source);

        // Create canvas
        Runigram.setCanvas(source);

        // Morph colored image into grayscale image
        Runigram.morph(source, target, n);
    }
}
