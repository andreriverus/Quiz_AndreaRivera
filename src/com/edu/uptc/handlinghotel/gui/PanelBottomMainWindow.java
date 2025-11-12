package com.edu.uptc.handlinghotel.gui;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelBottomMainWindow extends JPanel{
    private JButton btnAdd;
    private JButton btnList;
    private JButton btnUpdate;
    private JButton btnDelete;
    private MainWindow mainWindow;

    public PanelBottomMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new FlowLayout());
        setBorder(new EmptyBorder(0, 0, 20, 0));
        setBackground(Color.WHITE);

        this.btnAdd = new JButton("Agregar");
        this.btnList = new JButton("Listar");
        this.btnUpdate = new JButton("Actualizar");
        this.btnDelete = new JButton("Eliminar");

        setupButtonActions();

        this.add(btnAdd);
        this.add(btnList);
        this.add(btnUpdate);
        this.add(btnDelete);

        setVisible(true);
    }

    private void setupButtonActions() {
        this.btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (mainWindow.isShowingRooms()) {
                    mainWindow.getAddRoomWindow().setVisible(true);
                } else {
                    mainWindow.getAddReservationWindow().setVisible(true);
                }
            }
        });

        this.btnList.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainWindow.loadCurrentViewData();
            }
        });

        this.btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!mainWindow.isShowingRooms()) {
                    updateReservation();
                }
            }
        });

        this.btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!mainWindow.isShowingRooms()) {
                    deleteReservation();
                }
            }
        });
    }

    private void updateReservation() {
        String selectedReservation = mainWindow.getPanelMiddleMainWindow().getSelectedReservationCode();
        if (selectedReservation == null || selectedReservation.isEmpty()) {
            JOptionPane.showMessageDialog(
                    mainWindow,
                    "Por favor seleccione una reserva de la tabla primero",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        UpdateReservationWindow updateWindow = mainWindow.getUpdateReservationWindow();
        updateWindow.setReservationCode(selectedReservation);
        updateWindow.setVisible(true);
    }

    private void deleteReservation() {
        String selectedReservation = mainWindow.getPanelMiddleMainWindow().getSelectedReservationCode();
        if (selectedReservation == null || selectedReservation.isEmpty()) {
            JOptionPane.showMessageDialog(
                    mainWindow,
                    "Por favor seleccione una reserva de la tabla primero",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );
            mainWindow.loadCurrentViewData();
            return;
        }

        int selectedRow = mainWindow.getPanelMiddleMainWindow().getSelectedRow();
        String customerName = mainWindow.getPanelMiddleMainWindow().getValueAt(selectedRow, 3);
        String estado = mainWindow.getPanelMiddleMainWindow().getValueAt(selectedRow, 5);

        if ("Activa".equals(estado)) {
            JOptionPane.showMessageDialog(
                    mainWindow,
                    "No se puede eliminar una reserva ACTIVA.\n\n" +
                            "Primero debe finalizar la reserva usando el botón 'Actualizar'.",
                    "Reserva Activa",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                mainWindow,
                "¿Está seguro de eliminar la reserva FINALIZADA?\n\n" +
                        "Código: " + selectedReservation + "\n" +
                        "Cliente: " + customerName + "\n" +
                        "Estado: " + estado,
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (option == JOptionPane.YES_OPTION) {
            try {
                boolean deleted = mainWindow.getPersistenceRoomReservation()
                        .eliminarReserva(selectedReservation);

                if (deleted) {
                    JOptionPane.showMessageDialog(
                            mainWindow,
                            "Reserva eliminada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    mainWindow.loadCurrentViewData();
                } else {
                    JOptionPane.showMessageDialog(
                            mainWindow,
                            "Error al eliminar la reserva",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        mainWindow,
                        "Error al eliminar la reserva: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    public void updateButtons(boolean isRoomsView) {
        if (isRoomsView) {
            this.btnAdd.setText("Agregar Habitación");
            this.btnList.setText("Listar Habitaciones");
            this.btnAdd.setVisible(true);
            this.btnList.setVisible(true);
            this.btnUpdate.setVisible(false);
            this.btnDelete.setVisible(false);
        } else {
            this.btnAdd.setText("Agregar Reserva");
            this.btnList.setText("Listar Reservas");
            this.btnUpdate.setText("Actualizar Reserva");
            this.btnDelete.setText("Eliminar Reserva");
            this.btnAdd.setVisible(true);
            this.btnList.setVisible(true);
            this.btnUpdate.setVisible(true);
            this.btnDelete.setVisible(true);
        }
        setVisible(true);
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public JButton getBtnList() {
        return btnList;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }
}