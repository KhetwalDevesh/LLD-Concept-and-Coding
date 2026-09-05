package ElevatorSystem2.models;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.enums.RequestSource;

public class Request {
    private final RequestSource source;
    private final int targetFloor;
    private final Direction direction;

    public Request(RequestSource source, int targetFloor, Direction direction){
        this.source = source;
        this.targetFloor = targetFloor;
        this.direction = direction;
    }

    public Direction getDirection(){
        return direction;
    }

    public RequestSource getSource(){
        return source;
    }

    public int getTargetFloor(){
        return targetFloor;
    }
}
