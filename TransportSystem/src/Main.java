public class Main {
    public static void main(String[] args) {
        Engine combustion = new CombustionEngine();
        Engine electric = new ElectricEngine();
        Driver human = new Human();
        Driver robot = new Robot();

        Transport truck = new Transport(combustion, human);
        truck.deliver("Karachi", "Food Supplies");

        Transport drone = new Transport(electric, robot);
        drone.deliver("Islamabad", "Medical Supplies");
    }
}
