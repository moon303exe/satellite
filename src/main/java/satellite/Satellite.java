package satellite;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Finds the smallest rectangle (rows x1..x2, columns y1..y2, 1-based)
 * that contains every difference between an old and a new satellite image.
 * Only static methods, each of them at most 6-7 lines long.
 */
public class Satellite {

    static int[][] oldImage;
    static int[][] newImage;
    static int noOfRows, noOfCols;

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "input.txt";
        try {
            readInput(fileName);
            solve();
        } catch (FileNotFoundException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    /** Reads the size (N and M on one line or on two lines), then the old and the new image. */
    static void readInput(String fileName) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(fileName))) {
            noOfRows = scanner.nextInt();
            noOfCols = scanner.nextInt();
            oldImage = readImage(scanner);
            newImage = readImage(scanner);
        }
    }

    /** Reads one image (noOfRows x noOfCols numbers); used for both the old and the new image. */
    static int[][] readImage(Scanner scanner) {
        int[][] image = new int[noOfRows][noOfCols];
        for (int row = 0; row < noOfRows; row++) {
            for (int col = 0; col < noOfCols; col++) image[row][col] = scanner.nextInt();
        }
        return image;
    }

    /** Determines x1, y1, x2, y2 and prints the result. */
    static void solve() {
        int x1 = findEdge(0, 1, true);
        int x2 = findEdge(noOfRows - 1, -1, true);
        int y1 = findEdge(0, 1, false);
        int y2 = findEdge(noOfCols - 1, -1, false);
        printResult(x1, y1, x2, y2);
    }

    /**
     * The one method that gives x1, x2, y1 and y2: walks from start in direction step
     * over rows (byRow) or columns, and returns the index of the first differing line.
     */
    static int findEdge(int start, int step, boolean byRow) {
        int limit = byRow ? noOfRows : noOfCols;
        int index = start;
        while (index >= 0 && index < limit && isEqualLine(index, byRow)) {
            index += step;
        }
        return index;
    }

    /** True if the given row (or column) is the same in both images. */
    static boolean isEqualLine(int index, boolean byRow) {
        int length = byRow ? noOfCols : noOfRows;
        for (int k = 0; k < length; k++) {
            if (cell(oldImage, index, k, byRow) != cell(newImage, index, k, byRow)) {
                return false;
            }
        }
        return true;
    }

    /** Returns element k of the given row (byRow) or of the given column. */
    static int cell(int[][] image, int index, int k, boolean byRow) {
        return byRow ? image[index][k] : image[k][index];
    }

    /** Prints the rectangle (1-based) or a message if the images are the same. */
    static void printResult(int x1, int y1, int x2, int y2) {
        if (x1 > x2 || y1 > y2) {
            System.out.println("The two images are the same");
        } else {
            System.out.println((x1 + 1) + " " + (y1 + 1) + " " + (x2 + 1) + " " + (y2 + 1));
        }
    }
}
