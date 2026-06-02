
package com.mycompany.frabsarap_clone;

import javax.swing.SwingUtilities;
import javax.swing.*;


public class FrabSarap_Home extends javax.swing.JFrame {

    /**
     * Creates new form FrabSarap_Home
     */
    public FrabSarap_Home() {
        initComponents();
        
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        profilePopUpMenu = new javax.swing.JPopupMenu();
        Account = new javax.swing.JMenuItem();
        viewProfile = new javax.swing.JMenuItem();
        Settings = new javax.swing.JMenuItem();
        LogOut = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLogo = new javax.swing.JLabel();
        jProfile = new javax.swing.JLabel(FrabSarap_login.sharedUsername);
        jHome = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jGoToMainDish = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jGoToAppetizer = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jGoToBeverages = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jGoToDesserts = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jGoToSnacks = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jGoToAddOns = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();

        profilePopUpMenu.setToolTipText("");

        profilePopUpMenu.add(Account);
        profilePopUpMenu.add(viewProfile);
        profilePopUpMenu.add(Settings);
        profilePopUpMenu.add(LogOut);

        Account.addActionListener(evt -> {
            // Open the Logout JFrame or perform logout logic
            new Account().setVisible(true);  // Assumes LogoutFrame is a JFrame class
            this.dispose();
        });

        viewProfile.addActionListener(evt -> {
            // Open the Logout JFrame or perform logout logic
            new viewProfile().setVisible(true);  // Assumes LogoutFrame is a JFrame class
            this.dispose();
        });

        LogOut.addActionListener(evt -> {
            // Open the Logout JFrame or perform logout logic
            new LogOut().setVisible(true);  // Assumes LogoutFrame is a JFrame class
            this.dispose();
        });

        Account.setText("Account");
        Account.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AccountActionPerformed(evt);
            }
        });

        viewProfile.setText("View Profile");

        Settings.setText("Settings");

        LogOut.setText("LogOut");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 800));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setName(""); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 800));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLogo.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLogo.setForeground(new java.awt.Color(250, 144, 34));
        jLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLogo.setIcon(new javax.swing.ImageIcon("C:\\NetBeans Projects\\FrabSarap_clone\\src\\main\\java\\com\\mycompany\\frabsarap_clone\\icon\\Logo (2).png")); // NOI18N
        jLogo.setText("FrabSarap");
        jLogo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLogo.setName("FrabSarap"); // NOI18N
        jLogo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLogoMouseClicked(evt);
            }
        });

        jProfile.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jProfile.setIcon(new javax.swing.ImageIcon("C:\\NetBeans Projects\\FrabSarap_clone\\src\\main\\java\\com\\mycompany\\frabsarap_clone\\icon\\user_home.png")); // NOI18N
        jProfile.setToolTipText(FrabSarap_login.sharedUsername);
        jProfile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jProfileMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jProfileMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jProfileMouseExited(evt);
            }
        });

        jHome.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jHome.setIcon(new javax.swing.ImageIcon("C:\\NetBeans Projects\\FrabSarap_clone\\src\\main\\java\\com\\mycompany\\frabsarap_clone\\icon\\house-chimney.png")); // NOI18N
        jHome.setToolTipText("Home");
        jHome.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jHome.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jHomeMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLogo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 574, Short.MAX_VALUE)
                .addComponent(jHome)
                .addGap(87, 87, 87)
                .addComponent(jProfile)
                .addGap(218, 218, 218))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jProfile)
                            .addComponent(jHome))))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 1200, 100);

        jPanel3.setBackground(new java.awt.Color(86, 86, 86));

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("© 2025 FrabSarap. All rights reserved.");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(451, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(443, 443, 443))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(37, 37, 37))
        );

        jPanel1.add(jPanel3);
        jPanel3.setBounds(0, 700, 1200, 100);

        jPanel4.setPreferredSize(new java.awt.Dimension(1200, 450));
        jPanel4.setLayout(null);

        jPanel5.setBackground(new java.awt.Color(0, 0, 0, 120));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 56)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Welcome to FrabSarap!");

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Fresh. Fast. Flavorful. Enjoy your favorite dishes delivered to your door.  ");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(180, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(178, 178, 178))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(286, 286, 286)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(jLabel2)
                .addGap(49, 49, 49)
                .addComponent(jLabel5)
                .addContainerGap(167, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel5);
        jPanel5.setBounds(0, 0, 1200, 450);

        jLabel4.setIcon(new javax.swing.ImageIcon("C:\\NetBeans Projects\\FrabSarap_clone\\src\\main\\java\\com\\mycompany\\frabsarap_clone\\icon\\photo-1600891964599-f61ba0e24092.png")); // NOI18N
        jLabel4.setText("jLabel4");
        jPanel4.add(jLabel4);
        jLabel4.setBounds(0, 0, 1200, 450);

        jPanel1.add(jPanel4);
        jPanel4.setBounds(0, 100, 1200, 450);

        jGoToMainDish.setBackground(new java.awt.Color(255, 255, 255));
        jGoToMainDish.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToMainDish.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToMainDish.setName(""); // NOI18N
        jGoToMainDish.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToMainDishMouseClicked(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Main Dishs");

        javax.swing.GroupLayout jGoToMainDishLayout = new javax.swing.GroupLayout(jGoToMainDish);
        jGoToMainDish.setLayout(jGoToMainDishLayout);
        jGoToMainDishLayout.setHorizontalGroup(
            jGoToMainDishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToMainDishLayout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(41, 41, 41))
        );
        jGoToMainDishLayout.setVerticalGroup(
            jGoToMainDishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToMainDishLayout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(16, 16, 16))
        );

        jPanel1.add(jGoToMainDish);
        jGoToMainDish.setBounds(240, 590, 140, 60);

        jGoToAppetizer.setBackground(new java.awt.Color(255, 255, 255));
        jGoToAppetizer.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToAppetizer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToAppetizer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToAppetizerMouseClicked(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Appetizers");

        javax.swing.GroupLayout jGoToAppetizerLayout = new javax.swing.GroupLayout(jGoToAppetizer);
        jGoToAppetizer.setLayout(jGoToAppetizerLayout);
        jGoToAppetizerLayout.setHorizontalGroup(
            jGoToAppetizerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToAppetizerLayout.createSequentialGroup()
                .addContainerGap(36, Short.MAX_VALUE)
                .addComponent(jLabel10)
                .addGap(38, 38, 38))
        );
        jGoToAppetizerLayout.setVerticalGroup(
            jGoToAppetizerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jGoToAppetizerLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel1.add(jGoToAppetizer);
        jGoToAppetizer.setBounds(60, 590, 140, 60);

        jGoToBeverages.setBackground(new java.awt.Color(255, 255, 255));
        jGoToBeverages.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToBeverages.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToBeverages.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToBeveragesMouseClicked(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Beverages");

        javax.swing.GroupLayout jGoToBeveragesLayout = new javax.swing.GroupLayout(jGoToBeverages);
        jGoToBeverages.setLayout(jGoToBeveragesLayout);
        jGoToBeveragesLayout.setHorizontalGroup(
            jGoToBeveragesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jGoToBeveragesLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel11)
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jGoToBeveragesLayout.setVerticalGroup(
            jGoToBeveragesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToBeveragesLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addGap(18, 18, 18))
        );

        jPanel1.add(jGoToBeverages);
        jGoToBeverages.setBounds(420, 590, 140, 60);

        jGoToDesserts.setBackground(new java.awt.Color(255, 255, 255));
        jGoToDesserts.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToDesserts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToDesserts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToDessertsMouseClicked(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Desserts");

        javax.swing.GroupLayout jGoToDessertsLayout = new javax.swing.GroupLayout(jGoToDesserts);
        jGoToDesserts.setLayout(jGoToDessertsLayout);
        jGoToDessertsLayout.setHorizontalGroup(
            jGoToDessertsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToDessertsLayout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(42, 42, 42))
        );
        jGoToDessertsLayout.setVerticalGroup(
            jGoToDessertsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToDessertsLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(18, 18, 18))
        );

        jPanel1.add(jGoToDesserts);
        jGoToDesserts.setBounds(600, 590, 140, 60);

        jGoToSnacks.setBackground(new java.awt.Color(255, 255, 255));
        jGoToSnacks.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToSnacks.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToSnacks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToSnacksMouseClicked(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Snacks");

        javax.swing.GroupLayout jGoToSnacksLayout = new javax.swing.GroupLayout(jGoToSnacks);
        jGoToSnacks.setLayout(jGoToSnacksLayout);
        jGoToSnacksLayout.setHorizontalGroup(
            jGoToSnacksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jGoToSnacksLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel13)
                .addContainerGap(51, Short.MAX_VALUE))
        );
        jGoToSnacksLayout.setVerticalGroup(
            jGoToSnacksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToSnacksLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addGap(18, 18, 18))
        );

        jPanel1.add(jGoToSnacks);
        jGoToSnacks.setBounds(790, 590, 140, 60);

        jGoToAddOns.setBackground(new java.awt.Color(255, 255, 255));
        jGoToAddOns.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jGoToAddOns.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jGoToAddOns.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jGoToAddOnsMouseClicked(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Add-Ons");

        javax.swing.GroupLayout jGoToAddOnsLayout = new javax.swing.GroupLayout(jGoToAddOns);
        jGoToAddOns.setLayout(jGoToAddOnsLayout);
        jGoToAddOnsLayout.setHorizontalGroup(
            jGoToAddOnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jGoToAddOnsLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel14)
                .addContainerGap(49, Short.MAX_VALUE))
        );
        jGoToAddOnsLayout.setVerticalGroup(
            jGoToAddOnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jGoToAddOnsLayout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(16, 16, 16))
        );

        jPanel1.add(jGoToAddOns);
        jGoToAddOns.setBounds(990, 590, 140, 60);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
       
   
    private void jGoToMainDishMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToMainDishMouseClicked
        MainDish maindish = new MainDish();
        maindish.show();
        dispose();
    }//GEN-LAST:event_jGoToMainDishMouseClicked

    private void jLogoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLogoMouseClicked
        FrabSarap_Home frabsarap_home = new FrabSarap_Home();
        frabsarap_home.show();
        dispose();
    }//GEN-LAST:event_jLogoMouseClicked

    private void jGoToAppetizerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToAppetizerMouseClicked
        Appetizer appetizer = new Appetizer();
        appetizer.show();
        dispose();
    }//GEN-LAST:event_jGoToAppetizerMouseClicked

    private void jGoToBeveragesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToBeveragesMouseClicked
        Beverages beverages = new Beverages();
        beverages.show();
        dispose();
    }//GEN-LAST:event_jGoToBeveragesMouseClicked

    private void jGoToDessertsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToDessertsMouseClicked
        Desserts desserts = new Desserts();
        desserts.show();
        dispose();
    }//GEN-LAST:event_jGoToDessertsMouseClicked

    private void jGoToSnacksMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToSnacksMouseClicked
        Snacks snacks = new Snacks();
        snacks.show();
        dispose();
    }//GEN-LAST:event_jGoToSnacksMouseClicked

    private void jGoToAddOnsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jGoToAddOnsMouseClicked
        AddOns addons = new AddOns();
        addons.show();
        dispose();
    }//GEN-LAST:event_jGoToAddOnsMouseClicked

    private void jHomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jHomeMouseClicked
        FrabSarap_Home frabsarap_home = new FrabSarap_Home();
        frabsarap_home.show();
        dispose();
    }//GEN-LAST:event_jHomeMouseClicked

    private void jProfileMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jProfileMouseEntered
        
    }//GEN-LAST:event_jProfileMouseEntered

    private void jProfileMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jProfileMouseExited
       
    }//GEN-LAST:event_jProfileMouseExited

    private void jProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jProfileMouseClicked
        if (profilePopUpMenu != null) {
            profilePopUpMenu.show(jProfile, 0, 0);
        }
    }//GEN-LAST:event_jProfileMouseClicked

    private void AccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AccountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AccountActionPerformed
    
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
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrabSarap_Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrabSarap_Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrabSarap_Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrabSarap_Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrabSarap_Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem Account;
    private javax.swing.JMenuItem LogOut;
    private javax.swing.JMenuItem Settings;
    private javax.swing.JPanel jGoToAddOns;
    private javax.swing.JPanel jGoToAppetizer;
    private javax.swing.JPanel jGoToBeverages;
    private javax.swing.JPanel jGoToDesserts;
    private javax.swing.JPanel jGoToMainDish;
    private javax.swing.JPanel jGoToSnacks;
    private javax.swing.JLabel jHome;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLogo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel jProfile;
    private javax.swing.JPopupMenu profilePopUpMenu;
    private javax.swing.JMenuItem viewProfile;
    // End of variables declaration//GEN-END:variables
}
