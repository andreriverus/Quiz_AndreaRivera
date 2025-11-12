package com.edu.uptc.handlinghotel.model;

import java.time.LocalDate;

public class RoomReservation {
    private String reservationCode;
    private LocalDate entryDate;
    private LocalDate departure_Date;
    private String customerName;
    private String roomNumber;
    private Boolean active;

    public RoomReservation(String reservationCode, LocalDate entryDate, String customerName, String roomNumber) {
        this.reservationCode = reservationCode;
        this.entryDate = entryDate;
        this.departure_Date = null;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.active = true;
    }

    public RoomReservation(String reservationCode, LocalDate entryDate, LocalDate departure_Date, String customerName, String roomNumber, Boolean active) {
        this.reservationCode = reservationCode;
        this.entryDate = entryDate;
        this.departure_Date = departure_Date;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.active = active ;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getReservationCode() {
        return reservationCode;
    }

    public void setReservationCode(String reservationCode) {
        this.reservationCode = reservationCode;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public LocalDate getDeparture_Date() {
        return departure_Date;
    }

    public void setDeparture_Date(LocalDate departure_Date) {
        this.departure_Date = departure_Date;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public String toString() {
        return "RoomReservation{" +
                "reservationCode='" + reservationCode + '\'' +
                ", entryDate=" + entryDate +
                ", departure_Date=" + departure_Date +
                ", customerName='" + customerName + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                '}';
    }
}
