import java.util.List;
import java.util.Arrays;

public class GameDevCompany extends Company {
    @Override
    public List<Employee> getEmployees() {
        return Arrays.asList(new Designer(), new Artist());
    }
}
