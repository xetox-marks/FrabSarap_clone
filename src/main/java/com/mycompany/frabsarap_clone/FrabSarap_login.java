package com.mycompany.frabsarap_clone;


import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.Timer;
import java.util.Arrays;
import javax.swing.JOptionPane;



public class FrabSarap_login extends javax.swing.JFrame {
    public static String sharedUsername;

    
    public FrabSarap_login() {
        initComponents();
        
        validationTimer = new Timer(300, new ValidationAction());
        validationTimer.start();
    }
    
    
    
    private class ValidationAction implements java.awt.event.ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            char[] password = jPassword_login.getPassword();
            
            // Password length check
            if (password.length >= 8) {
                jpasswordStatus_login.setText("Valid Password");
                jpasswordStatus_login.setForeground(Color.green);
            } else {
                jpasswordStatus_login.setText("Need more than " + (8 - password.length) + " characters");
                jpasswordStatus_login.setForeground(Color.red);
            }
            
            jLogin_button.setEnabled(password.length >= 8);
            
            Arrays.fill(password, '\0');
        }
    }

       
     public void login() {
        // Get the username and password entered by the user
        String username = jUsername_login.getText();
        char[] password = jPassword_login.getPassword();
        String passwordString = new String(password);
        if ("user123".equals(username) && "password123".equals(passwordString)) {
            FrabSarap_login.sharedUsername = username;
            JOptionPane.showMessageDialog(this, "Login Successful!");
            FrabSarap_Home FrabSarap_home = new FrabSarap_Home();
            FrabSarap_home.show();
            dispose();
        } else if ("user123".equals(username) && !"password123".equals(passwordString)) {
            JOptionPane.showMessageDialog(this, "Incorrect Password");
        }  else if (!"user123".equals(username) && "password123".equals(passwordString)) {
            JOptionPane.showMessageDialog(this, "Incorrect Username");
        } else if ("".equals(username)){
            JOptionPane.showMessageDialog(this, "Please Input Username");
        } else {
            JOptionPane.showMessageDialog(this, "Incorrect Username or Password. Try Again.");
        }
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        main_Panel = new javax.swing.JPanel();
        Right_jPanel = new com.mycompany.frabsarap_clone.mypackage.GradientPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jinvalidMessage_login = new javax.swing.JOptionPane();
        Left = new com.mycompany.frabsarap_clone.mypackage.GradientPanel_2();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jUsername_login = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLogin_button = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jSignup_Button_in_login = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jExit_Button = new javax.swing.JButton();
        jcshow_password_login = new javax.swing.JRadioButton();
        jpasswordStatus_login = new javax.swing.JLabel();
        jPassword_login = new javax.swing.JPasswordField();
        jusernameStatus_login = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LOGIN");

        main_Panel.setBackground(new java.awt.Color(255, 255, 255));
        main_Panel.setPreferredSize(new java.awt.Dimension(800, 500));
        main_Panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Right_jPanel.setBackground(new java.awt.Color(6, 214, 160));
        Right_jPanel.setForeground(new java.awt.Color(51, 51, 51));
        Right_jPanel.setPreferredSize(new java.awt.Dimension(400, 500));

        jLabel4.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Copyright © 2025 FrabSarap. All rights reserved.");

        javax.swing.GroupLayout Right_jPanelLayout = new javax.swing.GroupLayout(Right_jPanel);
        Right_jPanel.setLayout(Right_jPanelLayout);
        Right_jPanelLayout.setHorizontalGroup(
            Right_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Right_jPanelLayout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jinvalidMessage_login, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(Right_jPanelLayout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Right_jPanelLayout.setVerticalGroup(
            Right_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Right_jPanelLayout.createSequentialGroup()
                .addContainerGap(85, Short.MAX_VALUE)
                .addGroup(Right_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Right_jPanelLayout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(58, 58, 58)
                        .addComponent(jLabel4)
                        .addGap(64, 64, 64))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Right_jPanelLayout.createSequentialGroup()
                        .addComponent(jinvalidMessage_login, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(215, 215, 215))))
        );

        main_Panel.add(Right_jPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        Left.setBackground(new java.awt.Color(255, 248, 215));
        Left.setMinimumSize(new java.awt.Dimension(400, 500));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(6, 214, 160));
        jLabel1.setText("LOGIN");

        jLabel2.setBackground(new java.awt.Color(102, 102, 102));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Username");

        jUsername_login.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jUsername_login.setForeground(new java.awt.Color(102, 102, 102));
        jUsername_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jUsername_loginActionPerformed(evt);
            }
        });

        jLabel3.setBackground(new java.awt.Color(102, 102, 102));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Password");

        jLogin_button.setBackground(new java.awt.Color(6, 214, 160));
        jLogin_button.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLogin_button.setForeground(new java.awt.Color(51, 51, 51));
        jLogin_button.setText("Login");
        jLogin_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jjLogin_buttonActionPerformed(evt);
            }
        });

        jLabel5.setText("I don't have an account");

        jSignup_Button_in_login.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jSignup_Button_in_login.setForeground(new java.awt.Color(255, 51, 51));
        jSignup_Button_in_login.setText("Sign Up");
        jSignup_Button_in_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSignup_Button_in_loginActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Light", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 181, 236));
        jLabel7.setText("Forgot Password");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });

        jExit_Button.setBackground(new java.awt.Color(6, 214, 160));
        jExit_Button.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jExit_Button.setForeground(new java.awt.Color(51, 51, 51));
        jExit_Button.setText("Exit");
        jExit_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jExit_ButtonActionPerformed(evt);
            }
        });

        jcshow_password_login.setBackground(new java.awt.Color(255, 248, 215));
        jcshow_password_login.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jcshow_password_login.setText("Show Password");
        jcshow_password_login.setOpaque(true);
        jcshow_password_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcshow_password_loginActionPerformed(evt);
            }
        });

        jpasswordStatus_login.setFont(new java.awt.Font("Segoe UI Symbol", 0, 10)); // NOI18N
        jpasswordStatus_login.setForeground(new java.awt.Color(0, 153, 0));
        jpasswordStatus_login.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jpasswordStatus_loginKeyPressed(evt);
            }
        });

        jPassword_login.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPassword_login.setForeground(new java.awt.Color(102, 102, 102));
        jPassword_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPassword_loginActionPerformed(evt);
            }
        });

        jusernameStatus_login.setFont(new java.awt.Font("Segoe UI Light", 0, 10)); // NOI18N

        javax.swing.GroupLayout LeftLayout = new javax.swing.GroupLayout(Left);
        Left.setLayout(LeftLayout);
        LeftLayout.setHorizontalGroup(
            LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LeftLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jLogin_button, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(jExit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
            .addGroup(LeftLayout.createSequentialGroup()
                .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(LeftLayout.createSequentialGroup()
                        .addGap(158, 158, 158)
                        .addComponent(jLabel1))
                    .addGroup(LeftLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jUsername_login, javax.swing.GroupLayout.DEFAULT_SIZE, 347, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, LeftLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jpasswordStatus_login, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(10, 10, 10)
                                .addComponent(jLabel7))
                            .addGroup(LeftLayout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jcshow_password_login))
                            .addComponent(jPassword_login)
                            .addComponent(jusernameStatus_login, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(LeftLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSignup_Button_in_login)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        LeftLayout.setVerticalGroup(
            LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LeftLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addGap(35, 35, 35)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jUsername_login, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addComponent(jusernameStatus_login)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, LeftLayout.createSequentialGroup()
                        .addGap(117, 117, 117)
                        .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jExit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLogin_button, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(122, 122, 122))
                    .addGroup(LeftLayout.createSequentialGroup()
                        .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jcshow_password_login))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPassword_login, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jpasswordStatus_login))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 138, Short.MAX_VALUE)
                        .addGroup(LeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jSignup_Button_in_login)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18))))
        );

        main_Panel.add(Left, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jUsername_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUsername_loginActionPerformed
   
    }//GEN-LAST:event_jUsername_loginActionPerformed
    
    
    private void jjLogin_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jjLogin_buttonActionPerformed
        login();
    }//GEN-LAST:event_jjLogin_buttonActionPerformed
    
    private void jSignup_Button_in_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jSignup_Button_in_loginActionPerformed
        FrabSarap_signup FrabSarap_signupFrame = new FrabSarap_signup();
        FrabSarap_signupFrame.setVisible(true);
        FrabSarap_signupFrame.pack();
        FrabSarap_signupFrame.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_jSignup_Button_in_loginActionPerformed

    private void jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel7MouseClicked

    private void jExit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jExit_ButtonActionPerformed
       System.exit(0);
    }//GEN-LAST:event_jExit_ButtonActionPerformed
    
    
    private void jcshow_password_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcshow_password_loginActionPerformed
       if (jcshow_password_login.isSelected()){
           jPassword_login.setEchoChar((char)0);
       } else {
           jPassword_login.setEchoChar('*');
       }
    }//GEN-LAST:event_jcshow_password_loginActionPerformed
    
    private void jpasswordStatus_loginKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jpasswordStatus_loginKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jpasswordStatus_loginKeyPressed

    private void jPassword_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPassword_loginActionPerformed
    
    }//GEN-LAST:event_jPassword_loginActionPerformed
    
  
    private final javax.swing.Timer validationTimer;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Left;
    private javax.swing.JPanel Right_jPanel;
    private javax.swing.JButton jExit_Button;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JButton jLogin_button;
    private javax.swing.JPasswordField jPassword_login;
    private javax.swing.JButton jSignup_Button_in_login;
    private javax.swing.JTextField jUsername_login;
    private javax.swing.JRadioButton jcshow_password_login;
    private javax.swing.JOptionPane jinvalidMessage_login;
    private javax.swing.JLabel jpasswordStatus_login;
    private javax.swing.JLabel jusernameStatus_login;
    private javax.swing.JPanel main_Panel;
    // End of variables declaration//GEN-END:variables
}
