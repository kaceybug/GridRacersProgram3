
import java.util.ArrayList;

public class Racetrack {

    // Racetrack from text file
    private char[][] track;

    // Weights of the track positions
    private int[][] weights;

    // Track weight constants
    private final int FINISH_WEIGHT = 0;
    private final int WALL_WEIGHT = 9999;
    private final int INIT_TRACK_WEIGHT = -1;

    // Returns the character at a track position
    public char getTrack(int row, int col) {
        return track[row][col];
    }

    // Updates a position on the racetrack
    public void setTrack(int row, int col, char value) {
        track[row][col] = value;
    }

    // Returns the weight at a position
    public int getWeight(int row, int col) {
        return weights[row][col];
    }

    // Updates the weight at a position
    public void setWeight(int row, int col, int value) {
        weights[row][col] = value;
    }

    // Returns the number of rows
    public int height() {
        return track.length;
    }

    // Returns the number of columns
    public int width() {
        return track[0].length;
    }

    // Displays the game banner
    public void displayBanner() {




    }

    // Displays the current racetrack
    public void displayTrack() {

        for (int r = 0; r < height(); r++) {
            for (int c = 0; c < width(); c++) {
                System.out.print(track[r][c] + " ");
            }
            System.out.println();
        }
    }

    // Displays the winning car's path on the racetrack
    public void displayWinningPath(ArrayList<Position> path) {

        // Creates a copy so the original track is unchanged
        char[][] winningTrack = new char[height()][width()];

        for (int r = 0; r < height(); r++) {
            for (int c = 0; c < width(); c++) {
                winningTrack[r][c] = track[r][c];
            }
        }

        // Marks every position visited by the winning car
        for (Position position : path) {

            int row = position.getRow();
            int col = position.getCol();

            if (row >= 0 && row < height()
                    && col >= 0 && col < width()) {

                // Preserves walls and finish line
                if (weights[row][col] != WALL_WEIGHT
                        && weights[row][col] != FINISH_WEIGHT) {

                    winningTrack[row][col] = '*';
                }
            }
        }

        // Displays the completed winning path
        System.out.println("\nWinning Path on Racetrack:");

        for (int r = 0; r < height(); r++) {
            for (int c = 0; c < width(); c++) {
                System.out.print(winningTrack[r][c] + " ");
            }
            System.out.println();
        }
    }

    // Creates the default racetrack
    public void useDefaultTrack() {

        weights = new int[][] {
                {9999,9999,9999,9999,9999,9999,9999,9999,9999,9999,9999},
                {9999,11,11,11,11,11,11,9999,0,0,9999},
                {9999,10,10,10,10,10,11,9999,1,1,9999},
                {9999,10,9,9,9,10,9999,9999,2,2,9999},
                {9999,10,9,8,9999,9999,9999,9999,3,3,9999},
                {9999,10,9,8,7,6,5,4,4,4,9999},
                {9999,10,9,8,7,6,5,5,5,5,9999},
                {9999,10,9,8,7,6,6,6,6,6,9999},
                {9999,9999,9999,9999,9999,9999,9999,9999,9999,9999,9999}
        };

        track = new char[][] {
                {'X','X','X','X','X','X','X','X','X','X','X'},
                {'X','T','T','T','T','T','T','X','F','F','X'},
                {'X','T','T','T','T','T','T','X','T','T','X'},
                {'X','T','T','T','T','T','X','X','T','T','X'},
                {'X','T','T','T','X','X','X','X','T','T','X'},
                {'X','T','T','T','T','T','T','T','T','T','X'},
                {'X','T','T','T','T','T','T','T','T','T','X'},
                {'X','T','T','T','T','T','T','T','T','T','X'},
                {'X','X','X','X','X','X','X','X','X','X','X'}
        };
    }
}
