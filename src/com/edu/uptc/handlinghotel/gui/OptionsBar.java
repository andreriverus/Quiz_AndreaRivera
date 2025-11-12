package com.edu.uptc.handlinghotel.gui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class OptionsBar extends JMenuBar{
    private static final long serialVersionUID = 1L;

    private JMenu optMenuRooms;
    private JMenu optMenuReservations;
    private JMenuItem optItemRooms;
    private JMenuItem optItemReservations;

    private MainWindow mainWindow;

    public OptionsBar(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.setBackground(Color.WHITE);

       this.optMenuRooms = new JMenu("Habitaciones");
        this.optMenuReservations = new JMenu("Reservas");

        this.optItemRooms = new JMenuItem("Ver Habitaciones");
        this.optItemReservations = new JMenuItem("Ver Reservas");

        this.optItemRooms.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainWindow.showRooms();
            }
        });

        this.optItemReservations.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainWindow.showReservations();
            }
        });

        this.optMenuRooms.add(optItemRooms);
        this.optMenuReservations.add(optItemReservations);

        this.add(optMenuRooms);
        this.add(optMenuReservations);
    }
}