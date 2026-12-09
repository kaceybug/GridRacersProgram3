
public class AgileCar extends Car {

    // Creates an agile car
    public AgileCar(char id) {
        super(id);
        setMaxSpeed(5);
    }

    // Finds a safe path toward the finish line
    @Override
    public void move(Racetrack track) {

        int bestRow = getRow();
        int bestCol = getCol();
        int lowestWeight = getWeightPosition();

        // Searches positions within the car's velocity
        for (int r = getRow() - getRowVelocity();
             r <= getRow() + getRowVelocity(); r++) {

            for (int c = getCol() - getColVelocity();
                 c <= getCol() + getColVelocity(); c++) {

                // Checks track boundaries
                if (r >= 0 && r < track.height()
                        && c >= 0 && c < track.width()) {

                    char space = track.getTrack(r, c);
                    int weight = track.getWeight(r, c);

                    // Checks the destination and entire path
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

        // Moves only when a safe path is available
        if (bestRow != getRow() || bestCol != getCol()) {
            attemptMove(track, bestRow, bestCol);
        }
    }
}
