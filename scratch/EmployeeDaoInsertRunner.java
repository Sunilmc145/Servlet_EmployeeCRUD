import com.rcb.daos.EmployeeDaoImpl;
import com.rcb.models.Employee;

public class EmployeeDaoInsertRunner {
    public static void main(String[] args) {
        try {
            EmployeeDaoImpl dao = new EmployeeDaoImpl();
            Employee e = new Employee();
            e.setName("Test User");
            e.setEmail("testuser@example.com");
            e.setSalary(1234.56);
            e.setDepartment("QA");
            int rows = dao.insert(e);
            System.out.println("Inserted rows: " + rows);
            System.out.println("New employee id: " + e.getId());
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}
