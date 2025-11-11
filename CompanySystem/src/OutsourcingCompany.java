import java.util.List;
import java.util.Arrays;

public class OutsourcingCompany extends Company {
    @Override
    public List<Employee> getEmployees() {
        return Arrays.asList(new Programmer(), new Tester());
    }
}
