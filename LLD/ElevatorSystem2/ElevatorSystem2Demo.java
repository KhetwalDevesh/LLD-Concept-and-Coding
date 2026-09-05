package ElevatorSystem2;

import java.util.Optional;

import ElevatorSystem2.enums.Direction;

public class ElevatorSystem2Demo {
    public static void main(String[] args) throws InterruptedException{
        int numElevators = 2;
        ElevatorSystem elevatorSystem = ElevatorSystem.getInstance(numElevators);
        elevatorSystem.start();
        Optional<String> elevator1Id = elevatorSystem.requestElevator(5, Direction.DOWN);
        Thread.sleep(1500);
        if(elevator1Id.isPresent()){
            elevatorSystem.selectFloor(elevator1Id.get(), 2);
        }

        // Let the simulation run for a while to observe the display updates
        System.out.println("\n--- Letting simulation run for 5 seconds ---");
        Thread.sleep(5000);

        // Shutdown the system
        elevatorSystem.shutdown();
        System.out.println("\n--- SIMULATION END ---");
    }
}
