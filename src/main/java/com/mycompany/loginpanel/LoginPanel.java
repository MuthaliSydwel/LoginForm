/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginpanel;

/**
 *
 * @author 25047000
 */
import javax.swing.*;
public class LoginPanel {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame();
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        Login panel = new Login();
        frame.add(panel);
        frame.setVisible(true);
        
    }
}
