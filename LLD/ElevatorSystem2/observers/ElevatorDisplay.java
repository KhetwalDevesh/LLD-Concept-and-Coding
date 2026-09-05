package ElevatorSystem2.observers;

import ElevatorSystem2.models.Elevator;

public class ElevatorDisplay implements ElevatorObserver {
    @Override
    public void update(Elevator elevator){
        System.out.println("[DISPLAY] Elevator " + elevator);
    }
}
