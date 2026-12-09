
public class RaceCar extends Car {

    // Uses an ID number and will create the car and their specifics
    public RaceCar(char id) {
        super(id);
    }

    // Moves the car toward the lowest possible weight
    @Override
    public void move(Racetrack track) {

        int bestRow = getRow();
        int bestCol = getCol();
        int lowestWeight = getWeightPosition();

        // Searches the rows and columns for possible moves
        for (int r = getRow() - getRowVelocity();
             r <= getRow() + getRowVelocity(); r++) {

            for (int c = getCol() - getColVelocity();
                 c <= getCol() + getColVelocity(); c++) {

                // Checks whether the position is inside the track and not out of bounds
                if (r >= 0 && r < track.height()
                        && c >= 0 && c < track.width()) {

                    char space = track.getTrack(r, c);
                    int weight = track.getWeight(r, c);

                    // Avoids walls, cars, and blocked paths and obstacles duh
                    if ((space == 'T' || space == 'F')
                            && weight < lowestWeight
                            && isPathClear(track, r, c)) {

                        lowestWeight = weight;
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        // Moves the car if a better position was found
        if (bestRow != getRow() || bestCol != getCol()) {

            // Checks whether the car has won the finish line
            boolean finish =
                    track.getTrack(bestRow, bestCol) == 'F';

            // Updates the car's position and info
            updateCarInfo(track, bestRow, bestCol);

            // Marks the car as the winner
            if (finish) {
                setWinner(true);
            }
        }
    }

    // Uses Bresenham's Line Algorithm to detect collisions
    public boolean isPathClear(Racetrack track,
                               int newRow, int newCol) {

        int x0 = getCol();
        int y0 = getRow();
        int x1 = newCol;
        int y1 = newRow;

        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);

        int sx = x0 < x1 ? 1 : -1;
        int sy = y0 < y1 ? 1 : -1;

        int error = dx - dy;

        while (true) {

            // Checks for positions outside the racetrack
            if (x0 < 0 || x0 >= track.width()
                    || y0 < 0 || y0 >= track.height()) {
                return false;
            }

            char space = track.getTrack(y0, x0);

            // Checks for walls and obstacles
            if ((x0 != getCol() || y0 != getRow())
                    && space != 'T' && space != 'F') {
                return false;
            }

            // Returns true when the Finsih line gets crossed
            if (x0 == x1 && y0 == y1) {
                return true;
            }

            int e2 = 2 * error;

            if (e2 > -dy) {
                error -= dy;
                x0 += sx;
            }

            if (e2 < dx) {
                error += dx;
                y0 += sy;
            }
        }
    }
}
