/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.frabsarap_clone.mypackage;

import javax.swing.JPanel; // For creating the JPanel
import java.awt.Graphics; // For drawing on the panel
import java.awt.Graphics2D; // For more advanced graphics operations
import java.awt.GradientPaint; // For creating the gradient effect
import java.awt.RenderingHints; // For rendering quality settings
import java.awt.Color; // For color definitions

  public class GradientPanel_2 extends JPanel {
       @Override
       protected void paintComponent(Graphics g) {
           super.paintComponent(g);
           Graphics2D g2d = (Graphics2D) g;
           g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
           
           // Define gradient colors
           Color color1 = new Color(255, 248, 215); // First color (e.g., blue)
           Color color2 = new Color(255,238,153); // Second color (e.g., purple)
           
           // Create gradient paint
           GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
           g2d.setPaint(gp);
           g2d.fillRect(0, 0, getWidth(), getHeight());
       }
   }

