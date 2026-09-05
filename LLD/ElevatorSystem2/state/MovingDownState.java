package ElevatorSystem2.state;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.enums.RequestSource;
import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;

public class MovingDownState implements ElevatorState{
    @Override
    public void move(Elevator elevator){
        if(elevator.getDownRequests().isEmpty()){
            elevator.setState(new IdleState());
            return;
        }
        int nextFloor = elevator.getDownRequests().first();
        elevator.setCurrentFloor(elevator.getCurrentFloor()-1);
        if(elevator.getCurrentFloor() == nextFloor){
            System.out.println("Elevator: " + elevator.getId() + " stopped at floor: " + elevator.getCurrentFloor());
            elevator.getDownRequests().pollFirst();
        }
    }

    @Override
    public void addRequest(Elevator elevator, Request request){
        if(request.getSource() == RequestSource.INTERNAL){
            if(request.getTargetFloor() < elevator.getCurrentFloor()){
                elevator.getDownRequests().add(request.getTargetFloor());
            } else {
                elevator.getUpRequests().add(request.getTargetFloor());
            }
        } else {
            if(request.getDirection() == Direction.DOWN && request.getTargetFloor() < elevator.getCurrentFloor()){
                elevator.getDownRequests().add(request.getTargetFloor());
            } else {
                elevator.getUpRequests().add(request.getTargetFloor());
            }
        }
    }

    @Override
    public Direction getDirection(){
        return Direction.DOWN;
    }
}
