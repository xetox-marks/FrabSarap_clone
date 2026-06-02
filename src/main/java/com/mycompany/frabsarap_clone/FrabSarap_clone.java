package com.mycompany.frabsarap_clone;

import java.awt.*;
import javax.swing.*;

public class FrabSarap_clone {

    public static void main(String[] args) {
        FrabSarap_login FrabSarap_loginFrame = new FrabSarap_login();
        FrabSarap_loginFrame.setVisible(true);
        FrabSarap_loginFrame.pack();
        FrabSarap_loginFrame.setLocationRelativeTo(null);     
        
        FrabSarap_loginFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
    }
}
