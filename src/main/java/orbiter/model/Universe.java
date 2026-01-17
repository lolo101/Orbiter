package orbiter.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Universe {

    private final double dt = 0.1;

    private final List<Body> bodies = new ArrayList<>();

    private final List<UniverseListener> listeners = new ArrayList<>();

    public Universe(List<? extends Body> bodies) {
        this.bodies.addAll(bodies);
    }

    public void step() {
        bodies.forEach(b -> b.interact(bodies));

        // Here we have all required information at t
        fireStepCompleteEvent();

        bodies.forEach(b -> b.applyDynamics(dt));
    }

    public void add(UniverseListener listener) {
        listeners.add(listener);
    }

    public void remove(UniverseListener listener) {
        listeners.remove(listener);
    }

    private void fireStepCompleteEvent() {
        listeners.forEach(UniverseListener::stepComplete);
    }
}
