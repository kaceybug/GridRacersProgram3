
public class SportsCar extends Car {

    // Creates the sports car
    public SportsCar(char id) {
        super(id);
        setMaxSpeed(5);
    }

    // Moves toward the lowest available weight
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

                // Checks the tracks boundaries
                if (r >= 0 && r < track.height()
                        && c >= 0 && c < track.width()) {

                    char space = track.getTrack(r, c);
                    int weight = track.getWeight(r, c);

                    // Selects the lowest-weight destination
                    if ((space == 'T' || space == 'F')
                            && weight < lowestWeight) {

                        lowestWeight = weight;
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        // Attempts movement and handles any collision
        if (bestRow != getRow() || bestCol != getCol()) {
            attemptMove(track, bestRow, bestCol);
        }
    }
}
