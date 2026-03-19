package health_center_final;
import health_center_final.IndividualRecords;
import health_center_final.Persons;
import health_center_final.Services;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class GUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI.class.getName());
        Persons record;
        
        
    public GUI() {
        initComponents();
                loadTable();
         displayExcisting();
         
          
    }
    
     public void displayExcisting(){
    DefaultTableModel model = (DefaultTableModel) tblRecords.getModel();
    model.setRowCount(0);
    
     try (BufferedReader reader = new BufferedReader(new FileReader ("Health_Center_Records.txt"))){
        
        String line;
        
        while((line = reader.readLine())!= null){
            String[] data = line.split("\t\t");
            
            if(data.length == model.getColumnCount()){
                model.addRow(data);
            } else{
            System.out.println("Mismatch" + line);
            }
            
           
        }
    
    
    }catch(Exception e){
        e.printStackTrace();
    
    }    
    
    }
    
   
    public void loadTable() {
    DefaultTableModel model = (DefaultTableModel) tblRecords.getModel();
    model.setRowCount(0);   
    for (Persons p : IndividualRecords.getRecord()) {

        Object[] row = {
            p.getBarangayID(),
            p.getmobile(),
            p.getlastname(),
            p.getfirstname(),
            p.getage(),
            p.getsex(),
            p.getaddress(),
            p.getcomplaint(),
            p.getmedicalHistory(),
            
            p.getweight(),
            p.getheight(),
            p.getbodyTemp(),
            p.getpulseRate(),
            p.getrespirationRate(),
            p.getbloodPressure(),
            
            p.getservice(), 
            p.getmadicine_supplyGiven(),
            p.getreferal()
        };

        model.addRow(row);
    }
}
      
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        search = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRecords = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        SAVE = new javax.swing.JButton();
        DELETE = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 255, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Account Search"));

        searchButton.setText("Search");
        searchButton.addActionListener(this::searchButtonActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(search)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(searchButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(searchButton)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jButton2.setBackground(new java.awt.Color(0, 255, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setText("FOR CONSULTATION");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 192, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jScrollPane1.setBackground(new java.awt.Color(0, 204, 153));
        jScrollPane1.setForeground(new java.awt.Color(0, 255, 153));

        tblRecords.setBackground(new java.awt.Color(204, 255, 204));
        tblRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Barangay ID", "Mobile#", "Last Name", "First Name", "Age", "Sex", "Address", "Complaint", "Medical History", "Weight", "Height", "Body Temp.", "Pulse Rate", "Respiration Rate", "Blood Pressure", "Service Taken", "Medicine & Supply", "Referral"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRecords.setShowGrid(true);
        jScrollPane1.setViewportView(tblRecords);

        jPanel3.setBackground(new java.awt.Color(51, 255, 204));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("BARANGAY HEALTH CENTER DAILY LOG");

        SAVE.setText("SAVE");
        SAVE.addActionListener(this::SAVEActionPerformed);

        DELETE.setText("DELETE");
        DELETE.addActionListener(this::DELETEActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 725, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(SAVE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DELETE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(SAVE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(28, 28, 28))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(DELETE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Services s = new Services();
        s.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
                   String searchID = search.getText();
            
            String[] result = IndividualRecords.searchBarangayID(searchID);
            
            if (result != null){
                modifyAccountFinal modifyAccount = new modifyAccountFinal(result);
                modifyAccount.setVisible(true);
            
            }
            else {
                JOptionPane.showMessageDialog(null, "Barangay ID Not Found!");
            }
            
            this.dispose();
    }//GEN-LAST:event_searchButtonActionPerformed

    private void SAVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAVEActionPerformed
        try{        
      BufferedWriter writer = new BufferedWriter(new FileWriter("Health_Center_Records.txt",true));      
      for (Persons person : IndividualRecords.getRecord()){          
          
                        writer.write( 
                                String.valueOf(person.getBarangayID().toUpperCase())+ "\t\t" + 
                                String.valueOf(person.getmobile().toUpperCase()) + "\t\t" + 
                                String.valueOf(person.getlastname().toUpperCase())+ "\t\t" +
                                String.valueOf(person.getfirstname().toUpperCase()) + "\t\t" +
                                String.valueOf(person.getage()) + "\t\t" + 
                                String.valueOf(person.getsex().toUpperCase())+ "\t\t" +
                                String.valueOf(person.getaddress().toUpperCase())+ "\t\t" +
                                String.valueOf(person.getcomplaint().toUpperCase()) + "\t\t" + 
                                String.valueOf(person.getmedicalHistory().toUpperCase()) + "\t\t" + 
                                        
                                String.valueOf(person.getweight()) + "\t\t" + 
                                String.valueOf(person.getheight()) + "\t\t" + 
                                String.valueOf(person.getbodyTemp()) + "\t\t" + 
                                String.valueOf(person.getpulseRate()) + "\t\t" + 
                                String.valueOf(person.getbloodPressure()) + "\t\t"+ 
                                String.valueOf(person.getrespirationRate()) + "\t\t"+
                                        
                                String.valueOf(person.getservice().toUpperCase()) + "\t\t" + 
                                String.valueOf(person.getmadicine_supplyGiven())+ "\t\t" +
                                String.valueOf(person.getreferal())+ "\t\t"
                        );
                writer.newLine();
  
      }
       writer.close();
            JOptionPane.showMessageDialog(null, "Successfully Saved");
      
      } catch ( Exception e){
        e.printStackTrace();
             JOptionPane.showMessageDialog(null, "Unseccessful");
      }

        
        loadTable();
         displayExcisting();
        
        
    }//GEN-LAST:event_SAVEActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
         int row  = tblRecords.getSelectedRow();
       
       if (row == -1) {
           JOptionPane.showMessageDialog(this, "Selected a row first!");
           return;
       } 
       String id = tblRecords.getValueAt(row, 0).toString();
       
       boolean deleted = IndividualRecords.removeRecord(id);
                  IndividualRecords.deleteRecord(id);
          
            JOptionPane.showMessageDialog(this, "Deleted Successfully!");
       
        loadTable();
         displayExcisting();
    }//GEN-LAST:event_DELETEActionPerformed

  
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new GUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DELETE;
    private javax.swing.JButton SAVE;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField search;
    private javax.swing.JButton searchButton;
    private javax.swing.JTable tblRecords;
    // End of variables declaration//GEN-END:variables
}
