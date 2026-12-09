
import java.util.Scanner;

public class UserCar extends Car {

    private static final Scanner input = new Scanner(System.in);

    // Creates the users car
    public UserCar(char id) {
        super(id);
        setMaxSpeed(5);
    }

    // Allows the player to control the car
    @Override
    public void move(Racetrack track) {

        System.out.println("\nYour car: " + getIdNumber());
        System.out.println("Current position: "
                + getRow() + ", " + getCol());

        System.out.println("Row velocity: " + getRowVelocity());
        System.out.println("Column velocity: " + getColVelocity());
        System.out.println("Maximum speed: " + getMaxSpeed());

        System.out.print("Enter row movement: ");
        int rowMove = input.nextInt();

        System.out.print("Enter column movement: ");
        int colMove = input.nextInt();

        // Checks max speed and velocoty 
        if (Math.abs(rowMove) > getRowVelocity()
                || Math.abs(colMove) > getColVelocity()
                || Math.abs(rowMove) > getMaxSpeed()
                || Math.abs(colMove) > getMaxSpeed()) {

            System.out.println("Movement exceeds allowed speed!");
            return;
        }

        // Calculates the requested destination
        int newRow = getRow() + rowMove;
        int newCol = getCol() + colMove;

        // Checks the movement and handles collisions
        attemptMove(track, newRow, newCol);

        if (getWinner()) {
            System.out.println("You reached the finish line!");
        }
    }
}
