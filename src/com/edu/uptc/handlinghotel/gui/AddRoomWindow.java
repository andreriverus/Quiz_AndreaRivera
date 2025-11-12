package com.edu.uptc.handlinghotel.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import com.edu.uptc.handlinghotel.model.HotelRoom;
import com.edu.uptc.handlinghotel.model.TypeofRoom;

public class AddRoomWindow extends JFrame {

    private JTextField txtRoomNumber;
    private JComboBox<TypeofRoom> cbRoomType;
    private JLabel lblEmployeeName;
    private JButton btnAdd;
    private JButton btnCancel;

    private MainWindow mainWindow;

    public AddRoomWindow(MainWindow mainWindow, String employeeName) {
        this.mainWindow = mainWindow;
        setTitle("Agregar Nueva Habitación");
        setSize(400, 300);
        setLocationRelativeTo(mainWindow);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents(employeeName);
        setupLayout();
        setupListeners();
    }

    private void initComponents(String employeeName) {
        txtRoomNumber = new JTextField();
        cbRoomType = new JComboBox<>(TypeofRoom.values());
        lblEmployeeName = new JLabel(employeeName != null ? employeeName : "No especificado");
        lblEmployeeName.setForeground(Color.BLUE);

       btnAdd = new JButton("Agregar");
        btnCancel = new JButton("Cancelar");
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Número de Habitación:"));
        formPanel.add(txtRoomNumber);

        formPanel.add(new JLabel("Tipo de Habitación:"));
        formPanel.add(cbRoomType);

        formPanel.add(new JLabel("Empleado a Cargo:"));
        formPanel.add(lblEmployeeName);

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
                addRoom();
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    public void setEmployeeName(String employeeName) {
        if (lblEmployeeName != null) {
            lblEmployeeName.setText(employeeName);
        }
    }

    private void addRoom() {
        String roomNumber = txtRoomNumber.getText().trim();
        TypeofRoom roomType = (TypeofRoom) cbRoomType.getSelectedItem();
        String employeeName = lblEmployeeName.getText();

        if (roomNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El número de habitación es obligatorio",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        HotelRoom newRoom = new HotelRoom(roomNumber, roomType, employeeName);
        boolean added = mainWindow.getPersistenceHotelRoom().agregarHabitacion(newRoom);

        if (added) {
            JOptionPane.showMessageDialog(this,
                    "Habitación agregada exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            mainWindow.refreshTables();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "La habitación ya existe",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}