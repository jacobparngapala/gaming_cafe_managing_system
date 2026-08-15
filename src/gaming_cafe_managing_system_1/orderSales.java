/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gaming_cafe_managing_system_1;

/**
 *
 * @author jvest
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class orderSales extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(orderSales.class.getName());

    /**
     * Creates new form orderSales
     */
    Connection con;
    public orderSales() {
        initComponents();
        setLocationRelativeTo(null);
        setSize(1220, 720);
        setResizable(false);
        
        String db = "jdbc:mysql://localhost/gaming_cafe";
        String user = "root";
        String pass = "";
        
        try {
            con = DriverManager.getConnection(db, user, pass);
        } catch (Exception ex) {
            System.out.println("Error!: " + ex.getMessage());
        }
        
        String orderSql = "SELECT * FROM orders";
        String orderItemsSql = "SELECT * FROM order_items";
        String inventorySql = "SELECT * FROM inventory";
        String menuSql = "SELECT `item_id`, `name`, `price` FROM menu_items";
        
        try {
            PreparedStatement orderPst = con.prepareStatement(orderSql);
            ResultSet orderRs = orderPst.executeQuery();
            DefaultTableModel table1 = (DefaultTableModel) jTable1.getModel();
            table1.setRowCount(0);
            while (orderRs.next()) {
                table1.addRow(new String[] {
                orderRs.getString(1),
                orderRs.getString(2),
                orderRs.getString(3),
                orderRs.getString(4)});
            }
            
            PreparedStatement orderItemsPst = con.prepareStatement(orderItemsSql);
            ResultSet orderItemsRs = orderItemsPst.executeQuery();
            DefaultTableModel table2 = (DefaultTableModel) jTable2.getModel();
            table2.setRowCount(0);
            while (orderItemsRs.next()) {
                table2.addRow(new String[] {
                orderItemsRs.getString(1),
                orderItemsRs.getString(2),
                orderItemsRs.getString(3),
                orderItemsRs.getString(4),
                orderItemsRs.getString(5)});
            }
            
            PreparedStatement inventoryPst = con.prepareStatement(inventorySql);
            ResultSet inventoryRs = inventoryPst.executeQuery();
            DefaultTableModel table3 = (DefaultTableModel) jTable3.getModel();
            table3.setRowCount(0);
            while (inventoryRs.next()) {
                table3.addRow(new String[] {
                inventoryRs.getString(1),
                inventoryRs.getString(2),
                inventoryRs.getString(3),
                inventoryRs.getString(4)});
            }
            
            PreparedStatement menuPst = con.prepareStatement(menuSql);
            ResultSet menuRs = menuPst.executeQuery();
            DefaultTableModel table4 = (DefaultTableModel) jTable4.getModel();
            table4.setRowCount(0);
            while (menuRs.next()) {
                table4.addRow(new String[] {
                menuRs.getString(1),
                menuRs.getString(2),
                menuRs.getString(3)});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
        
        // Sales Report
        try {
            double dailySales = 0;
            double weeklySales = 0;
            int itemsSold = 0;
            int remainingInventory = 0;
            double totalSales = 0;
            
            String daySql = "SELECT COALESCE(SUM(order_total), 0) AS daily_sales FROM orders " + 
                "WHERE DATE(order_date) = CURDATE()";
            String weekSql = "SELECT COALESCE(SUM(order_total), 0) AS weekly_sales FROM orders " + 
                "WHERE YEARWEEK(order_date, 1) = YEARWEEK(CURDATE(), 1)";
            String soldSql = "SELECT SUM(quantity) as items_sold FROM order_items";
            String remainingSql = "SELECT SUM(stock_quantity) as remaining FROM inventory";
            String totalSql = "SELECT SUM(order_total) AS total_sales FROM orders";
            
            
            PreparedStatement dayPst = con.prepareStatement(daySql);
            ResultSet dayRs = dayPst.executeQuery();
            PreparedStatement weekPst = con.prepareStatement(weekSql);
            ResultSet weekRs = weekPst.executeQuery();
            PreparedStatement soldPst = con.prepareStatement(soldSql);
            ResultSet soldRs = soldPst.executeQuery();
            PreparedStatement remainingPst = con.prepareStatement(remainingSql);
            ResultSet remainingRs = remainingPst.executeQuery();
            PreparedStatement totalPst = con.prepareStatement(totalSql);
            ResultSet totalRs = totalPst.executeQuery();
            
            if (dayRs.next()) {
                dailySales = dayRs.getDouble("daily_sales");
            }
            if (weekRs.next()) {
                weeklySales = weekRs.getDouble("weekly_sales");
            }
            if (soldRs.next()) {
                itemsSold = soldRs.getInt("items_sold");
            }
            if (remainingRs.next()) {
                remainingInventory = remainingRs.getInt("remaining");
            }
            if (totalRs.next()) {
                totalSales = totalRs.getDouble("total_sales");
            }
            
            jLabel10.setText("Daily Sales:             ₱" + String.valueOf(dailySales));
            jLabel11.setText("Weekly Sales:          ₱" + String.valueOf(weeklySales));
            jLabel12.setText("Items Sold:                     " + String.valueOf(itemsSold));
            jLabel13.setText("Remaining Inventory:   " + String.valueOf(remainingInventory));
            jLabel14.setText("Total Sales:              ₱" + String.valueOf(totalSales));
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
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(26, 26, 46));

        jLabel1.setFont(new java.awt.Font("JetBrainsMono NFM ExtraBold", 0, 12)); // NOI18N
        jLabel1.setText("JAVA GAMING CAFE - ORDER SALES PANEL");

        jButton2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jButton2.setText("BACK");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(21, 21, 21))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jButton2))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order ID", "Customer Name", "Order Date", "Total"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Order ID", "Item ID", "Quantity", "Subtotal"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Inventory ID", "Item ID", "Stock ", "Last Updated"
            }
        ));
        jScrollPane3.setViewportView(jTable3);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel2.setText("Orders");

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel3.setText("Order Items");

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel4.setText("Inventory");

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel5.setText("Search Filter:");

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel6.setText("Search Filter:");

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2KeyReleased(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Order ID", "Customer Name" }));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Order ID", "Item ID" }));

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel9.setText("ORDER SALES REPORT:");

        jLabel10.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel10.setText("jLabel10");

        jLabel11.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel11.setText("jLabel11");

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel12.setText("jLabel12");

        jButton1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jButton1.setText("REFRESH TABLES");
        jButton1.setActionCommand("REFRESH");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel13.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel13.setText("jLabel13");

        jLabel14.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel14.setText("jLabel14");

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Item Name", "Price"
            }
        ));
        jScrollPane4.setViewportView(jTable4);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(167, 167, 167)
                        .addComponent(jLabel8)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(18, 18, 18)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel5)
                                        .addGap(21, 21, 21)
                                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(290, 290, 290)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        // TODO add your handling code here:
        String searchText = jTextField1.getText();
        String orderSearchSql = "";
        DefaultTableModel table1 = (DefaultTableModel) jTable1.getModel();
        table1.setRowCount(0);
        try {
            if (jComboBox1.getSelectedIndex() == 0) {
                orderSearchSql = "SELECT * FROM orders WHERE order_id LIKE ?";
                PreparedStatement orderSearchPst = con.prepareStatement(orderSearchSql);
                orderSearchPst.setString(1, searchText + "%");
                ResultSet orderSearchRs = orderSearchPst.executeQuery();
                while (orderSearchRs.next()) {
                    table1.addRow(new String[] {
                    orderSearchRs.getString(1),
                    orderSearchRs.getString(2),
                    orderSearchRs.getString(3),
                    orderSearchRs.getString(4)});
                }
            } else {
                orderSearchSql = "SELECT * FROM orders WHERE customer_name LIKE ?";
                PreparedStatement orderSearchPst = con.prepareStatement(orderSearchSql);
                orderSearchPst.setString(1, searchText + "%");
                ResultSet orderSearchRs = orderSearchPst.executeQuery();
                while (orderSearchRs.next()) {
                    table1.addRow(new String[] {
                    orderSearchRs.getString(1),
                    orderSearchRs.getString(2),
                    orderSearchRs.getString(3),
                    orderSearchRs.getString(4)});
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String orderSql = "SELECT * FROM orders";
        String orderItemsSql = "SELECT * FROM order_items";
        String inventorySql = "SELECT * FROM inventory";
        
        try {
            PreparedStatement orderPst = con.prepareStatement(orderSql);
            ResultSet orderRs = orderPst.executeQuery();
            DefaultTableModel table1 = (DefaultTableModel) jTable1.getModel();
            table1.setRowCount(0);
            while (orderRs.next()) {
                table1.addRow(new String[] {
                orderRs.getString(1),
                orderRs.getString(2),
                orderRs.getString(3),
                orderRs.getString(4)});
            }
            
            PreparedStatement orderItemsPst = con.prepareStatement(orderItemsSql);
            ResultSet orderItemsRs = orderItemsPst.executeQuery();
            DefaultTableModel table2 = (DefaultTableModel) jTable2.getModel();
            table2.setRowCount(0);
            while (orderItemsRs.next()) {
                table2.addRow(new String[] {
                orderItemsRs.getString(1),
                orderItemsRs.getString(2),
                orderItemsRs.getString(3),
                orderItemsRs.getString(4),
                orderItemsRs.getString(5)});
            }
            
            PreparedStatement inventoryPst = con.prepareStatement(inventorySql);
            ResultSet inventoryRs = inventoryPst.executeQuery();
            DefaultTableModel table3 = (DefaultTableModel) jTable3.getModel();
            table3.setRowCount(0);
            while (inventoryRs.next()) {
                table3.addRow(new String[] {
                inventoryRs.getString(1),
                inventoryRs.getString(2),
                inventoryRs.getString(3),
                inventoryRs.getString(4)});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
        
        try {
            double dailySales = 0;
            double weeklySales = 0;
            int itemsSold = 0;
            int remainingInventory = 0;
            double totalSales = 0;
            
            String daySql = "SELECT COALESCE(SUM(order_total), 0) AS daily_sales FROM orders " + 
                "WHERE DATE(order_date) = CURDATE()";
            String weekSql = "SELECT COALESCE(SUM(order_total), 0) AS weekly_sales FROM orders " + 
                "WHERE YEARWEEK(order_date, 1) = YEARWEEK(CURDATE(), 1)";
            String soldSql = "SELECT SUM(quantity) as items_sold FROM order_items";
            String remainingSql = "SELECT SUM(stock_quantity) as remaining FROM inventory";
            String totalSql = "SELECT SUM(order_total) AS total_sales FROM orders";
            
            PreparedStatement dayPst = con.prepareStatement(daySql);
            ResultSet dayRs = dayPst.executeQuery();
            PreparedStatement weekPst = con.prepareStatement(weekSql);
            ResultSet weekRs = weekPst.executeQuery();
            PreparedStatement soldPst = con.prepareStatement(soldSql);
            ResultSet soldRs = soldPst.executeQuery();
            PreparedStatement remainingPst = con.prepareStatement(remainingSql);
            ResultSet remainingRs = remainingPst.executeQuery();
            PreparedStatement totalPst = con.prepareStatement(totalSql);
            ResultSet totalRs = totalPst.executeQuery();
            
            if (dayRs.next()) {
                dailySales = dayRs.getDouble("daily_sales");
            }
            if (weekRs.next()) {
                weeklySales = weekRs.getDouble("weekly_sales");
            }
            if (soldRs.next()) {
                itemsSold = soldRs.getInt("items_sold");
            }
            if (remainingRs.next()) {
                remainingInventory = remainingRs.getInt("remaining");
            }
            if (totalRs.next()) {
                totalSales = totalRs.getDouble("total_sales");
            }
            
            jLabel10.setText("Daily Sales:             ₱" + String.valueOf(dailySales));
            jLabel11.setText("Weekly Sales:          ₱" + String.valueOf(weeklySales));
            jLabel12.setText("Items Sold:                     " + String.valueOf(itemsSold));
            jLabel13.setText("Remaining Inventory:   " + String.valueOf(remainingInventory));
            jLabel14.setText("Total Sales:              ₱" + String.valueOf(totalSales));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2KeyReleased
        // TODO add your handling code here:
        String searchText = jTextField2.getText();
        String orderItemsSearchSql = "";
        DefaultTableModel table2 = (DefaultTableModel) jTable2.getModel();
        table2.setRowCount(0);
        try {
            if (jComboBox2.getSelectedIndex() == 0) {
                orderItemsSearchSql = "SELECT * FROM order_items WHERE order_id LIKE ?";
                PreparedStatement orderItemsSearchPst = con.prepareStatement(orderItemsSearchSql);
                orderItemsSearchPst.setString(1, searchText + "%");
                ResultSet orderItemsSearchRs = orderItemsSearchPst.executeQuery();
                while (orderItemsSearchRs.next()) {
                            table2.addRow(new String[] {
                                orderItemsSearchRs.getString(1),
                                orderItemsSearchRs.getString(2),
                                orderItemsSearchRs.getString(3),
                                orderItemsSearchRs.getString(4),
                                orderItemsSearchRs.getString(5)});
                }
            } else {
                orderItemsSearchSql = "SELECT * FROM order_items WHERE item_id LIKE ?";
                PreparedStatement orderItemsSearchPst = con.prepareStatement(orderItemsSearchSql);
                orderItemsSearchPst.setString(1, searchText + "%");
                ResultSet orderItemsSearchRs = orderItemsSearchPst.executeQuery();
                while (orderItemsSearchRs.next()) {
                            table2.addRow(new String[] {
                                orderItemsSearchRs.getString(1),
                                orderItemsSearchRs.getString(2),
                                orderItemsSearchRs.getString(3),
                                orderItemsSearchRs.getString(4),
                                orderItemsSearchRs.getString(5)});
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error!: " + ex.getMessage());
        }
    }//GEN-LAST:event_jTextField2KeyReleased

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        new adminDashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_formWindowClosing

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        new adminDashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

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
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                com.formdev.flatlaf.FlatDarkLaf.setup();
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new orderSales().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
