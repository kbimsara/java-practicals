package studentDetails;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnect {
    
    // DATABASE CONNECTION METHOD FOR GET DATABASE CONNECTION TO THE FRAMES AND CLASSES
    public Connection getConnection() {
        
        // CONNECTION VARIABLE
        Connection con;
        
        // TRY TO GET CONNECTION THROUGHT THE JDBC URL
        try {
            
            // GETTING CONNECTION THROUGH THE JDBC URL AND WITH THE HELP OF THE DRIVER MANAGER 
            con = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/ruwanpg?", "root", "");
            
            // RETURNING THE CONNECTION TO THE OTHER CLASSES AND FRAMES
            return con;
            
        // IF CONNECTION UNSUCCESSFULL CATCH THE BUG
        } catch (SQLException e) {
            
            // DISPLAY MESSAGE TO USER
            JOptionPane.showMessageDialog(null, "Database is not connected");
            
            // RETURN NULL CONNECTION TO CLASSES AND FRAMES
            return null;
        }
    }
    
}
