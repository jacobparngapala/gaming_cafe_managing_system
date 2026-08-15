/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gaming_cafe_managing_system_1;

/**
 *
 * @author jvest
 */
import java.awt.Image;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
public class orderPage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(orderPage.class.getName());

    /**
     * Creates new form orderPage
     */
    
    private void loadImage() {
        try {
            
            ImageIcon icon =  new ImageIcon(getClass().getResource("/resources/images/banner_2.png"));
            Image img = icon.getImage();
            Image resized = img.getScaledInstance(
                    jLabel5.getPreferredSize().width,
                    jLabel5.getPreferredSize().height,
                    Image.SCALE_SMOOTH
            );
            jLabel5.setText("");
            jLabel5.setIcon(new ImageIcon(resized));
        } catch (Exception e) {
            System.out.println("Image Failed to Load!");
        }
    }
    
    private static class MenuRow {
        int itemId;
        String name;
        double price;
        JSpinner spinner;
        
        MenuRow(int itemId, String name, double price, JSpinner spinner) {
            this.itemId = itemId;
            this.name = name;
            this.price = price;
            this.spinner = spinner;
        }
    }
    
    private final List<MenuRow> menuRows = new ArrayList<>();
    
    private final boolean isMember = (sessionData.ign != null && !sessionData.ign.isEmpty());
    
    public orderPage() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        loadImage();
        
        jLabel3.setVisible(isMember);
        
        loadMenuItems();
    }
    
    Connection con;
    private void loadMenuItems() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        
        String db = "jdbc:mysql://localhost/gaming_cafe";
        String user = "root";
        String pass = "";
        
        try {
            con = DriverManager.getConnection(db, user, pass);
            PreparedStatement pst = con.prepareStatement(
                    "SELECT item_id, name, category, price " +
                    "FROM menu_items ORDER BY category, name"
            );
            ResultSet rs = pst.executeQuery();
            String lastCategory = "";
            
            while (rs.next()) {
                int itemId = rs.getInt("item_id");
                String name = rs.getString("name");
                String category = rs.getString("category");
                double price = rs.getDouble("price");
                
                if (!category.equals(lastCategory)) {
                    JLabel catLabel = new JLabel(" " + category.toUpperCase());
                    catLabel.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 10));
                    catLabel.setForeground(new java.awt.Color(102, 225, 225));
                    catLabel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                    menuPanel.add(catLabel);
                    
                    JSeparator sep = new JSeparator();
                    sep.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 1));
                    menuPanel.add(sep);
                    
                    lastCategory = category;
                }
                
                JPanel row = new JPanel(new java.awt.BorderLayout(8, 10));
                row.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 36));
                row.setBorder(BorderFactory.createEmptyBorder(3, 12, 3, 10));
                row.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                row.setOpaque(false);
                
                JLabel itemLabel = new JLabel(
                        String.format(
                                "<html>%s &nbsp;<span style='color:#888888'>\u20b1%.2f</span></html>",
                                name, price
                        )
                );
                itemLabel.setFont(new java.awt.Font("Verdana", java.awt.Font.PLAIN, 11));
                
                JSpinner spinner = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
                spinner.setPreferredSize(new java.awt.Dimension(65, 26));
                spinner.addChangeListener(e -> updateTotal());
                
                MenuRow menuRow = new MenuRow(itemId, name, price, spinner);
                menuRows.add(menuRow);
                
                row.add(itemLabel, java.awt.BorderLayout.CENTER);
                row.add(spinner, java.awt.BorderLayout.EAST);
                menuPanel.add(row);
            }
            
            rs.close();
            pst.close();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Could not load menu: " + ex.getMessage());
        }
        
        jScrollPane1.setViewportView(menuPanel);
    }
    
    private void updateTotal() {
        double total = 0;
        for (MenuRow r : menuRows) {
            total += r.price * (int) r.spinner.getValue();
        }
        if (isMember) total *= 0.80;
        jLabel4.setText(String.format("Total: \u20b1%.2f", total));
        
    }
    
    private void placeOrder() {
        List<MenuRow> selected = new ArrayList<>();
        double rawTotal = 0;
        
        for (MenuRow r : menuRows) {
            int quantity = (int) r.spinner.getValue();
            if (quantity > 0) {
                selected.add(r);
                rawTotal += r.price * quantity;
            }
        }
        
        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select at least one item");
            return;
        }
        
        double finalTotal = isMember ? rawTotal * 0.80 : rawTotal;
        
        // Receipt
        StringBuilder receipt = new StringBuilder();
        receipt.append(String.format("Unit:                                 %s (%s)%n", sessionData.pcNumber, sessionData.pcType));
        if (isMember) {
            receipt.append(String.format("Member:                                      %s%n", sessionData.ign));
        }
        receipt.append("\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n");
        
        for (MenuRow r : selected) {
            int quantity = (int) r.spinner.getValue();
            receipt.append(String.format("%-20s          x%d  ₱%.2f%n", r.name, quantity, r.price * quantity));
        }
        
        receipt.append("\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n");
        
        if (isMember) {
            receipt.append(String.format("Subtotal:                                           ₱%.2f%n", rawTotal));
            receipt.append(String.format("Discount (20%%):                              -₱%.2f%n", rawTotal * 0.20));
        }
        receipt.append(String.format("TOTAL:                                              ₱%.2f%n", finalTotal));
        receipt.append("\nPlease proceed to the counter to pay.");
        
        int confirm = JOptionPane.showConfirmDialog(null,
                receipt.toString(),
                "Confirm Order",
                JOptionPane.YES_NO_OPTION);
        
        // Placing the Order
        if (confirm != JOptionPane.YES_OPTION) return;
        // Try-Catch Clause
        
        String db = "jdbc:mysql://localhost/gaming_cafe";
        String user = "root";
        String pass = "";
        
        try (Connection newCon = DriverManager.getConnection(db, user, pass)){
            PreparedStatement insertOrder = newCon.prepareStatement(
                  "INSERT INTO orders (customer_name, order_total) VALUES (?, ?)",
                  Statement.RETURN_GENERATED_KEYS
            );
            insertOrder.setString(1, isMember ? sessionData.ign : sessionData.pcNumber);
            insertOrder.setDouble(2, finalTotal);
            insertOrder.executeUpdate();
            
            // Get generated order_id for PKEY
            ResultSet keys = insertOrder.getGeneratedKeys();
            int orderId = -1;
            if (keys.next()) orderId = keys.getInt(1);
            
            // Insert each selected item into order_items
            for (MenuRow r : selected) {
                int quantity = (int) r.spinner.getValue();
                PreparedStatement insertItem = con.prepareStatement(
                        "INSERT INTO order_items " + 
                        "(order_id, item_id, quantity, subtotal) VALUES (?, ?, ?, ?)"
                );
                insertItem.setInt(1, orderId);
                insertItem.setInt(2, r.itemId);
                insertItem.setInt(3, quantity);
                insertItem.setDouble(4, r.price * quantity);
                insertItem.executeUpdate();
            }
            
            // Deduct Quantities from inventory
            for (MenuRow r : selected) {
                int quantity = (int) r.spinner.getValue();
                PreparedStatement updateInventory = con.prepareStatement(
                        "UPDATE inventory " + 
                        "SET stock_quantity = stock_quantity - ? " + 
                        "WHERE item_id = ?"
                );
                updateInventory.setInt(1, quantity);
                updateInventory.setInt(2, r.itemId);
                updateInventory.executeUpdate();
            }
            
            JOptionPane.showMessageDialog(null, 
                    String.format("Order placed!\nTotal:        ₱%.2f\n" +
                    "Your items will be served at your PC\nThank you!", finalTotal)
                    );
            
            new customerDashboard().setVisible(true);
            this.dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(26, 26, 46));

        jLabel1.setFont(new java.awt.Font("JetBrainsMono NFM ExtraBold", 0, 12)); // NOI18N
        jLabel1.setText("Top Up Page");

        jButton1.setFont(new java.awt.Font("Arial", 0, 10)); // NOI18N
        jButton1.setText("BACK");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jButton1))
                .addGap(9, 9, 9))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(26, 26, 46));

        jLabel2.setFont(new java.awt.Font("JetBrainsMono NFM ExtraBold", 0, 12)); // NOI18N
        jLabel2.setText("Order Page");

        jButton2.setFont(new java.awt.Font("Arial", 0, 10)); // NOI18N
        jButton2.setText("BACK");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel5.setText("jLabel5");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 340, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jButton2)
                    .addComponent(jLabel5))
                .addGap(9, 9, 9))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(80, 80, 80)));

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel3.setText("Member discount (20%) applied");

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel4.setText(" \"Total: ₱0.00\"");

        jButton3.setFont(new java.awt.Font("Arial", 0, 10)); // NOI18N
        jButton3.setText("PLACE ORDER");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3)
                .addGap(36, 36, 36)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3)
                .addGap(21, 21, 21))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jButton3))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        new customerDashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        new customerDashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        placeOrder();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        new customerDashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_formWindowClosing

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            com.formdev.flatlaf.FlatDarkLaf.setup();
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new orderPage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
