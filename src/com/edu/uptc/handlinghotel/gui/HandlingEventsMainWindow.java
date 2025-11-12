package com.edu.uptc.handlinghotel.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class HandlingEventsMainWindow implements ActionListener {

    public static final String SHOW_ROOMS = "SHOW_ROOMS";
    public static final String SHOW_RESERVATIONS = "SHOW_RESERVATIONS";


    private static String selectedRoom = "";
    private static String selectedReservation = "";

    private MainWindow mainWindow;

    public HandlingEventsMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Action performed: " + e.getActionCommand());

        switch(e.getActionCommand()) {
            case SHOW_ROOMS:
                System.out.println("Mostrando habitaciones");
                this.mainWindow.showRooms();
                break;
            case SHOW_RESERVATIONS:
                System.out.println("Mostrando reservas");
                this.mainWindow.showReservations();
                break;
            default:
                System.out.println("Acción no reconocida: " + e.getActionCommand());
        }
    }


    public static void setSelectedRoom(String roomNumber) {
        selectedRoom = roomNumber;
        selectedReservation = "";
        System.out.println("Habitación seleccionada: " + roomNumber);
    }

    public static void setSelectedReservation(String reservationCode) {
        selectedReservation = reservationCode;
        selectedRoom = "";
        System.out.println("Reserva seleccionada: " + reservationCode);
    }

    public static String getSelectedRoom() {
        return selectedRoom;
    }

    public static String getSelectedReservation() {
        return selectedReservation;
    }
}