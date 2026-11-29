package studentDetails;

import java.awt.HeadlessException;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class StudentDetails extends javax.swing.JFrame {

    // CREATE CONNECTION OBJECT TO GET CONNECTION
    Connection con = new DBConnect().getConnection();

    // CONSTRUCTOR (THE FIRST POINT THE PROGRAM LOADING)
    public StudentDetails() {

        // CREATING UI DESIGN
        initComponents();

        // SET DATA IN THE TABLE (ALL DATA)
        show_details_jTable("select a.Id,a.fname,a.lname,b.sub1,b.sub2,b.sub3 FROM sub b INNER JOIN st a ON a.id=b.stid;");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jText = new javax.swing.JTextField();
        jComboBox = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jFname = new javax.swing.JTextField();
        jId = new javax.swing.JTextField();
        jLname = new javax.swing.JTextField();
        jAge = new javax.swing.JTextField();
        jInsert = new javax.swing.JButton();
        jUpdate = new javax.swing.JButton();
        jDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable(){
            publiv boolean isCellEditable(int row,int column){
                return false;
            }
        };
        jDelete1 = new javax.swing.JButton();
        jDelete2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel1.setText("Student Details Form");

        jText.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                jTextCaretUpdate(evt);
            }
        });

        jComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "id", "first_name", "last_name", "age" }));

        jLabel2.setText("ID");

        jLabel3.setText("First Name");

        jLabel4.setText("Last Name");

        jLabel5.setText("Age");

        jInsert.setText("Insert");
        jInsert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jInsertActionPerformed(evt);
            }
        });

        jUpdate.setText("Update");
        jUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jUpdateActionPerformed(evt);
            }
        });

        jDelete.setText("Delete");
        jDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jDeleteActionPerformed(evt);
            }
        });

        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "First Name", "Last Name", "Age"
            }
        ));
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable);

        jDelete1.setText("Clear");
        jDelete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jDelete1ActionPerformed(evt);
            }
        });

        jDelete2.setText("Print");
        jDelete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jDelete2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jText))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                        .addComponent(jInsert)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jUpdate)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jDelete)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDelete1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDelete2))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jFname, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jId, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 84, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLname, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jAge, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jFname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jInsert)
                            .addComponent(jUpdate)
                            .addComponent(jDelete)
                            .addComponent(jDelete1)
                            .addComponent(jDelete2))
                        .addGap(0, 10, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // EVENT FOR TABLE ROW CLICK
    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked

        // GET SELECTED ROW 
        int i = jTable.getSelectedRow();
        
        // GET TABLE MODEL
        TableModel model = jTable.getModel();
        
        // SET FIELDS DATA WITH THE TABLE DATA
        jId.setText(model.getValueAt(i, 0).toString());
        jFname.setText(model.getValueAt(i, 1).toString());
        jLname.setText(model.getValueAt(i, 2).toString());
        jAge.setText(model.getValueAt(i, 3).toString());
    }//GEN-LAST:event_jTableMouseClicked

    // EVENT FOR INSERT BUTTON
    private void jInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jInsertActionPerformed
        
        // CHECCK THE VALIDATION
        if (validateData(1)) {
            
            try {
            
                // CREATE A PREPARED STATEMENT OBJECT
                PreparedStatement pstmt;
                
                // CREATE THE BASE INSERT QUERY
                String query = "INSERT INTO student VALUES (null,?,?,?)";
                
                // INITIALIZE THE PREPARED STATEMENT OBJECT
                pstmt = con.prepareStatement(query);
                
                // SETTING DATA TO PREPARED STATEMENT
                pstmt.setString(1, jFname.getText().trim());
                pstmt.setString(2, jLname.getText().trim());
                pstmt.setString(3, jAge.getText().trim());
                
                // EXECUTING THE STATEMENT
                pstmt.execute();
                
                // DISPLAY SUCCESS MESSAGE
                JOptionPane.showMessageDialog(this, "Student Added");
                
                // UPDATE TABLE TO VIEW LATEST DATA
                show_details_jTable("SELECT * FROM student");
                
            // CATCH IF ANY ERROR CAUSE
            } catch (HeadlessException | SQLException e) {
                
                // DISPLAY ERROR TO USER 
                JOptionPane.showMessageDialog(this, "Error : " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jInsertActionPerformed

    // EVENT FOR UPDATE BUTTON
    private void jUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUpdateActionPerformed
        
        // CHECCK THE VALIDATION
        if (validateData(2)) {
            
            try {
                
                // CREATE A PREPARED STATEMENT OBJECT
                PreparedStatement pstmt;
                
                // CREATE THE BASE UPDATE QUERY
                String query = "UPDATE student SET first_name=?, last_name=?, age=? WHERE id=?";
                
                // INITIALIZE THE PREPARED STATEMENT OBJECT
                pstmt = con.prepareStatement(query);
                
                // SETTING DATA TO PREPARED STATEMENT
                pstmt.setString(1, jFname.getText().trim());
                pstmt.setString(2, jLname.getText().trim());
                pstmt.setString(3, jAge.getText().trim());
                pstmt.setString(4, jId.getText().trim());
                
                // EXECUTING THE STATEMENT
                pstmt.execute();
                
                // DISPLAY SUCCESS MESSAGE
                JOptionPane.showMessageDialog(this, "Student Updated");
                
                // UPDATE TABLE TO VIEW LATEST DATA
                show_details_jTable("SELECT * FROM student");
                
            // CATCH IF ANY ERROR CAUSE
            } catch (HeadlessException | SQLException e) {
                
                // DISPLAY ERROR TO USER 
                JOptionPane.showMessageDialog(this, "Error : " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jUpdateActionPerformed

    // EVENT FOR DELETE BUTTON
    private void jDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDeleteActionPerformed
        
        // CHECCK THE VALIDATION
        if (jId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter ID");
            return;
        }
        
        try {
            
            // CREATE A PREPARED STATEMENT OBJECT
            PreparedStatement pstmt;
            
            // CREATE THE BASE DELETE QUERY
            String query = "DELETE FROM student WHERE id=?";
            
            // INITIALIZE THE PREPARED STATEMENT OBJECT
            pstmt = con.prepareStatement(query);
            
            // SETTING DATA TO PREPARED STATEMENT
            pstmt.setString(1, jId.getText().trim());
            
            // EXECUTING THE STATEMENT
            pstmt.execute();
            
            // DISPLAY SUCCESS MESSAGE
            JOptionPane.showMessageDialog(this, "Student Deleted");
            
            // UPDATE TABLE TO VIEW LATEST DATA
            show_details_jTable("SELECT * FROM student");
            
        // CATCH IF ANY ERROR CAUSE
        } catch (HeadlessException | SQLException e) {
            
            // DISPLAY ERROR TO USER 
            JOptionPane.showMessageDialog(this, "Error : " + e.getMessage());
        }

    }//GEN-LAST:event_jDeleteActionPerformed

    // EVENT FOR SEARCHING TEXTVIEW
    private void jTextCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_jTextCaretUpdate
        
        // CHECK IF THE USER SEARCHING THE VIEW
        if (jText.getText().isEmpty()) {
            
            // IF NOT SEARCHING SHOW ALL DATA IN THE TABLE
            show_details_jTable("SELECT * FROM student");
        } else {
            
            // GET THE DATABASE COLUMN TO A VARIABLE
            String key = jComboBox.getSelectedItem().toString();
            
            // GET THE SEARCH VALUE TO A VARIABLE
            String value = jText.getText();
            
            // VIEW DETAILS WITH THE SEARCH QUERY (SELECT QUERY)
            show_details_jTable("SELECT * FROM student WHERE " + key + " LIKE '%" + value + "%'");
        }
    }//GEN-LAST:event_jTextCaretUpdate

    // CLEAR DATA IN THE TEXT FIELDS METHOD
    private void jDelete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDelete1ActionPerformed
        jId.setText("");
        jFname.setText("");
        jLname.setText("");
        jAge.setText("");
    }//GEN-LAST:event_jDelete1ActionPerformed

    private void jDelete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDelete2ActionPerformed
        // TODO add your handling code here:
        try{
            InputStream in=new FileInputStream(new File("report1.jrxml"));
            
            JasperDesign jd=JRXmlLoader.load(in);
            String sql="SELECT * FROM st WHERE Id";
            
        }
    }//GEN-LAST:event_jDelete2ActionPerformed

    // MAIN METHOD
    public static void main(String args[]) {
        
        // APPLY NIMBUS STYLE TO THE FRAME
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        // LOAD THE FRAME CONSTRUCTOR
        java.awt.EventQueue.invokeLater(() -> {
            new StudentDetails().setVisible(true);
        });
    }

    // DATA RETRIVING METHOD
    private ArrayList<Student> getStudentList(String query) {
        
        // CREATE AN ARRAYLIST THE TYPE OF OUR MODELCLASS
        ArrayList<Student> userList = new ArrayList();
        
        // CREATE VARIABLES FOR RETRIVE DATA
        Statement st;
        ResultSet rs;
        
        try {
            
            // INITIALIZE VARIABLES
            st = con.createStatement();
            rs = st.executeQuery(query);
            
            // CREATE A DATA MODEL OBJECT
            Student students;
            
            // GET ALL DATA TO ARRAYLIST WITH WHILE LOOP
            while (rs.next()) {
                
                // ADD DATA TO THE MODEL AND THEN ADD THE MODEL TO THE ARRAY LIST
                students = new Student(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4));
                userList.add(students);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        
        // RETURN THE ARRAYLIST TO USE
        return userList;
    }
    
    // DATA RETRIVING METHOD
    private ArrayList<Model_1> getmodelList(String query) {
        
        // CREATE AN ARRAYLIST THE TYPE OF OUR MODELCLASS
        ArrayList<Model_1> userList = new ArrayList();
        
        // CREATE VARIABLES FOR RETRIVE DATA
        Statement st;
        ResultSet rs;
        
        try {
            
            // INITIALIZE VARIABLES
            st = con.createStatement();
            rs = st.executeQuery(query);
            
            // CREATE A DATA MODEL OBJECT
            Model_1 students;
            
            // GET ALL DATA TO ARRAYLIST WITH WHILE LOOP
            while (rs.next()) {
                
                // ADD DATA TO THE MODEL AND THEN ADD THE MODEL TO THE ARRAY LIST
                students = new Model_1(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
                userList.add(students);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        
        // RETURN THE ARRAYLIST TO USE
        return userList;
    }

    // UPDATE TABLE VIEW METHOD
    private void show_details_jTable1(String query) {
        
        // CREATE AN ARRAYLIST THE TYPE OF OUR MODELCLASS
        ArrayList<Student> list = getStudentList(query);
        
        // CREATE TABLE MODEL
        DefaultTableModel model = (DefaultTableModel) jTable.getModel();
        
        // CREAET OBJECT TO SET DATA TEMPORARALY
        Object[] col = new Object[4];
        
        // CLEAR TABLE DATA TO BEGIN WITH 0
        model.setRowCount(0);

        // ADD DATA TO TABLE ROW BY ROW 
        for (int i = 0; i < list.size(); i++) {
            col[0] = list.get(i).getId();
            col[1] = list.get(i).getFname();
            col[2] = list.get(i).getLname();
            col[3] = list.get(i).getAge();

            model.addRow(col);
        }
    }
    
    private void show_details_jTable(String query) {
        
        // CREATE AN ARRAYLIST THE TYPE OF OUR MODELCLASS
        ArrayList<Model_1> list = getmodelList(query);
        
        // CREATE TABLE MODEL
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Fname","Lname","Sub1","Sub2","Sub3"},0);
        jTable.setModel(model);
        
        // CREAET OBJECT TO SET DATA TEMPORARALY
        Object[] col = new Object[6];
        
        // CLEAR TABLE DATA TO BEGIN WITH 0
        model.setRowCount(0);

        // ADD DATA TO TABLE ROW BY ROW 
        for (int i = 0; i < list.size(); i++) {
            col[0] = list.get(i).getId();
            col[1] = list.get(i).getFname();
            col[2] = list.get(i).getLname();
            col[3] = list.get(i).getSub1();
            col[4] = list.get(i).getSub2();
            col[5] = list.get(i).getSub3();

            model.addRow(col);
        }
    }

    // VALIDATION MMETHOD
    private boolean validateData(int x) {
        if (x == 2) {
            if (jId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter ID");
                return false;
            }
        }
        ArrayList<Student> data = getStudentList("SELECT * FROM student WHERE id='" + jId.getText() + "'");
        if (data.size() == 1) {
            JOptionPane.showMessageDialog(this, "This ID has inserted already!");
            return false;
        }

        if (jFname.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter First Name");
            return false;
        }
        if (!Pattern.matches("[A-Z a-z]+", jFname.getText())) {
            JOptionPane.showMessageDialog(this, "Invalid First Name");
            return false;
        }
        if (jLname.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Last Name");
            return false;
        }
        if (!Pattern.matches("[A-Z a-z]+", jLname.getText())) {
            JOptionPane.showMessageDialog(this, "Invalid Last Name");
            return false;
        }
        if (jAge.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Age");
        }

        /*
        try{
            Integer.parseInt(jAge.getText());
        } catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Invalid Age Name");
            return false;
        }
         */
        return true;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField jAge;
    private javax.swing.JComboBox<String> jComboBox;
    private javax.swing.JButton jDelete;
    private javax.swing.JButton jDelete1;
    private javax.swing.JButton jDelete2;
    private javax.swing.JTextField jFname;
    private javax.swing.JTextField jId;
    private javax.swing.JButton jInsert;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField jLname;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable;
    private javax.swing.JTextField jText;
    private javax.swing.JButton jUpdate;
    // End of variables declaration//GEN-END:variables
}
