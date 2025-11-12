package com.edu.uptc.handlinghotel.gui;

import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingUtilities;

import com.edu.uptc.handlinghotel.persistence.PersistenceEmployee;

public class HandlingEventsLoginWindow implements ActionListener {

    public static final String VALIDATE_LOGIN = "VALIDATE_LOGIN";
    private PanelRightLoginWindow panelRightLoginWindow;
    private PersistenceEmployee persistenceEmployee;

    public HandlingEventsLoginWindow(PanelRightLoginWindow panelRightLoginWindow) {
        this.panelRightLoginWindow = panelRightLoginWindow;
        this.persistenceEmployee = new PersistenceEmployee();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case VALIDATE_LOGIN:
                String username = this.panelRightLoginWindow.getInputUserName().getText();
                String password = new String(this.panelRightLoginWindow.getInputPassword().getText());

                if (Boolean.TRUE.equals(this.persistenceEmployee.validarLogin(username, password))) {
                    Window ventana = SwingUtilities.getWindowAncestor(this.panelRightLoginWindow);
                    if (ventana != null) {
                        ventana.setVisible(false);
                        MainWindow mainWindow = this.panelRightLoginWindow.getMainWindow();
                        mainWindow.setLoggedInUser(username);
                        mainWindow.setVisible(true);

                        this.panelRightLoginWindow.getLblMessageError().setVisible(false);
                    }
                } else {
                    this.panelRightLoginWindow.getLblMessageError().setVisible(true);
                }
                break;
        }
    }
}