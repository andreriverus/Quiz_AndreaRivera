package com.edu.uptc.handlinghotel.gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class LoginWindow extends JFrame{
    private PanelLeftLoginWindow panelLeftLoginWindow;
    private PanelRightLoginWindow panelRightLoginWindow;

    public LoginWindow() {
        this.initComponents();
        this.addComponents();
    }

    private void initComponents() {
        setUpScreen();
        initializeComponent();
    }

    private void setUpScreen() {
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
        setTitle("Login");
    }

    private void initializeComponent() {
        this.panelLeftLoginWindow = new PanelLeftLoginWindow();
        this.panelRightLoginWindow = new PanelRightLoginWindow();
    }

    private void addComponents() {
        this.add(panelLeftLoginWindow, BorderLayout.WEST);
        this.add(panelRightLoginWindow, BorderLayout.EAST);
    }

    public static void main(String[] args) {
        LoginWindow login = new LoginWindow();
        login.setVisible(true);
    }
}