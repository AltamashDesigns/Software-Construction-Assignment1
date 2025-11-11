public class Human implements Driver {
    @Override
    public void navigate(String destination) {
        System.out.println("Human Driver: driving manually to " + destination);
    }
}
