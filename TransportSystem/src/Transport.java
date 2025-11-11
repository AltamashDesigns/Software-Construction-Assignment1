public class Transport {
    private Engine engine;
    private Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("Starting delivery of " + cargo + " to " + destination + ".");
        driver.navigate(destination);
        engine.move();
        System.out.println("Delivery of " + cargo + " completed to " + destination + ".\n");
    }
}
