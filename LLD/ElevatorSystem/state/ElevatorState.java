package ElevatorSystem.state;

import ElevatorSystem.Elevator;
import ElevatorSystem.enums.Direction;
import ElevatorSystem.models.Request;

public interface ElevatorState {
    void move(Elevator elevator);
    void addRequest(Elevator elevator, Request request);
    Direction getDirection();
}
