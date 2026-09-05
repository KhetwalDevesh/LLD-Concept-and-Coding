package ElevatorSystem2.strategy;

import java.util.List;
import java.util.Optional;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;

public class NearestSelectionStrategy implements ElevatorSelectionStrategy {
    @Override
    public Optional<Elevator>selectElevator(List<Elevator>elevators, Request request){
        Elevator bestElevator = null;
        int minDistance = Integer.MAX_VALUE;
        for(Elevator elevator: elevators){
            if(isSuitable(elevator, request)){
                int distance = Math.abs(elevator.getCurrentFloor() - request.getTargetFloor());
                if(distance < minDistance){
                    minDistance = distance;
                    bestElevator = elevator;
                }
            }
        }
        return Optional.ofNullable(bestElevator);
    }

    public boolean isSuitable(Elevator elevator, Request request){
        if(elevator.getDirection() == Direction.IDLE){
            return true;
        }
        if(elevator.getDirection() == request.getDirection()){
            if(request.getDirection() == Direction.UP && request.getTargetFloor() > elevator.getCurrentFloor()){
                return true;
            }
            if(request.getDirection() == Direction.DOWN && request.getTargetFloor() < elevator.getCurrentFloor()){
                return true;
            }
        }
        return false;
    }
}
