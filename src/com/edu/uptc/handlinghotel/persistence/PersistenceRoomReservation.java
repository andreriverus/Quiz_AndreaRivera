package com.edu.uptc.handlinghotel.persistence;

import com.edu.uptc.handlinghotel.model.HotelRoom;
import com.edu.uptc.handlinghotel.model.RoomReservation;
import com.edu.uptc.handlinghotel.model.Status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

public class PersistenceRoomReservation extends FilePlain{
    private List<RoomReservation> listRoomReservation;
    private final String pathFiles;
    private final String nameFileJson;
    private PersistenceHotelRoom persistenceHotelRoom;

    public PersistenceRoomReservation(PersistenceHotelRoom persistenceHotelRoom) {
        this.listRoomReservation = new ArrayList<>();
        this.pathFiles = "data/";
        this.nameFileJson = "RoomReservation.json";
        this.persistenceHotelRoom = persistenceHotelRoom;
    }

    /* Métodos CRUD */
    public boolean agregarReserva(RoomReservation reserva) {
        loadFileJSON();
        boolean existeReserva = listRoomReservation.stream()
                .anyMatch(rr -> rr.getReservationCode().equals(reserva.getReservationCode()));

        List<HotelRoom> habitaciones = persistenceHotelRoom.leerHabitaciones();
        HotelRoom habitacion = habitaciones.stream()
                .filter(hr -> hr.getRoomNumber().equals(reserva.getRoomNumber()))
                .findFirst()
                .orElse(null);

        if (!existeReserva && habitacion != null) {
            listRoomReservation.add(reserva);
            persistenceHotelRoom.actualizarEstadoHabitacion(reserva.getRoomNumber(), Status.BUSY);
            dumpFileJSON();
            return true;
        }
        return false;
    }

    public List<RoomReservation> leerReservas() {
        loadFileJSON();
        return new ArrayList<>(listRoomReservation); // Devuelve TODAS, sin filtrar
    }

    public boolean finalizarReserva(String codigoReserva, LocalDate fechaSalida) {
        loadFileJSON();
        RoomReservation reserva = listRoomReservation.stream()
                .filter(rr -> rr.getReservationCode().equals(codigoReserva)).findFirst().orElse(null);

        if (reserva != null && reserva.getDeparture_Date() == null) {
            reserva.setDeparture_Date(fechaSalida);
            persistenceHotelRoom.actualizarEstadoHabitacion(reserva.getRoomNumber(), Status.AVAILABLE);
            dumpFileJSON();
            return true;
        }
        return false;
    }

    public boolean eliminarReserva(String codigoReserva) {
        loadFileJSON();
        RoomReservation reserva = listRoomReservation.stream()
                .filter(rr -> rr.getReservationCode().equals(codigoReserva) && rr.getActive())
                .findFirst()
                .orElse(null);

        if (reserva != null) {
            reserva.setActive(false);
            dumpFileJSON();
            return true;
        }
        return false;
    }

    /* Persistencia JSON */
    public void loadFile() {
        loadFileJSON();
    }

    private void loadFileJSON() {
        this.listRoomReservation.clear();
        List<String> contentInLine = this.reader(
                        this.pathFiles.concat(this.nameFileJson))
                .stream().filter(line -> !line.equals("[") && !line.equals("]") &&
                        !line.equals("\n") &&
                        !line.trim().isEmpty() && !line.trim().isBlank())
                .collect(Collectors.toList());
        for (String line : contentInLine) {
            line = line.replace("{", "").replace("},", "").replace("}", "");
            StringTokenizer tokens = new StringTokenizer(line, ",");
            while (tokens.hasMoreElements()) {
                String reservationCode = this.escapeValue(tokens.nextToken().split(":")[1]);
                String entryDate = this.escapeValue(tokens.nextToken().split(":")[1]);
                String departure_Date = this.escapeValue(tokens.nextToken().split(":")[1]);
                String customerName = this.escapeValue(tokens.nextToken().split(":")[1]);
                String roomNumber = this.escapeValue(tokens.nextToken().split(":")[1]);
                String active = this.escapeValue(tokens.nextToken().split(":")[1]);

                LocalDate entryDateParsed = null;
                LocalDate departureDateParsed = null;

                try {
                    if (entryDate != null && !entryDate.isEmpty()) {
                        entryDateParsed = LocalDate.parse(entryDate);
                    }
                } catch (Exception ignored) {
                    entryDateParsed = null;
                }
                try {
                    if (departure_Date != null && !departure_Date.isEmpty()) {
                        departureDateParsed = LocalDate.parse(departure_Date);
                    }
                } catch (Exception ignored) {
                    departureDateParsed = null;
                }

                this.listRoomReservation.add(new RoomReservation(reservationCode, entryDateParsed, departureDateParsed, customerName, roomNumber, Boolean.parseBoolean(active)));
            }
        }
    }
    private String escapeValue(String value) {
        return value.replace("\"", "").trim();
    }

    private void dumpFileJSON() {
        dumpFileJSON(this.pathFiles.concat(this.nameFileJson));
    }

    private void dumpFileJSON(String fullPath) {
        StringBuilder json = null;
        List<String> content = new ArrayList<String>();
        content.add("[");
        int contador = 0;
        int total = listRoomReservation.size();
        for (RoomReservation roomReservation : this.listRoomReservation) {
            json = new StringBuilder();
            json.append("  {");
            json.append("  \"reservationCode\":\"").append(escape(roomReservation.getReservationCode())).append("\",");

            String entryStr = roomReservation.getEntryDate() != null ? roomReservation.getEntryDate().toString() : "";
            String departureStr = roomReservation.getDeparture_Date() != null ? roomReservation.getDeparture_Date().toString() : "";

            json.append("  \"entryDate\":\"").append(escape(entryStr)).append("\",");
            json.append("  \"departure_Date\":\"").append(escape(departureStr)).append("\",");
            json.append("  \"customerName\":\"").append(escape(roomReservation.getCustomerName())).append("\",");
            json.append("  \"roomNumber\":\"").append(escape(roomReservation.getRoomNumber())).append("\",");
            json.append("\"active\":").append(roomReservation.getActive());
            json.append("  }");

            contador++;
            if (contador < total) {
                json.append(",");
            }
            content.add(json.toString());
        }
        content.add("]");
        this.writer(fullPath, content);
    }

    /** Escapa comillas dobles y backslashes para que el JSON no se rompa */
    private String escape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}