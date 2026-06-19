package service.registry;

public interface Service {
    /**
     * Initialize the service.
     */
    void initialize();

    /**
     * Shut down the service.
     */
    void shutdown();

    /**
     * Check if the service is running.
     * 
     * @return true if the service is running, false otherwise
     */
    boolean isRunning();
}
