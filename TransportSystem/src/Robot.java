public class Robot implements Driver {
    @Override
    public void navigate(String destination) {
        System.out.println("Robot Driver: navigating automatically to " + destination);
    }
}
