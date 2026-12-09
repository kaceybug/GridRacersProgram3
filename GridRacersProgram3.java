
public class GridRacersProgram3 {

    public static void main(String[] args) {

        // Creating the racetrack, vroom vroom
        Racetrack track = new Racetrack();
        track.useDefaultTrack();
        track.displayBanner();

        // Creates the different car types, 3 of them obvi
        SportsCar sportsCar = new SportsCar('S');
        AgileCar agileCar = new AgileCar('A');
        UserCar userCar = new UserCar('U');

        // Sets the starting positions
        sportsCar.updateCoordinates(7, 1);
        agileCar.updateCoordinates(7, 2);
        userCar.updateCoordinates(7, 3);

        // Sets the track weights
        sportsCar.setWeightPosition(
                track.getWeight(7, 1));

        agileCar.setWeightPosition(
                track.getWeight(7, 2));

        userCar.setWeightPosition(
                track.getWeight(7, 3));

        // Cars on the racetrack
        sportsCar.setCarMove(track);
        agileCar.setCarMove(track);
        userCar.setCarMove(track);

        // Stores the cars in an array
        Car[] cars = {sportsCar, agileCar, userCar};

        boolean raceFinished = false;
        int round = 1;

        // Goes until a car wins the race
        while (!raceFinished) {

            System.out.println("\nRound " + round);

            // Displays the racetrack
            for (int r = 0; r < track.height(); r++) {
                for (int c = 0; c < track.width(); c++) {
                    char space = track.getTrack(r, c);

                    if (space == 'T') {
                        System.out.print("  ");
                    } else {
                        System.out.print(space + " ");
                    }
                }
                System.out.println();
            }

            // Gives each car a turn
            for (Car car : cars) {

                if (!raceFinished) {

                    System.out.println("\nCar "
                            + car.getIdNumber() + "'s turn");

                    // Moves the current car
                    car.move(track);

                    // Checks whether the car won, or obstacle
                    if (car.getWinner()) {

                        raceFinished = true;

                        System.out.println("\nWinner: Car "
                                + car.getIdNumber());

                        // Displays the winners characteristics
                        car.displayCarInfo(1);

                        // Displays the winning car's path
                        car.displayWinningPath();
                        track.displayWinningPath(car.getPath());
                    }
                }
            }

            round++;
        }
    }
}
