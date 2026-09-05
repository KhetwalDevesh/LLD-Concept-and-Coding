package ElevatorSystem2.strategy;

import java.util.List;
import java.util.Optional;

import ElevatorSystem2.models.Elevator;
import ElevatorSystem2.models.Request;

public interface ElevatorSelectionStrategy {
    Optional<Elevator>selectElevator(List<Elevator>elevators, Request request);
}
