package loveForGimble;

import java.util.ArrayList;
import java.util.List;

public class TimeKeeper {

    private final List<TimeListener> listeners = new ArrayList<>();


    public void addListener(TimeListener listener) {
        listeners.add(listener);
    }

    public void removeListener(TimeListener listener) {
        listeners.remove(listener);
    }

    // Call this whenever a "tick" happens
    public void tick() {
        notifyListeners();
    }

    private void notifyListeners() {
        for (TimeListener listener : listeners) {
            listener.onTick();
        }
    }
}
