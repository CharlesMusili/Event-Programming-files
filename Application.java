public class Application {
    public static void main(String[] args) {
        // 1. Create the event source (publisher)
        StatusPublisher publisher = new StatusPublisher();

        // 2. Create the event listeners
        Logger logger = new Logger();
        Notifier notifier = new Notifier();

        // 3. Register listeners with the publisher
        publisher.addStatusChangeListener(logger);
        publisher.addStatusChangeListener(notifier);

        // 4. Trigger a custom event
        System.out.println("Main: Application is running.");
        publisher.changeStatus("Initializing");

        // 5. Trigger another event
        System.out.println("\nMain: A new action occurs.");
        publisher.changeStatus("Processing completed");
    }
}

 