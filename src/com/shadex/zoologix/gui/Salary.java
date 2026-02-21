package com.shadex.zoologix.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.shadex.zoologix.connection.MySQL;
import java.awt.Window;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import model.User;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author Dell
 */
public class Salary extends javax.swing.JFrame {

    public static Salary salary;

    public Salary() {
        initComponents();
        disabledComponents();
        loadSalary("");
        setPlaceholders();
    }
    
    private void setPlaceholders(){
        jTextField8.putClientProperty("Jcomponent.roundRect", true);
        jTextField8.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search by Employee Name ");
        jTextField8.putClientProperty(FlatClientProperties.STYLE, "margin:0,10,0,10");
        jTextField8.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
    }

    public void setUserId(String id) {

        jLabel2.setText(id);
    }

    public void setUserName(String name) {
        jLabel4.setText(name);
    }

    private void disabledComponents() {
        jTextField6.setEditable(false);
        jTextField5.setEditable(false);
        jTextField4.setEditable(false);
        jTextField5.setText("0");
    }

    private void enableComponents() {
        jTextField6.setEditable(true);
        jTextField5.setEditable(true);
        jTextField4.setEditable(true);
        jTextField5.setText("1.5");
    }

    private void reset() {
        jLabel2.setText("0000");
        jLabel4.setText("Name");
        jTextField1.setText("0");
        jTextField2.setText("0");
        jTextField3.setText("0");
        jTextField6.setText("0");
        jTextField4.setText("0");
        disabledComponents();
        jTextField7.setText("0");
        jCheckBox1.setSelected(false);
        jTable1.clearSelection();
    }

    private void loadSalary(String name) {
        DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
        dtm.setRowCount(0);
        try {
            ResultSet rs = MySQL.executeSearch("SELECT * FROM `salary` INNER JOIN `user` ON `salary`.`user_id` = `user`.`id` WHERE `user`.`name`  LIKE '" + name + "%'");
            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("salary.id"));
                v.add(rs.getString("user.id"));
                v.add(rs.getString("user.name"));
                v.add(rs.getString("basic_salary"));
                v.add(rs.getString("bonus"));
                v.add(rs.getString("deductions"));
                v.add(rs.getString("ot_hours"));
                v.add(rs.getString("ot_rate"));
                v.add(rs.getString("ot_amount"));
                v.add(rs.getString("net_salary"));

                dtm.addRow(v);
            }
            jTable1.setModel(dtm);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void calSalary() {
        double salary = 0;
        String basicSalary = jTextField1.getText();

        if (basicSalary.isEmpty() || basicSalary.equals("0")) {
            JOptionPane.showMessageDialog(this, "Please enter salary", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!String.valueOf(basicSalary).matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField2.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField3.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField6.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField5.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField4.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!jTextField7.getText().matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            double epf = (Double.parseDouble(basicSalary) / 100) * 8;
            DecimalFormat df_obj = new DecimalFormat("#.##");
            jTextField3.setText(String.valueOf(df_obj.format(epf)));

            salary += Double.valueOf(basicSalary);
            salary += Double.valueOf(jTextField2.getText());
            salary -= Double.valueOf(jTextField3.getText());

            if (jCheckBox1.isSelected()) {
                if (!jTextField6.getText().equals("0")) {
                    calOT(Integer.parseInt(jTextField6.getText()), Double.parseDouble(jTextField5.getText()));
                }

                salary += Double.valueOf(jTextField4.getText());
            }
            jTextField7.setText(String.valueOf(salary));
        }

    }

    private void calOT(int totalHours, double rate) {
        double baseSalary = Double.valueOf(jTextField1.getText());
        double salaryPerHour = (baseSalary / 20) / 8;
        double salaryPerHourWithOT = salaryPerHour * rate;
        double otAmount = salaryPerHourWithOT * totalHours;
        DecimalFormat df_obj = new DecimalFormat("#.##");
        jTextField4.setText(String.valueOf(df_obj.format(otAmount)));

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTextField8 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1190, 800));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), " Employee Salary ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 0, 0))); // NOI18N
        jPanel1.setName(""); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(1190, 800));
        jPanel1.setRequestFocusEnabled(false);

        jButton1.setBackground(new java.awt.Color(0, 51, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Select Employee");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Employee ID :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("0000");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Full Name :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Name");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Basic Salary :");

        jTextField1.setText("0");
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Bonus :");

        jTextField2.setText("0");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Deductions :");

        jTextField3.setText("0");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), "OT Rates", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(0, 0, 0))); // NOI18N
        jPanel2.setForeground(new java.awt.Color(0, 0, 0));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("OT Amount :");

        jTextField4.setText("0");

        jTextField5.setText("0");
        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("OT Rate :");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("OT Hours :");

        jTextField6.setText("0");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField6))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField5))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTextField7.setText("0");
        jTextField7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField7ActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Net Salary :");

        jButton2.setBackground(new java.awt.Color(0, 51, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Save Salary");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Salary ID", "Employer ID", "Full Name", "Basic Salary", "Bonus", "Deductions", "OT Hours", "OT Rate ( % )", "OT Amount", "Net Salary"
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
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jTextField8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField8KeyReleased(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 51, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Get Salary History");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 51, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Issue Pay Sheet");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 51, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Update Salary");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(0, 51, 0));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Clear All");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jCheckBox1.setForeground(new java.awt.Color(0, 0, 0));
        jCheckBox1.setText("Include OT");
        jCheckBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jCheckBox1ItemStateChanged(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(0, 51, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Calaculate Net Salary");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(207, 207, 207))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField1))
                                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField2))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField3))
                                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jTextField7, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE))))
                        .addGap(18, 18, 18)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 553, Short.MAX_VALUE)
                        .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addGap(18, 18, 18))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(141, 141, 141)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(200, 200, 200))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(119, 119, 119))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addComponent(jCheckBox1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1184, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 802, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        getAccessibleContext().setAccessibleDescription("");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String employee = "User3";
        UserView employeeView = new UserView(null, true, employee);
        employeeView.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        String employeeId = jLabel2.getText();
        String employeeName = jLabel4.getText();
        String basicSalary = jTextField1.getText();
        String bonus = jTextField2.getText();
        String deductions = jTextField3.getText();
        String otHours = jTextField6.getText();
        String otRates = jTextField5.getText();
        String otAmount = jTextField4.getText();
        String netSalary = jTextField7.getText();

        if (employeeId.equals("0000") || employeeId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Select Employee", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (employeeName.isEmpty() || employeeName.equals("Name")) {
            JOptionPane.showMessageDialog(this, "Please Select Employee", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (basicSalary.isEmpty() || basicSalary.equals("0")) {
            JOptionPane.showMessageDialog(this, "Please Enter Basic Salary", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!basicSalary.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (bonus.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Bonus", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!bonus.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (deductions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Deductions", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!deductions.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otHours.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter OT Hours", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otHours.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid hours", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otRates.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter OT Rates", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otRates.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Rate", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otAmount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otAmount.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (netSalary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Net Salary", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!netSalary.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {

            try {
                ResultSet rs = MySQL.executeSearch("SELECT * FROM `salary` WHERE `user_id` = '" + employeeId + "' ");
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Employee Already Exists", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    MySQL.executeIUD("INSERT INTO `salary` (`basic_salary` , `bonus` , `deductions` , `ot_hours` , `ot_rate` , `ot_amount` , `net_salary` ,`user_id`)"
                            + "VALUES ('" + Double.valueOf(basicSalary) + "' ,'" + Double.valueOf(bonus) + "' , '" + Double.valueOf(deductions) + "' , '" + Integer.valueOf(otHours) + "' , '" + Double.valueOf(otRates) + "' , '" + Double.valueOf(otAmount) + "' , '" + Double.valueOf(netSalary) + "' , '" + Integer.valueOf(employeeId) + "' ) ");
                    JOptionPane.showMessageDialog(this, "Salary Information Add Suceess", "Success", JOptionPane.INFORMATION_MESSAGE);
                    reset();
                    loadSalary("");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }


    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        String path = "src/report/salaryHistory.jasper";
        HashMap<String, Object> parameters = new HashMap<>();

        try {

            JRTableModelDataSource dataSource = new JRTableModelDataSource(jTable1.getModel());

            JasperPrint jasperPrint = JasperFillManager.fillReport(path, parameters, dataSource);
            JasperViewer jasperViewer = new JasperViewer(jasperPrint, false);
            jasperViewer.setVisible(true);
        } catch (Exception e) {
           e.printStackTrace();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        int row = jTable1.getSelectedRow();
        if (row != -1) {
            String getSalaryId = String.valueOf(jTable1.getValueAt(row, 0));
            String getEmployeeId = String.valueOf(jTable1.getValueAt(row, 1));
            String getFullName = String.valueOf(jTable1.getValueAt(row, 2));
            String getBasicSalary = String.valueOf(jTable1.getValueAt(row, 3));
            String getBonus = String.valueOf(jTable1.getValueAt(row, 4));
            String getDeductions = String.valueOf(jTable1.getValueAt(row, 5));
            String getOTHours = String.valueOf(jTable1.getValueAt(row, 6));
            String getOTRate = String.valueOf(jTable1.getValueAt(row, 7));
            String getOTAmount = String.valueOf(jTable1.getValueAt(row, 8));
            String getNetSalary = String.valueOf(jTable1.getValueAt(row, 9));
            String designation = "";

            try {
                ResultSet resultSet = MySQL.executeSearch("SELECT `type` FROM `usertype` INNER JOIN `user` ON `usertype`.`id` = `user`.`usertype_id` WHERE `user`.`id` = '" + getEmployeeId + "' ");
                if (resultSet.next()) {
                    designation = resultSet.getString("usertype.type");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            Window parentWindow = SwingUtilities.getWindowAncestor(this);
            User user = new User(getSalaryId, getEmployeeId, getFullName, getBasicSalary, getBonus, getDeductions, getOTHours, getOTRate, getOTAmount, getNetSalary, designation);
            PaySheet paySheet = new PaySheet((java.awt.Frame) parentWindow, true, user);
            paySheet.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Please select employee", "Warning", JOptionPane.WARNING_MESSAGE);
        }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        String employeeId = jLabel2.getText();
        String employeeName = jLabel4.getText();
        String basicSalary = jTextField1.getText();
        String bonus = jTextField2.getText();
        String deductions = jTextField3.getText();
        String otHours = jTextField6.getText();
        String otRates = jTextField5.getText();
        String otAmount = jTextField4.getText();
        String netSalary = jTextField7.getText();

        if (employeeId.equals("0000") || employeeId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Select Employee", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (employeeName.isEmpty() || employeeName.equals("Name")) {
            JOptionPane.showMessageDialog(this, "Please Select Employee", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (basicSalary.isEmpty() || basicSalary.equals("0")) {
            JOptionPane.showMessageDialog(this, "Please Enter Basic Salary", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!basicSalary.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (bonus.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Bonus", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!bonus.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (deductions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Deductions", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!deductions.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otHours.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter OT Hours", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otHours.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid hours", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otRates.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter OT Rates", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otRates.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Rate", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (otAmount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!otAmount.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (netSalary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Net Salary", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (!netSalary.matches("^\\d+(\\.\\d+)?$")) {
            JOptionPane.showMessageDialog(this, "Please Enter valid Amount", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {

            try {
                ResultSet rs = MySQL.executeSearch("SELECT * FROM `salary` WHERE `user_id` = '" + employeeId + "' ");
                if (rs.next()) {
                    int row = jTable1.getSelectedRow();
                    if (row != -1) {

                        String getEmployeeId = String.valueOf(jTable1.getValueAt(row, 0));
                        String getFullName = String.valueOf(jTable1.getValueAt(row, 1));
                        String getBasicSalary = String.valueOf(jTable1.getValueAt(row, 2));
                        String getBonus = String.valueOf(jTable1.getValueAt(row, 3));
                        String getDeductions = String.valueOf(jTable1.getValueAt(row, 4));
                        String getOTHours = String.valueOf(jTable1.getValueAt(row, 5));
                        String getOTRate = String.valueOf(jTable1.getValueAt(row, 6));
                        String getOTAmount = String.valueOf(jTable1.getValueAt(row, 7));
                        String getNetSalary = String.valueOf(jTable1.getValueAt(row, 8));

                        if (employeeId.equals(getEmployeeId)
                                && employeeName.equals(getFullName)
                                && basicSalary.equals(getBasicSalary)
                                && bonus.equals(getBonus)
                                && deductions.equals(getDeductions)
                                && otHours.equals(getOTHours)
                                && otRates.equals(getOTRate)
                                && otAmount.equals(getOTAmount)
                                && netSalary.equals(getNetSalary)) {
                            JOptionPane.showMessageDialog(this, "Details Already exists", "Warning", JOptionPane.WARNING_MESSAGE);
                        } else {
                            try {
                                MySQL.executeIUD("UPDATE `salary` SET"
                                        + " `basic_salary` = '" + Double.valueOf(basicSalary) + "' ,"
                                        + "`bonus` = '" + Double.valueOf(bonus) + "' ,"
                                        + " `deductions` = '" + Double.valueOf(deductions) + "' ,"
                                        + " `ot_hours` = '" + Integer.valueOf(otHours) + "' ,"
                                        + " `ot_rate` = '" + Double.valueOf(otRates) + "' ,"
                                        + " `ot_amount` = '" + Double.valueOf(otAmount) + "' ,"
                                        + " `net_salary` = '" + Double.valueOf(netSalary) + "'"
                                        + " WHERE `user_id` = '" + Integer.valueOf(employeeId) + "'  ");
                                JOptionPane.showMessageDialog(this, "Salary details update success", "Success", JOptionPane.INFORMATION_MESSAGE);
                                reset();
                                loadSalary("");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Select row before update", "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Employee Does not Exists", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        reset();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jCheckBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jCheckBox1ItemStateChanged
        if (jCheckBox1.isSelected()) {
            enableComponents();
        } else {
            disabledComponents();
        }
    }//GEN-LAST:event_jCheckBox1ItemStateChanged

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked

        if (evt.getClickCount() == 2) {
            int row = jTable1.getSelectedRow();
            String getEmployeeId = String.valueOf(jTable1.getValueAt(row, 0));
            String getFullName = String.valueOf(jTable1.getValueAt(row, 1));
            String getBasicSalary = String.valueOf(jTable1.getValueAt(row, 2));
            String getBonus = String.valueOf(jTable1.getValueAt(row, 3));
            String getDeductions = String.valueOf(jTable1.getValueAt(row, 4));
            String getOTHours = String.valueOf(jTable1.getValueAt(row, 5));
            String getOTRate = String.valueOf(jTable1.getValueAt(row, 6));
            String getOTAmount = String.valueOf(jTable1.getValueAt(row, 7));
            String getNetSalary = String.valueOf(jTable1.getValueAt(row, 8));

            jLabel2.setText(getEmployeeId);
            jLabel4.setText(getFullName);
            jTextField1.setText(getBasicSalary);
            jTextField2.setText(getBonus);
            jTextField3.setText(getDeductions);
            jTextField6.setText(getOTHours);
            jTextField5.setText(getOTRate);
            jTextField4.setText(getOTAmount);
            jTextField7.setText(getNetSalary);

        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased

    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        calSalary();
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jTextField8KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField8KeyReleased
     loadSalary(jTextField8.getText());
    }//GEN-LAST:event_jTextField8KeyReleased

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton8;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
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
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    // End of variables declaration//GEN-END:variables
}
