
import java.util.ArrayList;

public abstract class Car {

    // Car iD
    private final char idNumber;

    // Current car position
    private int row;
    private int col;

    // Car movement info
    private int rowVelocity;
    private int colVelocity;
    private int maxSpeed;

    // Race infoo
    private boolean isWinner;
    private int weightPosition;
    private int moveOrder;

    public static int order;

    // Stores every position visited by the car
    private final ArrayList<Position> path;

    // Creates a car with its starting values
    Car(char id) {
        idNumber = id;
        maxSpeed = 5;
        rowVelocity = 1;
        colVelocity = 1;
        isWinner = false;
        row = 0;
        col = 0;
        weightPosition = 0;

        order++;
        moveOrder = order;

        path = new ArrayList<>();
    }

    // Each car type has its own movement behavior
    public abstract void move(Racetrack track);

    // Displays the car's information
    public void displayCarInfo(int place) {
        System.out.print("Place: " + place
                + " Car ID: " + idNumber
                + " Coordinates: " + row + "," + col);

        System.out.println(" Max Speed: " + maxSpeed
                + " Velocity: " + rowVelocity
                + "," + colVelocity);
    }

    // Places the car on the racetrack
    public void setCarMove(Racetrack track) {
        track.setTrack(row, col, idNumber);

        if (path.isEmpty()) {
            path.add(new Position(row, col));
        }
    }

    // Updates the car's coordinates
    public void updateCoordinates(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Updates velocity without exceeding maximum speed
    public void updateVelocity(int row, int col) {
        rowVelocity = Math.min(Math.max(row, 1), maxSpeed);
        colVelocity = Math.min(Math.max(col, 1), maxSpeed);
    }

    // Updates the car after a successful movement
    public void updateCarInfo(Racetrack track,
                              int newRow, int newCol) {

        int rowDistance = Math.abs(row - newRow);
        int colDistance = Math.abs(col - newCol);

        // Clears the previous position
        track.setTrack(row, col, 'T');

        // Updates placements and weight
        updateCoordinates(newRow, newCol);
        weightPosition = track.getWeight(newRow, newCol);

        // Increases velocity after movement
        updateVelocity(rowVelocity + rowDistance,
                colVelocity + colDistance);

        // Places the car at its new place
        setCarMove(track);

        // Records the new position
        recordPosition(row, col);
    }


    public void recordPosition(int row, int col) {

        if (!path.isEmpty()) {
            Position last = path.get(path.size() - 1);

            if (last.getRow() == row && last.getCol() == col) {
                return;
            }
        }

        path.add(new Position(row, col));
    }

    // Checks a movement path using Bresenham's algorithm
    // Returns the last safe position before an obstacle
    public Position findLastSafePosition(Racetrack track,
                                         int newRow, int newCol) {

        int x = col;
        int y = row;

        int dx = Math.abs(newCol - x);
        int dy = Math.abs(newRow - y);

        int sx = x < newCol ? 1 : -1;
        int sy = y < newRow ? 1 : -1;

        int error = dx - dy;

        int safeRow = row;
        int safeCol = col;

        while (true) {

            // Prevents movement outside the racetrack
            if (y < 0 || y >= track.height()
                    || x < 0 || x >= track.width()) {
                return new Position(safeRow, safeCol);
            }

            char space = track.getTrack(y, x);

            // Checks for walls and other cars
            if ((y != row || x != col)
                    && space != 'T' && space != 'F') {
                return new Position(safeRow, safeCol);
            }

            // Records the last safe place
            safeRow = y;
            safeCol = x;

            // Stops when the finish line is reached
            if (space == 'F') {
                return new Position(safeRow, safeCol);
            }

            // Reached the next point
            if (x == newCol && y == newRow) {
                return new Position(safeRow, safeCol);
            }

            int e2 = 2 * error;

            if (e2 > -dy) {
                error -= dy;
                x += sx;
            }

            if (e2 < dx) {
                error += dx;
                y += sy;
            }
        }
    }

    // Checks whether the path is open
    public boolean isPathClear(Racetrack track,
                               int newRow, int newCol) {

        Position safe = findLastSafePosition(
                track, newRow, newCol);

        return safe.getRow() == newRow
                && safe.getCol() == newCol;
    }

    // Handles a collision and resets speed
    public void handleCollision(Racetrack track,
                                int safeRow, int safeCol) {

        System.out.println("Collision detected for Car "
                + idNumber);

        // Moves to the last safe position
        if (safeRow != row || safeCol != col) {

            track.setTrack(row, col, 'T');

            updateCoordinates(safeRow, safeCol);
            weightPosition = track.getWeight(safeRow, safeCol);

            setCarMove(track);
            recordPosition(row, col);
        }

        // Reduces maximum speed after a collision
        maxSpeed = Math.max(0, maxSpeed - 1);

// Resets both velocities
        rowVelocity = 1;
        colVelocity = 1;
    }

    // Moves a car and fixes obstacle
    public void attemptMove(Racetrack track,
                            int newRow, int newCol) {

        Position safe = findLastSafePosition(
                track, newRow, newCol);

        int safeRow = safe.getRow();
        int safeCol = safe.getCol();

        // checks if there was an obstacle
        boolean collision = safeRow != newRow
                || safeCol != newCol;

        // Checks the finish line before continuing the race
        boolean finish = track.getTrack(
                safeRow, safeCol) == 'F';


        recordMovementPath(track, safeRow, safeCol);

        if (collision && !finish) {

            handleCollision(track, safeRow, safeCol);

        } else if (safeRow != row || safeCol != col) {

            updateCarInfo(track, safeRow, safeCol);
        }

        if (finish) {
            isWinner = true;
        }
    }

    // Records all squares traveled using Bresenham's algorithm
    private void recordMovementPath(Racetrack track,
                                    int newRow, int newCol) {

        int x = col;
        int y = row;

        int dx = Math.abs(newCol - x);
        int dy = Math.abs(newRow - y);

        int sx = x < newCol ? 1 : -1;
        int sy = y < newRow ? 1 : -1;

        int error = dx - dy;

        while (true) {

            recordPosition(y, x);

            if (x == newCol && y == newRow) {
                break;
            }

            int e2 = 2 * error;

            if (e2 > -dy) {
                error -= dy;
                x += sx;
            }

            if (e2 < dx) {
                error += dx;
                y += sy;
            }
        }
    }

    // Displays the winning car's movement history
    public void displayWinningPath() {

        System.out.println("\nWinning Car Path:");

        for (Position position : path) {
            System.out.println("("
                    + position.getRow() + ", "
                    + position.getCol() + ")");
        }
    }

    // Returns the recorded path
    public ArrayList<Position> getPath() {
        return path;
    }

    // Getters and setters
    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public int getRowVelocity() {
        return rowVelocity;
    }

    public void setRowVelocity(int rowVelocity) {
        this.rowVelocity = rowVelocity;
    }

    public int getColVelocity() {
        return colVelocity;
    }

    public void setColVelocity(int colVelocity) {
        this.colVelocity = colVelocity;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public char getIdNumber() {
        return idNumber;
    }

    public boolean getWinner() {
        return isWinner;
    }

    public void setWinner(boolean winner) {
        isWinner = winner;
    }

    public int getWeightPosition() {
        return weightPosition;
    }

    public void setWeightPosition(int weightPosition) {
        this.weightPosition = weightPosition;
    }

    public int getMoveOrder() {
        return moveOrder;
    }

    public void setMoveOrder(int moveOrder) {
        this.moveOrder = moveOrder;
    }
}
