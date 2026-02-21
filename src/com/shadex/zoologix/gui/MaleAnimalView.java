/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.shadex.zoologix.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.shadex.zoologix.connection.MySQL;
import static com.shadex.zoologix.gui.Dashboard.breedingevents;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Dewmini
 */
public class MaleAnimalView extends javax.swing.JDialog {

    private static String maleanimal;
    
    public MaleAnimalView(java.awt.Frame parent, boolean modal, String maleanimal) {
        super(parent, modal);
        initComponents();
        setPlaceholder();
        setTableContentCenter();
        loadMaleAnimals();
        this.maleanimal = maleanimal;
    }
    
    private void setPlaceholder() {

        jTextField4.putClientProperty("Jcomponent.roundRect", true);
        jTextField4.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Animal Name here...");
        jTextField4.putClientProperty(FlatClientProperties.STYLE, "margin:0,10,0,10");
        jTextField4.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);

    }
    
    private void setTableContentCenter() {

        DefaultTableCellRenderer render = new DefaultTableCellRenderer();
        render.setHorizontalAlignment(SwingConstants.CENTER);

        jTable1.setDefaultRenderer(Object.class, render);
    }
    
    private void loadMaleAnimals() {
        try {
            String searchQuery = jTextField4.getText().trim().toLowerCase();
            
            String query = "SELECT animal.id AS id,"
                    + "animal.name AS name,"
                    + "animal.scientific_name AS scientific_name,"
                    + "animal.date_of_birth AS date_of_birth,"
                    + "animal.animal_count AS animal_count,"
                    + "enclosure.name AS enclosure_name,"
                    + "health_status.status AS health_status,"
                    + "gender.name AS gender_name,"
                    + "native_region.name AS native_region_name,"
                    + "animal_category.category AS category,"
                    + "user.id AS user_id,"
                    + "iucn_category.category AS iucn_category FROM `animal` "
                    + "INNER JOIN `enclosure` ON `animal`.`enclosure_id` = `enclosure`.`id` "
                    + "INNER JOIN `health_status` ON `animal`.`health_status_id` = `health_status`.`id` "
                    + "INNER JOIN `gender` ON `animal`.`gender_id` = `gender`.`id` "
                    + "INNER JOIN `native_region` ON `animal`.`native_region_id` = `native_region`.`id` "
                    + "INNER JOIN `animal_category` ON `animal`.`animal_category_id` = `animal_category`.`id`"
                    + "INNER JOIN `user` ON `animal`.`user_id` = `user`.`id` "
                    + "INNER JOIN `iucn_category` ON `animal`.`iucn_category_id` = `iucn_category`.`id` WHERE `animal`.`gender_id` = 1 AND LOWER(animal.name) LIKE '%" + searchQuery + "%' "
                    + "UNION "
                    + "SELECT offspring_born.id AS id,"
                    + "offspring_born.name AS name,"
                    + "offspring_born.scientific_name AS scientific_name,"
                    + "offspring_born.date_of_birth AS date_of_birth,"
                    + "offspring_born.animal_count AS animal_count,"
                    + "enclosure.name AS enclosure_name,"
                    + "health_status.status AS health_status,"
                    + "gender.name AS gender_name,"
                    + "native_region.name AS native_region_name,"
                    + "animal_category.category AS category,"
                    + "user.id AS user_id,"
                    + "iucn_category.category AS iucn_category"
                    + " FROM `offspring_born` "
                    + "INNER JOIN `enclosure` ON `offspring_born`.`enclosure_id` = `enclosure`.`id` "
                    + "INNER JOIN `health_status` ON `offspring_born`.`health_status_id` = `health_status`.`id` "
                    + "INNER JOIN `gender` ON `offspring_born`.`gender_id` = `gender`.`id` "
                    + "INNER JOIN `native_region` ON `offspring_born`.`native_region_id` = `native_region`.`id` "
                    + "INNER JOIN `animal_category` ON `offspring_born`.`animal_category_id` = `animal_category`.`id` "
                    + "INNER JOIN `user` ON `offspring_born`.`user_id` = `user`.`id` "
                    + "INNER JOIN `iucn_category` ON `offspring_born`.`iucn_category_id` = `iucn_category`.`id` WHERE `offspring_born`.`gender_id` = 1 AND LOWER(offspring_born.name) LIKE '%" + searchQuery + "%'";

           String sort = String.valueOf(jComboBox1.getSelectedItem());
            
            query += "ORDER BY ";


            if (sort.equals("Animal ID ASC")) {
                query += "`id` ASC";
            } else if (sort.equals("Animal ID DESC")) {
                query += "`id` DESC";
            } else if (sort.equals("Animal Name ASC")) {
                query += "`name` ASC";
            } else if (sort.equals("Animal Name DESC")) {
                query += "`name` DESC";
            } else if (sort.equals("Gender ASC")) {
                query += "`gender_name` ASC";
            } else if (sort.equals("Gender DESC")) {
                query += "`gender_name` DESC";
            }
            
            ResultSet resultSet = MySQL.executeSearch(query);
            
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (resultSet.next()) {
                Vector<String> vector = new Vector<>();
                vector.add(resultSet.getString("id"));
                vector.add(resultSet.getString("name"));
                vector.add(resultSet.getString("scientific_name"));
                vector.add(resultSet.getString("date_of_birth"));
                vector.add(resultSet.getString("animal_count"));
                vector.add(resultSet.getString("enclosure_name"));
                vector.add(resultSet.getString("health_status"));
                vector.add(resultSet.getString("native_region_name"));
                vector.add(resultSet.getString("category"));
                vector.add(resultSet.getString("iucn_category"));
                vector.add(resultSet.getString("user_id"));
                model.addRow(vector);
            }
            jTable1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField4 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 0)), "Male Animal View", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial Rounded MT Bold", 0, 20))); // NOI18N

        jTable1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Animal ID", "Name", "Scientific Name", "Date Of Birth", "Animal Count", "Enclosure Name", "Health Status", "Native Region", "Category", "IUCN Category", "Keeper"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setShowGrid(true);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel11.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel11.setText("Animal Sort By :");

        jComboBox1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Animal ID ASC", "Animal ID DESC", "Animal Name ASC", "Animal Name DESC", "Gender ASC", "Gender DESC" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jTextField4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTextField4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField4KeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 877, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField4KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyReleased
        loadMaleAnimals();
    }//GEN-LAST:event_jTextField4KeyReleased

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        loadMaleAnimals();
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if(evt.getClickCount() == 2){
            int row = jTable1.getSelectedRow();
            
            String id = String.valueOf(jTable1.getValueAt(row, 0));
            String name = String.valueOf(jTable1.getValueAt(row, 1));
            
            if (maleanimal == "Maleanimal") {
                 breedingevents.setMaleAnimalID(id);
                 breedingevents.setMaleAnimalName(name);
            }
            
            this.dispose();
        }
    }//GEN-LAST:event_jTable1MouseClicked

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
