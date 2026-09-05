package ElevatorSystem2.state;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.enums.RequestSource;
import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;

public class MovingUpState implements ElevatorState {
    @Override
    public void move(Elevator elevator){
        if(elevator.getUpRequests().isEmpty()){
            elevator.setState(new IdleState());
            return;
        }
        Integer nextFloor = elevator.getUpRequests().first();
        elevator.setCurrentFloor(elevator.getCurrentFloor()+1);

        if(elevator.getCurrentFloor() == nextFloor){
            System.out.println("Elevator: " + elevator.getId() + " stopped at floor " + nextFloor);
            elevator.getUpRequests().pollFirst();
        }
    }

    @Override
    public void addRequest(Elevator elevator, Request request){
        // Internal requests always get added to the appropriate queue
        if(request.getSource() == RequestSource.INTERNAL){
            if(request.getTargetFloor() > elevator.getCurrentFloor()){
            elevator.getUpRequests().add(request.getTargetFloor());
        } else {
            elevator.getDownRequests().add(request.getTargetFloor());
        }
        return;
        }

        // External Requests
        if(request.getDirection() == Direction.UP && request.getTargetFloor() >= elevator.getCurrentFloor()){
            elevator.getUpRequests().add(request.getTargetFloor());
        } else {
            elevator.getDownRequests().add(request.getTargetFloor());
        }
    }

    @Override
    public Direction getDirection(){
        return Direction.UP;
    }
}
