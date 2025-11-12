package com.edu.uptc.handlinghotel.persistence;

import com.edu.uptc.handlinghotel.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class PersistenceEmployee extends FilePlain{
    private List<Employee> lisEmployees;
    private final String pathFiles;
    private final String nameFile;

    public PersistenceEmployee() {
        this.lisEmployees = new ArrayList<>();
        this.pathFiles = "data/";
        this.nameFile = "Employee.txt";
    }

    public boolean validarLogin(String username, String password) {
        loadFilePlain(this.nameFile);
        return lisEmployees.stream()
                .anyMatch(employee -> employee.getUsername().equals(username) &&
                        employee.getPassword().equals(password));
    }

    private void loadFilePlain(String nameFile) {
        this.lisEmployees.clear();
        List<String> contentInLine = this.reader(
                this.pathFiles.concat(nameFile));
        contentInLine.forEach(row -> {
            StringTokenizer tokens = new StringTokenizer(
                    row, ";");
            while (tokens.hasMoreElements()) {
                String username = tokens.nextToken();
                String password = tokens.nextToken();
                this.lisEmployees.add(
                        new Employee(username, password));
            }
        });
    }
}
