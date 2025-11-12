package com.edu.uptc.handlinghotel.gui;


import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelNorthMainWindow extends JPanel{
    private JLabel lblTitleMainWindow;
    private MainWindow mainWindow;

    public PanelNorthMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setBackground(Color.WHITE);
        this.lblTitleMainWindow = new JLabel("ADMINISTRACIÓN DE PELÍCULAS");
        Font actualFont = this.lblTitleMainWindow.getFont();
        Font fontTitle = new Font(actualFont.getName(), Font.BOLD, 24);

        this.setBorder(new EmptyBorder(20, 0, 0, 0));

        this.lblTitleMainWindow.setFont(fontTitle);
        this.lblTitleMainWindow.setBorder(new EmptyBorder(0, 30, 0, 80));
        this.setLayout(new FlowLayout());
        this.add(this.lblTitleMainWindow);
    }

    public JLabel getLblTitleMainWindow() {
        return lblTitleMainWindow;
    }
}
