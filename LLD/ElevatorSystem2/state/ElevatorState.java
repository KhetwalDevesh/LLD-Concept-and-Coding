package ElevatorSystem2.state;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;

public interface ElevatorState {
    void move(Elevator elevator);
    void addRequest(Elevator elevator, Request request);
    Direction getDirection();
}
