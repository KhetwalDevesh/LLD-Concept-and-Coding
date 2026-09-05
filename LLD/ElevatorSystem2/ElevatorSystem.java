package ElevatorSystem2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.enums.RequestSource;
import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;
import ElevatorSystem2.observers.ElevatorDisplay;
import ElevatorSystem2.strategy.ElevatorSelectionStrategy;
import ElevatorSystem2.strategy.NearestSelectionStrategy;

public class ElevatorSystem {
    private Map<String, Elevator>elevators;
    private final ElevatorSelectionStrategy selectionStrategy;
    private static ElevatorSystem instance;
    private final ExecutorService executorService;

    private ElevatorSystem(int numElevators){
        this.selectionStrategy = new NearestSelectionStrategy();
        this.executorService = Executors.newFixedThreadPool(numElevators);
        List<Elevator>elevatorList = new ArrayList<>();
        ElevatorDisplay elevatorDisplay = new ElevatorDisplay();
        for(int i=1;i<=numElevators;i++){
            Elevator elevator = new Elevator("ELE_" + UUID.randomUUID().toString().substring(0, 8));
            elevator.addObserver(elevatorDisplay);
            elevatorList.add(elevator);
        }
        this.elevators = elevatorList.stream().collect(Collectors.toMap(Elevator::getId, e -> e));
    }

    public static synchronized ElevatorSystem getInstance(int numElevators){
        if(instance == null){
            synchronized (ElevatorSystem.class){
                if(instance==null){
                    instance = new ElevatorSystem(numElevators);
                }
            }
        }
        return instance;
    }

    public void start(){
        for(Elevator elevator: elevators.values()){
            executorService.submit(elevator);
        }
    }

    // EXTERNAL request
    public Optional<String> requestElevator(int currentFloor, Direction direction){
        System.out.println("\n EXTERNAL REQUEST: User at floor " + currentFloor + " wants to go " + direction);
        Request request = new Request(RequestSource.EXTERNAL, currentFloor, direction);

        // Use strategy to find the best elevator
        Optional<Elevator>selectedElevator = selectionStrategy.selectElevator(new ArrayList<>(elevators.values()), request);
        if(selectedElevator.isPresent()){
            selectedElevator.get().addRequest(request);
            return Optional.of(selectedElevator.get().getId());
        } else {
            System.out.println("System busy. Please wait");
        }
        return Optional.empty();
    }

    // INTERNAL request
    public void selectFloor(String elevatorId, int destinationFloor){
        System.out.println("\n INTERNAL REQUEST: User in Elevator: " + elevatorId + " selected floor " + destinationFloor);
        Request request = new Request(RequestSource.INTERNAL, destinationFloor, Direction.IDLE);

        Elevator elevator = elevators.get(elevatorId);
        if(elevator!=null){
            elevator.addRequest(request);
        } else {
            System.out.println("Invalid elevator ID");
        }
    }

    public void shutdown(){
        System.out.println("Shutting down elevator system...");
        for(Elevator elevator: elevators.values()){
            elevator.stopElevator();
        }
        executorService.shutdown();
    }

}
