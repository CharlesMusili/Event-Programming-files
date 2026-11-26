import java.util.ArrayList;
import java.util.List;

public class StatusPublisher {
    private final List<StatusChangeListener> listeners = new ArrayList<>();

    // Method to add a new listener
    public synchronized void addStatusChangeListener(StatusChangeListener listener) {
        listeners.add(listener);
    }

    // Method to remove a listener
    public synchronized void removeStatusChangeListener(StatusChangeListener listener) {
        listeners.remove(listener);
    }

    // Method to trigger and propagate the event
    public void changeStatus(String newStatus) {
        System.out.println("Publisher: Status change detected. Notifying listeners...");
        StatusChangeEvent event = new StatusChangeEvent(this, "Status changed to: " + newStatus);
        
        // Propagate the event to all registered listeners
        notifyListeners(event);
    }

    private void notifyListeners(StatusChangeEvent event) {
        List<StatusChangeListener> listenersCopy;
        
        // Create a thread-safe copy of the listeners list
        synchronized (this) {
            listenersCopy = new ArrayList<>(listeners);
        }

        // Notify each listener
        for (StatusChangeListener listener : listenersCopy) {
            listener.statusChanged(event);
        }
    }
}
