package com.shadex.zoologix.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.shadex.zoologix.connection.MySQL;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author Dewmini
 */
public class RegistrationOfOffspringBorn extends javax.swing.JPanel {

    private Dashboard dashboard;
    private static HashMap<String, String> animalGenderMap = new HashMap<>();
    private static HashMap<String, String> nativeregionMap = new HashMap<>();
    private static HashMap<String, String> categoryMap = new HashMap<>();
    private static HashMap<String, String> healthstatusMap = new HashMap<>();
    private static HashMap<String, String> enclosureMap = new HashMap<>();
    private static HashMap<String, String> iucncategoryMap = new HashMap<>();
    
    public RegistrationOfOffspringBorn(Dashboard getDashboard) {
        initComponents();
        generateAnimalID();
        loadGender();
        loadNativeRegion();
        loadCategory();
        loadHealthStatus();
        loadIUCNCategory();
        loadEnclosure();
        loadAnimals();
        jTextField3.setEditable(false);
        jTextField4.setEditable(false);
        
        setPlaceholder();
        setTableContentCenter();
        this.dashboard = getDashboard;
    }
    
    private void setPlaceholder() {

        jTextField1.putClientProperty("Jcomponent.roundRect", true);
        jTextField1.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Animal Name here ... ");
        jTextField1.putClientProperty(FlatClientProperties.STYLE, "margin:0,10,0,10");
        jTextField1.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);

    }
    
    public void setBreedingEventId(String id){
        jLabel5.setText(id);
    }
    public void setAnimalName(String name){
        jTextField3.setText(name);
        jTextField3.setEditable(false);
    }
    public void setAnimalScientificName(String scientificName){
        jTextField4.setText(scientificName);
        jTextField4.setEditable(false);
    }
    public void setKeepername(String name){
        jLabel17.setText(name);
    }
    
    public void setKeeperID(String id){
        jLabel16.setText(id);
    }
    
    public void setKeeperMobile(String mobile){
        jLabel18.setText(mobile);
    }
    
    public void setKeeperEmail(String email){
        jLabel19.setText(email);
    }
    
    
    
    //    placeHolders ------------------- Dewmini
    private void loadGender(){
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `gender`");
            
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            
            while(resultSet.next()){
                vector.add(resultSet.getString("name"));
                animalGenderMap.put(resultSet.getString("name"), resultSet.getString("id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox4.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//    placeHolders ------------------- Dewmini
    
//    placeHolders ------------------- Dewmini
    private void loadNativeRegion(){
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `native_region`");
            
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            
            while(resultSet.next()){
                vector.add(resultSet.getString("name"));
                nativeregionMap.put(resultSet.getString("name"), resultSet.getString("id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox5.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//    placeHolders ------------------- Dewmini

//    placeHolders ------------------- Dewmini
    private void loadCategory(){
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `animal_category`");
            
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            
            while(resultSet.next()){
                vector.add(resultSet.getString("category"));
                categoryMap.put(resultSet.getString("category"), resultSet.getString("id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox6.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//    placeHolders ------------------- Dewmini
    
//    placeHolders ------------------- Dewmini
    private void loadHealthStatus(){
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `health_status`");
            
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            
            while(resultSet.next()){
                vector.add(resultSet.getString("status"));
                healthstatusMap.put(resultSet.getString("status"), resultSet.getString("id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox3.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//    placeHolders ------------------- Dewmini

//    placeHolders ------------------- Dewmini
    private void loadIUCNCategory(){
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `iucn_category`");
            
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            
            while(resultSet.next()){
                vector.add(resultSet.getString("category"));
                iucncategoryMap.put(resultSet.getString("category"), resultSet.getString("id"));
            }
            
            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox2.setModel(model);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void loadEnclosure() {
        try {
            ResultSet resultSet = MySQL.executeSearch("SELECT * FROM `enclosure`");

            Vector<String> vector = new Vector<>();
            vector.add("Select");

            while (resultSet.next()) {
                vector.add(resultSet.getString("name"));
                enclosureMap.put(resultSet.getString("name"), resultSet.getString("id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox7.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private String generateAnimalID() {
        String newID = "0001";

        try {
            String query = "SELECT `id` FROM `offspring_born` ORDER BY `id` DESC LIMIT 1";
            ResultSet resultSet = MySQL.executeSearch(query);

            if (resultSet.next()) {
                String lastID = resultSet.getString("id");

                String numericPart = lastID.substring(2);
                int lastNumber = Integer.parseInt(numericPart);

                int nextNumber = lastNumber + 1;

                newID = String.format("%04d", nextNumber);

                jTextField2.setText(newID);
                jTextField2.setEditable(false);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return newID;
    }
    
    private void loadAnimals() {
        try {
            String query = "SELECT * FROM `offspring_born` "
                    + "INNER JOIN `enclosure` ON `offspring_born`.`enclosure_id` = `enclosure`.`id` "
                    + "INNER JOIN `health_status` ON `offspring_born`.`health_status_id` = `health_status`.`id` "
                    + "INNER JOIN `gender` ON `offspring_born`.`gender_id` = `gender`.`id` "
                    + "INNER JOIN `native_region` ON `offspring_born`.`native_region_id` = `native_region`.`id` "
                    + "INNER JOIN `animal_category` ON `offspring_born`.`animal_category_id` = `animal_category`.`id` "
                    + "INNER JOIN `iucn_category` ON `offspring_born`.`iucn_category_id` = `iucn_category`.`id` "
                    + "INNER JOIN `user` ON `offspring_born`.`user_id` = `user`.`id`"
                    + "INNER JOIN `breeding_events` ON `offspring_born`.`breeding_events_id` = `breeding_events`.`id` ";
                    
            String sort = String.valueOf(jComboBox1.getSelectedItem());

            query += "ORDER BY ";

            if (sort.equals("Animal ID ASC")) {
                query += "`offspring_born`.`id` ASC";
            } else if (sort.equals("Animal ID DESC")) {
                query += "`offspring_born`.`id` DESC";
            } else if (sort.equals("Animal Name ASC")) {
                query += "`offspring_born`.`name` ASC";
            } else if (sort.equals("Animal Name DESC")) {
                query += "`offspring_born`.`name` DESC";
            } else if (sort.equals("Gender ASC")) {
                query += "`gender`.`name` ASC";
            } else if (sort.equals("Gender DESC")) {
                query += "`gender`.`name` DESC";
            } else if (sort.equals("Category ASC")) {
                query += "`animal_category`.`id` ASC";
            } else if (sort.equals("Category DESC")) {
                query += "`animal_category`.`id` DESC";
            } else if (sort.equals("IUCN Category ASC")) {
                query += "`iucn_category`.`id` ASC";
            } else if (sort.equals("IUCN Category DESC")) {
                query += "`iucn_category`.`id` DESC";
            }

            ResultSet resultSet = MySQL.executeSearch(query);        

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (resultSet.next()) {

                Vector<String> vector = new Vector<>();
                vector.add(resultSet.getString("breeding_events.id"));
                vector.add(resultSet.getString("id"));
                vector.add(resultSet.getString("name"));
                vector.add(resultSet.getString("scientific_name"));
                vector.add(resultSet.getString("date_of_birth"));
                vector.add(resultSet.getString("animal_count"));
                vector.add(resultSet.getString("description"));
                vector.add(resultSet.getString("health_status.status"));
                vector.add(resultSet.getString("gender.name"));
                vector.add(resultSet.getString("native_region.name"));
                vector.add(resultSet.getString("animal_category.category"));
                vector.add(resultSet.getString("iucn_category.category"));
                vector.add(resultSet.getString("enclosure.name"));
                vector.add(resultSet.getString("user.id"));
                vector.add(resultSet.getString("user.fname") + " " + resultSet.getString("user.lname"));
                vector.add(resultSet.getString("user.mobile"));
                vector.add(resultSet.getString("user.email"));

                model.addRow(vector);
            }
            jTable1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//    placeHolders ------------------- Dewmini
    
//    placeHolders ------------------- Dewmini 
    private void setTableContentCenter() {

        DefaultTableCellRenderer render = new DefaultTableCellRenderer();
        render.setHorizontalAlignment(SwingConstants.CENTER);

        jTable1.setDefaultRenderer(Object.class, render);
    }
//    placeHolders ------------------- Dewmini 

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jTextField8 = new javax.swing.JTextField();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        jComboBox5 = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jComboBox6 = new javax.swing.JComboBox<>();
        jButton6 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jComboBox7 = new javax.swing.JComboBox<>();

        setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 0)), "Registration of Offspring Born", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial Rounded MT Bold", 0, 24))); // NOI18N
        setPreferredSize(new java.awt.Dimension(1190, 800));
        setLayout(new java.awt.BorderLayout());

        jTable1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Breeding Event ID", "Animal ID", "Name", "Scientific Name", "Date of Birth", "Animal Count", "Description", "Health Status", "Gender", "Native Region", "Category", "IUCN Category", "Enclosure Name", "Keeper ID", "Keeper Name", "Keeper Mobile", "Keeper Email"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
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

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel1.setText("Animal Sort By :");

        jComboBox1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Animal ID ASC", "Animal ID DESC", "Animal Name ASC", "Animal Name DESC", "Gender ASC", "Gender DESC", "Category ASC", "Category DESC", "IUCN Category ASC", "IUCN Category DESC" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });
        jComboBox1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jComboBox1KeyReleased(evt);
            }
        });

        jTextField1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 51, 0));
        jButton2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Report");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 748, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        add(jPanel2, java.awt.BorderLayout.CENTER);

        jScrollPane2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(420, 900));

        jPanel1.setPreferredSize(new java.awt.Dimension(420, 900));

        jLabel2.setText("Animal ID");

        jTextField2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jTextField3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel3.setText("Name");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel4.setText("Scientific Name");

        jTextField4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel6.setText("Date of Birth");

        jLabel8.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel8.setText("Animal Count");

        jLabel10.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel10.setText("Description");

        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTextArea1.setRows(5);
        jScrollPane3.setViewportView(jTextArea1);

        jTextField8.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jComboBox3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel11.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel11.setText("Health Status");

        jLabel12.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel12.setText("Gender");

        jComboBox4.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox4ActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel13.setText("Native Region");

        jComboBox5.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel14.setText("Category");

        jComboBox6.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton6.setBackground(new java.awt.Color(0, 51, 0));
        jButton6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Clear All");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel15.setText("Keeper");

        jButton3.setBackground(new java.awt.Color(0, 51, 0));
        jButton3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Select Keeper");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel16.setText("USER ID");

        jLabel17.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel17.setText("FULL NAME");

        jLabel19.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel19.setText("EMAIL");

        jLabel18.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel18.setText("MOBILE");

        jButton4.setBackground(new java.awt.Color(0, 51, 0));
        jButton4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Add");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 51, 0));
        jButton5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Update");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(0, 51, 0));
        jButton7.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Select Breeding Event");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("BREEDING EVENT ID");

        jLabel9.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel9.setText("IUCN Category");

        jComboBox2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel7.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel7.setText("Enclosure");

        jComboBox7.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jButton6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jButton3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                        .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextField8, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, 275, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel10))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBox2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox6, 0, 275, Short.MAX_VALUE)
                            .addComponent(jComboBox7, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        jScrollPane2.setViewportView(jPanel1);

        add(jScrollPane2, java.awt.BorderLayout.LINE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jComboBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        String keeper = "Keeper2";
        KeeperView keeperView = new KeeperView(null,true,keeper);
        keeperView.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        String breedingeventview = "BreedingEvent";
        BreedingEventView breedingEventView = new BreedingEventView(null,true,breedingeventview);
        breedingEventView.setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        reset();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        jButton4.setEnabled(false);
        int row = jTable1.getSelectedRow();
        
        String breedingEventId = String.valueOf(jTable1.getValueAt(row, 0));
        jLabel5.setText(breedingEventId);
        
        String animalId = String.valueOf(jTable1.getValueAt(row, 1));
        jTextField2.setText(animalId);
        jTextField2.setEditable(false);
        
        String name = String.valueOf(jTable1.getValueAt(row, 2));
        jTextField3.setText(name);
        
        String scientificName = String.valueOf(jTable1.getValueAt(row, 3));
        jTextField4.setText(scientificName);
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateString = String.valueOf(jTable1.getValueAt(row, 4));
            Date arrivedDate = sdf.parse(dateString);
            jDateChooser1.setDate(arrivedDate); 
        } catch (Exception e) {
            e.printStackTrace();
        }
              
        String animalcount = String.valueOf(jTable1.getValueAt(row, 5));
        jTextField8.setText(animalcount);
                      
        String description = String.valueOf(jTable1.getValueAt(row, 6));
        jTextArea1.setText(description);
        
        String healthstatus = String.valueOf(jTable1.getValueAt(row, 7));
        jComboBox3.setSelectedItem(healthstatus);
        
        String gender = String.valueOf(jTable1.getValueAt(row, 8));
        jComboBox4.setSelectedItem(gender);
        
        String nativeregion = String.valueOf(jTable1.getValueAt(row, 9));
        jComboBox5.setSelectedItem(nativeregion);
        
        String category = String.valueOf(jTable1.getValueAt(row, 10));
        jComboBox6.setSelectedItem(category);
        
        String iucncategory = String.valueOf(jTable1.getValueAt(row, 11));
        jComboBox2.setSelectedItem(iucncategory);
        
        String enclosureName = String.valueOf(jTable1.getValueAt(row, 12));
        jComboBox7.setSelectedItem(enclosureName);
        
        String userID = String.valueOf(jTable1.getValueAt(row, 13));
        jLabel16.setText(userID);
        
        String kname = String.valueOf(jTable1.getValueAt(row, 14));
        jLabel17.setText(kname);
        
        String mobile = String.valueOf(jTable1.getValueAt(row, 15));
        jLabel18.setText(mobile);
        
        String email = String.valueOf(jTable1.getValueAt(row, 16));
        jLabel19.setText(email);
        
        if (evt.getClickCount() == 2) {
            
            int row1 = jTable1.getSelectedRow();
            String animalId1 = String.valueOf(jTable1.getValueAt(row1, 1));
            
            SingleOffspringAnimalView singleoffspringanimalview = new SingleOffspringAnimalView(null, true, animalId1);
            singleoffspringanimalview.setVisible(true);
            
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String searchText = jTextField1.getText().toLowerCase();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);

        jTable1.setRowSorter(sorter);

        sorter.setRowFilter(RowFilter.regexFilter(searchText));
        loadAnimals();
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        try {
            String breedingID = jLabel5.getText();
            String animalId = jTextField2.getText();
            String name = jTextField3.getText();
            String scientificName = jTextField4.getText();
            Date dateofbirth = jDateChooser1.getDate();
            String animalCount = jTextField8.getText();
            String description = jTextArea1.getText();
            String healthStatus = String.valueOf(jComboBox3.getSelectedItem());
            String gender = String.valueOf(jComboBox4.getSelectedItem());
            String nativeRegion = String.valueOf(jComboBox5.getSelectedItem());
            String category = String.valueOf(jComboBox6.getSelectedItem());
            String iucnCategory = String.valueOf(jComboBox2.getSelectedItem());
            String enclosureName = String.valueOf(jComboBox7.getSelectedItem());
            String keeperID = jLabel16.getText();
            String keeperName = jLabel17.getText();
            String keeperMobile = jLabel18.getText();
            String keeperEmail = jLabel19.getText();

            if (breedingID.equals("BREEDING EVENT ID")) {
                JOptionPane.showMessageDialog(this, "Please select a Breeding Event", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Animal Name", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (scientificName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Scientific Name", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (dateofbirth == null) {
                JOptionPane.showMessageDialog(this, "Please enter Animal Date of birth", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (animalCount.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Animal Count", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Description", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (healthStatus.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a Health Status", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (gender.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a Gender", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (nativeRegion.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a Native Region", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (category.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a Category", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (iucnCategory.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a IUCN Category", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (enclosureName.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select a Enclosure", "Warning", JOptionPane.WARNING_MESSAGE);
            } else if (keeperID.equals("USER ID")) {
                JOptionPane.showMessageDialog(this, "Please Select a Keeper", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {

                ResultSet rs = MySQL.executeSearch("SELECT * FROM `offspring_born` WHERE `id` = '" + Integer.valueOf(animalId) + "' ");

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "The Animal already registered", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                    MySQL.executeIUD("INSERT INTO `offspring_born` (`id`,`name`,`scientific_name`,`description`,`animal_count`,`date_of_birth` "
                            + ",`animal_category_id` ,`gender_id` ,`enclosure_id` ,`native_region_id` ,`health_status_id` ,`user_id` ,`breeding_events_id`,`iucn_category_id`) "
                            + "VALUES('" + Integer.valueOf(animalId) + "' ,'" + name + "' ,'" + scientificName + "' ,'" + description + "' ,'" + animalCount + "' ,'" + sdf.format(dateofbirth) + "',"
                            + " '" + categoryMap.get(category) + "', '" + animalGenderMap.get(gender) + "',"
                            + " '" + enclosureMap.get(enclosureName) + "' ,'" + nativeregionMap.get(nativeRegion) + "','" + healthstatusMap.get(healthStatus) + "','" + keeperID + "','" + breedingID + "','" + iucncategoryMap.get(iucnCategory) + "' ) ");
                    loadAnimals();
                    reset();
                }
                

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jComboBox1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jComboBox1KeyReleased
        
    }//GEN-LAST:event_jComboBox1KeyReleased

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        loadAnimals();
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        int row = jTable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please Select a Animal to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                String breedingID = jLabel5.getText();
                String animalId = jTextField2.getText();
                String name = jTextField3.getText();
                String scientificName = jTextField4.getText();
                Date dateofbirth = jDateChooser1.getDate();
                String animalCount = jTextField8.getText();
                String description = jTextArea1.getText();
                String healthStatus = String.valueOf(jComboBox3.getSelectedItem());
                String gender = String.valueOf(jComboBox4.getSelectedItem());
                String nativeRegion = String.valueOf(jComboBox5.getSelectedItem());
                String category = String.valueOf(jComboBox6.getSelectedItem());
                String iucnCategory = String.valueOf(jComboBox2.getSelectedItem());
                String enclosureName = String.valueOf(jComboBox7.getSelectedItem());
                String keeperID = jLabel16.getText();
                String keeperName = jLabel17.getText();
                String keeperMobile = jLabel18.getText();
                String keeperEmail = jLabel19.getText();

                if (breedingID.equals("BREEDING EVENT ID")) {
                    JOptionPane.showMessageDialog(this, "Please select a Breeding Event", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please Enter Animal Name", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (scientificName.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please Enter Scientific Name", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (dateofbirth == null) {
                    JOptionPane.showMessageDialog(this, "Please enter Animal Date of birth", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (animalCount.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please Enter Animal Count", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (description.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please Enter Description", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (healthStatus.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Health Status", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (gender.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Gender", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (nativeRegion.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Native Region", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (category.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Category", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (iucnCategory.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a IUCN Category", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (enclosureName.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Enclosure", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (keeperID.equals("USER ID")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Keeper", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    boolean isFound = false;
                    String formattedDateOfBirth = new SimpleDateFormat("yyyy-MM-dd").format(dateofbirth);

                    for (int i = 0; i < jTable1.getRowCount(); i++) {

                        String getBreedingID = String.valueOf(jTable1.getValueAt(i, 0));
                        String getAnimalID = String.valueOf(jTable1.getValueAt(i, 1));
                        String getAnimalName = String.valueOf(jTable1.getValueAt(i, 2));
                        String getScientificName = String.valueOf(jTable1.getValueAt(i, 3));
                        String getDateofBirth = String.valueOf(jTable1.getValueAt(i, 4));
                        String getAnimalCount = String.valueOf(jTable1.getValueAt(i, 5));
                        String getDescription = String.valueOf(jTable1.getValueAt(i, 6));
                        String getHealthStatus = String.valueOf(jTable1.getValueAt(i, 7));
                        String getGender = String.valueOf(jTable1.getValueAt(i, 8));
                        String getNativeRegion = String.valueOf(jTable1.getValueAt(i, 9));
                        String getCategory = String.valueOf(jTable1.getValueAt(i, 10));
                        String getIUCNCategory = String.valueOf(jTable1.getValueAt(i, 11));
                        String getEnclosure = String.valueOf(jTable1.getValueAt(i, 12));
                        String getKeeperID = String.valueOf(jTable1.getValueAt(i, 13));

                        if (getAnimalID.equals(animalId) && getAnimalName.equals(name) && getScientificName.equals(scientificName) && getDateofBirth.equals(formattedDateOfBirth)
                                && getAnimalCount.equals(animalCount) && getDescription.equals(description) && getHealthStatus.equals(healthStatus)
                                && getGender.equals(gender) && getNativeRegion.equals(nativeRegion) && getCategory.equals(category)
                                && getIUCNCategory.equals(iucnCategory) && getEnclosure.equals(enclosureName) && getKeeperID.equals(keeperID)) {
                            JOptionPane.showMessageDialog(this, "Animal already Added", "warning", JOptionPane.WARNING_MESSAGE);
                            isFound = true;
                            break;
                        }

                    }

                    if (!isFound) {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                        MySQL.executeIUD("UPDATE `offspring_born` SET `name` = '" + name + "', `scientific_name` = '" + scientificName + "',"
                                + "  `description` = '" + description + "', `animal_count` = '" + animalCount + "', `date_of_birth` = '" + sdf.format(dateofbirth) + "',"
                                + " `animal_category_id` = '" + categoryMap.get(category) + "' , `gender_id` = '" + animalGenderMap.get(gender) + "' ,"
                                + " `enclosure_id` = '" + enclosureMap.get(enclosureName) + "' , `native_region_id` = '" + nativeregionMap.get(nativeRegion) + "' , `health_status_id` = '" + healthstatusMap.get(healthStatus) + "' ,"
                                + " `user_id` = '" + keeperID + "', `breeding_events_id` = '" + breedingID + "',"
                                + " `iucn_category_id` = '" + iucncategoryMap.get(iucnCategory) + "' WHERE `id` = '" + Integer.valueOf(animalId) + "'");
                        loadAnimals();
                        reset();
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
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
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField8;
    // End of variables declaration//GEN-END:variables
    
    private void reset() {
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField8.setText("");
        jTextArea1.setText("");
        
        jLabel16.setText("USER ID");
        jLabel17.setText("FULL NAME");
        jLabel18.setText("MOBILE");
        jLabel19.setText("EMAIL");
        jLabel5.setText("BREEDING EVENT ID");
        
        jDateChooser1.setDate(null);
        
        jComboBox3.setSelectedIndex(0);
        jComboBox4.setSelectedIndex(0);
        jComboBox5.setSelectedIndex(0);
        jComboBox6.setSelectedIndex(0);
        jComboBox7.setSelectedIndex(0);
        jComboBox2.setSelectedIndex(0);
        
        jButton4.setEnabled(true);
        generateAnimalID();
    }
}
