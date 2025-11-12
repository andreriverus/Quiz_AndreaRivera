package com.edu.uptc.handlinghotel.gui;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class PanelMiddleMainWindow extends JPanel {
    private DefaultTableModel dtm;
    private JTable table;
    private JScrollPane scrollPane;
    private MainWindow mainWindow;
    private ListSelectionListener selectionListener;

    public PanelMiddleMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new GridLayout(1, 1));
        setBorder(new EmptyBorder(40, 10, 10, 10));
        setBackground(Color.WHITE);

        createSelectionListener();
        this.buildComponents();
        this.addComponents();
    }

    private void createSelectionListener() {
        this.selectionListener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                    int fila = table.getSelectedRow();
                    String selectedValue = table.getValueAt(fila, 0).toString();

                    if (mainWindow.isShowingRooms()) {
                        HandlingEventsMainWindow.setSelectedRoom(selectedValue);
                        System.out.println("Habitación seleccionada: " + selectedValue);
                    } else {
                        HandlingEventsMainWindow.setSelectedReservation(selectedValue);
                        System.out.println("Reserva seleccionada: " + selectedValue);
                    }
                }
            }
        };
    }

    private void buildComponents() {
        String[] titles = {"Número", "Tipo", "Estado", "Empleado a Cargo"};
        dtm = new DefaultTableModel(titles, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(dtm);
        table.setBackground(Color.WHITE);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);

        this.table.getSelectionModel().addListSelectionListener(this.selectionListener);

        scrollPane = new JScrollPane(table);
    }

    public void setDefaultTableModel(String[] titles) {
        if (this.table != null && this.selectionListener != null) {
            this.table.getSelectionModel().removeListSelectionListener(this.selectionListener);
        }

        dtm = new DefaultTableModel(titles, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.table.setModel(dtm);

        this.table.getSelectionModel().addListSelectionListener(this.selectionListener);

        dtm.setRowCount(0);
    }

    private void addComponents() {
        this.add(scrollPane);
    }

    public void addRow(Object[] row) {
        if (dtm != null) {
            dtm.addRow(row);
        }
    }

    public void clearTable() {
        if (dtm != null) {
            dtm.setRowCount(0);
        }
    }

    public int getSelectedRow() {
        return table.getSelectedRow();
    }

    public String getValueAt(int row, int column) {
        if (table != null && table.getValueAt(row, column) != null) {
            return table.getValueAt(row, column).toString();
        }
        return "";
    }

    public String getSelectedReservationCode() {
        int selectedRow = getSelectedRow();
        if (selectedRow != -1 && !mainWindow.isShowingRooms()) {
            return getValueAt(selectedRow, 0);
        }
        return HandlingEventsMainWindow.getSelectedReservation();
    }

    public void refreshTable() {
        if (table != null) {
            table.revalidate();
            table.repaint();
        }
    }

    public DefaultTableModel getDtm() {
        return dtm;
    }

    public void setDtm(DefaultTableModel dtm) {
        this.dtm = dtm;
        if (table != null) {
            table.setModel(dtm);
        }
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }
}