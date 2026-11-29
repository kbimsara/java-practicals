
import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnector {

    public Connection databaseConnector() {
        Connection con;
        try {
            con = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/ruwanpg?", "root", "");
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
