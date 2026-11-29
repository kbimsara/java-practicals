/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Tyche
 */
public class DatabaseConnector {
    
    public Connection databaseConnection() {
        
        Connection con = null;
        
        try {
            // My Driver Name
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tyche?autoReconnect=false&useSSL=false", "root", "");
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return con;
    }
}

/*
Exception
 

Message:
    java.lang.ClassNotFoundException: com.mysql.jdbc.Driver
Level:
    SEVERE
Stack Trace:
com.mysql.jdbc.Driver
    com.jaspersoft.ireport.designer.connection.JDBCConnection.loadDriver(JDBCConnection.java:63)
    com.jaspersoft.ireport.designer.connection.JDBCConnection.getConnection(JDBCConnection.java:126)
    com.jaspersoft.ireport.designer.data.fieldsproviders.SQLFieldsProvider.getFields(SQLFieldsProvider.java:114)
    com.jaspersoft.ireport.designer.connection.JDBCConnection.readFields(JDBCConnection.java:472)
    com.jaspersoft.ireport.designer.wizards.ConnectionSelectionWizardPanel.validate(ConnectionSelectionWizardPanel.java:146)
    org.openide.WizardDescriptor$11.run(WizardDescriptor.java:1434)
    org.openide.util.RequestProcessor$Task.run(RequestProcessor.java:1418)
    org.netbeans.modules.openide.util.GlobalLookup.execute(GlobalLookup.java:45)
    org.openide.util.lookup.Lookups.executeWith(Lookups.java:278)
    org.openide.util.RequestProcessor$Processor.run(RequestProcessor.java:2033)*/
