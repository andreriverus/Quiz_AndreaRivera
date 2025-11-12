package com.edu.uptc.handlinghotel.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import com.edu.uptc.handlinghotel.persistence.PersistenceHotelRoom;
import com.edu.uptc.handlinghotel.persistence.PersistenceRoomReservation;

public class MainWindow extends JFrame {
    private OptionsBar optionBar;
    private PanelNorthMainWindow panelNorthMainWindow;
    private PanelMiddleMainWindow panelMiddleMainWindow;
    private PanelBottomMainWindow panelBottomMainWindow;

    private AddRoomWindow addRoomWindow;
    private AddReservationWindow addReservationWindow;
    private UpdateReservationWindow updateReservationWindow;

    private HandlingEventsMainWindow handlingEventsMainWindow;
    private PersistenceHotelRoom persistenceHotelRoom;
    private PersistenceRoomReservation persistenceRoomReservation;

    private boolean showingRooms = true;
    private String loggedInUser;

    public MainWindow() {
        setSize(1024, 690);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.WHITE);
        setTitle("Sistema de Gestión Hotelera - Usuario: " + (loggedInUser != null ? loggedInUser : ""));

        this.handlingEventsMainWindow = new HandlingEventsMainWindow(this);
        this.persistenceHotelRoom = new PersistenceHotelRoom();
        this.persistenceRoomReservation = new PersistenceRoomReservation(this.persistenceHotelRoom);

        this.persistenceHotelRoom.loadFile();
        this.persistenceRoomReservation.loadFile();

        this.optionBar = new OptionsBar(this);
        this.panelNorthMainWindow = new PanelNorthMainWindow(this);
        this.panelMiddleMainWindow = new PanelMiddleMainWindow(this);
        this.panelBottomMainWindow = new PanelBottomMainWindow(this);

        this.addRoomWindow = new AddRoomWindow(this, loggedInUser);
        this.addReservationWindow = new AddReservationWindow(this);
        this.updateReservationWindow = new UpdateReservationWindow(this);

        this.setJMenuBar(optionBar);
        this.add(panelNorthMainWindow, BorderLayout.NORTH);
        this.add(this.panelMiddleMainWindow, BorderLayout.CENTER);
        this.add(panelBottomMainWindow, BorderLayout.SOUTH);

        this.showRooms();
    }

    public void setLoggedInUser(String username) {
        this.loggedInUser = username;
        setTitle("Sistema de Gestión Hotelera - Usuario: " + username);

        if (this.addRoomWindow != null) {
            this.addRoomWindow.setEmployeeName(username);
        }
    }

    public void showRooms() {
        this.showingRooms = true;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE HABITACIONES");

        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{
                "Número",
                "Tipo",
                "Estado",
                "Empleado a Cargo"
        });

        this.panelBottomMainWindow.updateButtons(true);

        this.clearTable();
    }

    public void showReservations() {
        this.showingRooms = false;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE RESERVAS");

        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{
                "Código Reserva",
                "Fecha Entrada",
                "Fecha Salida",
                "Cliente",
                "Habitación",
                "Estado"
        });

        this.panelBottomMainWindow.updateButtons(false);
        this.clearTable();
    }

    public void loadCurrentViewData() {
        if (showingRooms) {
            loadRoomsTable();
        } else {
            loadReservationsTable();
        }
    }

    private void loadRoomsTable() {
        this.clearTable();
        this.persistenceHotelRoom.leerHabitaciones().forEach(room -> {
            Object[] row = new Object[] {
                    room.getRoomNumber(),
                    room.getType().toString(),
                    room.getEstado().toString(),
                    room.getEmployeeName()
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }

    private void loadReservationsTable() {
        this.clearTable();

        this.persistenceRoomReservation.leerReservas().forEach(reservation -> {
            Object[] row = new Object[] {
                    reservation.getReservationCode(),
                    reservation.getEntryDate(),
                    reservation.getDeparture_Date(),
                    reservation.getCustomerName(),
                    reservation.getRoomNumber(),
                    reservation.getActive() ? "Activa" : "Finalizada"
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }

    private void clearTable(){
        this.panelMiddleMainWindow.clearTable();
    }

    public void refreshTables() {
        loadCurrentViewData();
    }

    public boolean isShowingRooms() {
        return showingRooms;
    }

    public PersistenceHotelRoom getPersistenceHotelRoom() {
        return persistenceHotelRoom;
    }

    public PersistenceRoomReservation getPersistenceRoomReservation() {
        return persistenceRoomReservation;
    }

    public OptionsBar getOptionBar() {
        return optionBar;
    }

    public PanelNorthMainWindow getPanelNorthMainWindow() {
        return panelNorthMainWindow;
    }

    public PanelMiddleMainWindow getPanelMiddleMainWindow() {
        return panelMiddleMainWindow;
    }

    public PanelBottomMainWindow getPanelBottomMainWindow() {
        return panelBottomMainWindow;
    }

    public AddRoomWindow getAddRoomWindow() {
        return addRoomWindow;
    }

    public AddReservationWindow getAddReservationWindow() {
        return addReservationWindow;
    }

    public UpdateReservationWindow getUpdateReservationWindow() {
        return updateReservationWindow;
    }

    public HandlingEventsMainWindow getHandlingEventsMainWindow() {
        return handlingEventsMainWindow;
    }

    public String getLoggedInUser() {
        return loggedInUser;
    }

    public static void main(String[] args) {
        MainWindow main = new MainWindow();
        main.setVisible(true);
    }
}