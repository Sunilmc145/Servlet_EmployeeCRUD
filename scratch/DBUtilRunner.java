import com.rcb.daos.DBUtil;
import java.sql.Connection;

public class DBUtilRunner {
    public static void main(String[] args) {
        try {
            Connection c = DBUtil.getConnection();
            System.out.println("Got connection: " + c);
            if (c != null) c.close();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}
