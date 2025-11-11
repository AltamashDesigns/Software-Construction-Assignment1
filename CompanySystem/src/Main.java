public class Main {
    public static void main(String[] args) {
        Company gameDev = new GameDevCompany();
        Company outsourcing = new OutsourcingCompany();

        System.out.println("=== Game Development Company Workflow ===");
        gameDev.createSoftware();

        System.out.println("=== Outsourcing Company Workflow ===");
        outsourcing.createSoftware();
    }
}
