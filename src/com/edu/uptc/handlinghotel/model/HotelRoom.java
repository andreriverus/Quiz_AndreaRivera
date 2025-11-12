package com.edu.uptc.handlinghotel.model;

public class HotelRoom {
    private String roomNumber;
    private TypeofRoom type;
    private Status estado;
    private String employeeName;

    public HotelRoom(String roomNumber, TypeofRoom type, String employeeName) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.estado = Status.AVAILABLE;
        this.employeeName = employeeName;
    }

    public HotelRoom(String roomNumber, TypeofRoom type, Status estado, String employeeName) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.estado = estado;
        this.employeeName = employeeName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public TypeofRoom getType() {
        return type;
    }

    public void setType(TypeofRoom type) {
        this.type = type;
    }

    public Status getEstado() {
        return estado;
    }

    public void setEstado(Status estado) {
        this.estado = estado;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    @Override
    public String toString() {
        return "HotelRoom{" +
                "roomNumber='" + roomNumber + '\'' +
                ", type=" + type +
                ", estado=" + estado +
                ", employeeName='" + employeeName + '\'' +
                '}';
    }
}
