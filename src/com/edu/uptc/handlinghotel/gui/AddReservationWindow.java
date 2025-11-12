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
import com.edu.uptc.handlinghotel.model.RoomReservation;

public class AddReservationWindow extends JFrame {

    private JTextField txtReservationCode;
    private JTextField txtEntryDate;
    private JTextField txtCustomerName;
    private JTextField txtRoomNumber;
    private JButton btnAdd;
    private JButton btnCancel;

    private MainWindow mainWindow;

    public AddReservationWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setTitle("Agregar Nueva Reserva");
        setSize(400, 350);
        setLocationRelativeTo(mainWindow);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setupLayout();
        setupListeners();
    }

    private void initComponents() {
        txtReservationCode = new JTextField();
        txtEntryDate = new JTextField();
        txtCustomerName = new JTextField();
        txtRoomNumber = new JTextField();
        btnAdd = new JButton("Agregar");
        btnCancel = new JButton("Cancelar");
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Código Reserva:"));
        formPanel.add(txtReservationCode);

        formPanel.add(new JLabel("Fecha Entrada (YYYY-MM-DD):"));
        formPanel.add(txtEntryDate);

        formPanel.add(new JLabel("Nombre Cliente:"));
        formPanel.add(txtCustomerName);

        formPanel.add(new JLabel("Número Habitación:"));
        formPanel.add(txtRoomNumber);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnAdd);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void setupListeners() {
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addReservation();
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void addReservation() {
        String reservationCode = txtReservationCode.getText().trim();
        String entryDateStr = txtEntryDate.getText().trim();
        String customerName = txtCustomerName.getText().trim();
        String roomNumber = txtRoomNumber.getText().trim();

        if (reservationCode.isEmpty() || entryDateStr.isEmpty() ||
                customerName.isEmpty() || roomNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LocalDate entryDate = LocalDate.parse(entryDateStr);
            RoomReservation newReservation = new RoomReservation(
                    reservationCode, entryDate, customerName, roomNumber);

            boolean added = mainWindow.getPersistenceRoomReservation().agregarReserva(newReservation);

            if (added) {
                JOptionPane.showMessageDialog(this,
                        "Reserva agregada exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                mainWindow.refreshTables();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al agregar reserva. Verifique que:\n- El código de reserva sea único\n- La habitación exista\n- La habitación esté disponible",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Formato de fecha inválido. Use YYYY-MM-DD",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}