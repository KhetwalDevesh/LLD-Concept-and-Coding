package ElevatorSystem.strategy;

import java.util.List;
import java.util.Optional;

import ElevatorSystem.Elevator;
import ElevatorSystem.models.Request;

public interface ElevatorSelectionStrategy {
    Optional<Elevator> selectElevator(List<Elevator> elevators, Request request);
}
