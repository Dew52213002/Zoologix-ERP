/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.shadex.zoologix.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.shadex.zoologix.connection.MySQL;
import static com.shadex.zoologix.gui.Dashboard.adddeathrecords;
import static com.shadex.zoologix.gui.Dashboard.addexitandreturnrecords;
import static com.shadex.zoologix.gui.Dashboard.registrationofoffspringborn;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author HP
 */
public class BreedingEventView extends javax.swing.JDialog {

    private String breedingeventview;
    
    public BreedingEventView(java.awt.Frame parent, boolean modal, String breedingeventview) {
        super(parent, modal);
        initComponents();
        loadBreedingEvents();
        setTableContentCenter();
        setPlaceholder();
        this.breedingeventview = breedingeventview;
    }
    
    private void setPlaceholder() {

        jTextField4.putClientProperty("Jcomponent.roundRect", true);
        jTextField4.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Animal Name ...");
        jTextField4.putClientProperty(FlatClientProperties.STYLE, "margin:0,10,0,10");
        jTextField4.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);

    }

    private void loadBreedingEvents() {
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT breeding_events.*,"
                    + " animal_male.id AS animal_id_male, animal_male.name AS animal_name_male,animal_male.scientific_name AS animal_scientific_name,"
                    + " animal_female.id AS animal_id_female, animal_female.name AS animal_name_female,"
                    + " offspring_born_male.id AS offspring_id_male, offspring_born_male.name AS offspring_name_male,animal_male.scientific_name AS offspring_scientific_name,"
                    + " offspring_born_female.id AS offspring_id_female, offspring_born_female.name AS offspring_name_female,"
                    + " user_keeper.id AS user_id_keeper, user_vet.id AS user_id_vet,"
                    + " pregnancy_status.status AS pregnancy_status_status"
                    + " FROM breeding_events"
                    + " LEFT JOIN user AS user_keeper ON breeding_events.user_id_keeper = user_keeper.id"
                    + " LEFT JOIN user AS user_vet ON breeding_events.user_id_vet = user_vet.id"
                    + " LEFT JOIN animal AS animal_male ON breeding_events.animal_id_male = animal_male.id"
                    + " LEFT JOIN animal AS animal_female ON breeding_events.animal_id_female = animal_female.id"
                    + " LEFT JOIN offspring_born AS offspring_born_male ON breeding_events.offspring_born_id_male = offspring_born_male.id"
                    + " LEFT JOIN offspring_born AS offspring_born_female ON breeding_events.offspring_born_id_female = offspring_born_female.id"
                    + " LEFT JOIN pregnancy_status ON breeding_events.pregnancy_status_id = pregnancy_status.id ");
                    
                   

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (resultSet.next()) {

                Vector<String> vector = new Vector<>();
                vector.add(resultSet.getString("id"));
                
                String animalIdfemale = resultSet.getString("animal_id_female");
                if (animalIdfemale != null) {
                    vector.add(animalIdfemale);
                }

                String offspringIdfemale = resultSet.getString("offspring_id_female");
                if (offspringIdfemale != null) {
                    vector.add(offspringIdfemale);
                }
                
                String animalIdmale = resultSet.getString("animal_id_male");
                String animalNamemale = resultSet.getString("animal_name_male");
                String animalSName = resultSet.getString("animal_scientific_name");
                if (animalIdmale != null) {
                    vector.add(animalIdmale);
                    vector.add(animalNamemale);
                    vector.add(animalSName);
                }

                
                String offspringIdmale = resultSet.getString("offspring_id_male");
                String offspringNamemale = resultSet.getString("offspring_name_male");
                String offspringSName = resultSet.getString("offspring_scientific_name");
                
                if (offspringIdmale != null) {
                    vector.add(offspringIdmale);
                    vector.add(offspringNamemale);
                    vector.add(offspringSName);
                }
                
                
                
                
                vector.add(resultSet.getString("breeding_date"));
                vector.add(resultSet.getString("pregnancy_status_status"));
                vector.add(resultSet.getString("offspring_count"));
                vector.add(resultSet.getString("user_id_keeper"));
                vector.add(resultSet.getString("user_id_vet"));
                
                
                model.addRow(vector);
            }
            jTable1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
//    placeHolder ------------------- Dewmini 
    private void setTableContentCenter() {

        DefaultTableCellRenderer render = new DefaultTableCellRenderer();
        render.setHorizontalAlignment(SwingConstants.CENTER);

        jTable1.setDefaultRenderer(Object.class, render);
    }
//    placeHolder ------------------- Dewmini 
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
        jTextField4 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 0)), "Breeding Event View", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial Rounded MT Bold", 0, 20))); // NOI18N

        jTable1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Breeding Event ID", "Female Animal ID", "Male Animal ID", "Animal Name", "Sientific Name", "Breeding Date", "Pregnancy Status", "Offspring Count", "Keeper ID", "Veterinary ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 878, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            
            int row = jTable1.getSelectedRow();
            String id = String.valueOf(jTable1.getValueAt(row, 0));
            String name = String.valueOf(jTable1.getValueAt(row, 3));
            String scientificName = String.valueOf(jTable1.getValueAt(row, 4));
            
            if (breedingeventview == "BreedingEvent") {
                 registrationofoffspringborn.setBreedingEventId(id);
                 registrationofoffspringborn.setAnimalName(name);
                 registrationofoffspringborn.setAnimalScientificName(scientificName);
            }

           this.dispose();

       }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField4KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyReleased
        String searchText = jTextField4.getText().toLowerCase();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);

        jTable1.setRowSorter(sorter);
        RowFilter<DefaultTableModel, Object> filter = RowFilter.regexFilter("(?i)" + searchText, 2, 4);

        sorter.setRowFilter(filter);
        loadBreedingEvents();
    }//GEN-LAST:event_jTextField4KeyReleased

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables

    
}
