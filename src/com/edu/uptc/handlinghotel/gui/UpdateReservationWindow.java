package com.edu.uptc.handlinghotel.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class UpdateReservationWindow extends JFrame {

    private JTextField txtReservationCode;
    private JTextField txtDepartureDate;
    private JButton btnUpdate;
    private JButton btnCancel;

    private MainWindow mainWindow;

    public UpdateReservationWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setTitle("Finalizar Reserva");
        setSize(400, 200);
        setLocationRelativeTo(mainWindow);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setupLayout();
        setupListeners();
    }

    private void initComponents() {
        txtReservationCode = new JTextField();
        txtReservationCode.setEditable(false);
        txtDepartureDate = new JTextField();

        btnUpdate = new JButton("Finalizar Reserva");
        btnCancel = new JButton("Cancelar");
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Código Reserva:"));
        formPanel.add(txtReservationCode);

        formPanel.add(new JLabel("Fecha Salida (YYYY-MM-DD):"));
        formPanel.add(txtDepartureDate);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnUpdate);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void setupListeners() {
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateReservation();
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    public void setReservationCode(String reservationCode) {
        if (reservationCode != null && !reservationCode.isEmpty()) {
            txtReservationCode.setText(reservationCode);
            System.out.println("Código de reserva establecido en ventana: " + reservationCode);
        }
    }

    private void updateReservation() {
        String reservationCode = txtReservationCode.getText().trim();
        String departureDateStr = txtDepartureDate.getText().trim();

        if (reservationCode.isEmpty() || departureDateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LocalDate departureDate = LocalDate.parse(departureDateStr);
            boolean updated = mainWindow.getPersistenceRoomReservation()
                    .finalizarReserva(reservationCode, departureDate);

            if (updated) {
                JOptionPane.showMessageDialog(this,
                        "Reserva finalizada exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                mainWindow.refreshTables();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al finalizar reserva. Verifique que:\n- La reserva exista\n- La reserva esté activa",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Formato de fecha inválido. Use YYYY-MM-DD",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}