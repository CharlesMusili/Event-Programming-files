import java.util.EventObject;

public class StatusChangeEvent extends EventObject {
    private final String message;

    public StatusChangeEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}