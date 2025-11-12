package com.edu.uptc.handlinghotel.persistence;

import com.edu.uptc.handlinghotel.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

public class PersistenceHotelRoom extends FilePlain {
    private List<HotelRoom> listHotelRoom;
    private final String pathFiles;
    private final String nameFileJson;

    public PersistenceHotelRoom() {
        this.listHotelRoom = new ArrayList<>();
        this.pathFiles = "data/";
        this.nameFileJson = "HotelRoom.json";
    }

    /* Métodos CRUD */
    public boolean agregarHabitacion(HotelRoom habitacion) {
        loadFileJSON();
        boolean existe = listHotelRoom.stream()
                .anyMatch(hr -> hr.getRoomNumber().equals(habitacion.getRoomNumber()));

        if (!existe) {
            listHotelRoom.add(habitacion);
            dumpFileJSON();
            return true;
        }
        return false;
    }

    public List<HotelRoom> leerHabitaciones() {
        loadFileJSON();
        return new ArrayList<>(listHotelRoom);
    }

    public void actualizarEstadoHabitacion(String roomNumber, Status nuevoEstado) {
        loadFileJSON();
        listHotelRoom.stream().filter(hr -> hr.getRoomNumber().equals(roomNumber)).findFirst()
                .ifPresent(habitacion -> habitacion.setEstado(nuevoEstado));
        dumpFileJSON();
    }

    /* Persistencia JSON */
    public void loadFile() {
        loadFileJSON();
    }

    private void loadFileJSON() {
        this.listHotelRoom.clear();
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
                String roomNumber = this.escapeValue(tokens.nextToken().split(":")[1]);
                String type = this.escapeValue(tokens.nextToken().split(":")[1]);
                String estado = this.escapeValue(tokens.nextToken().split(":")[1]);
                String employeeName = this.escapeValue(tokens.nextToken().split(":")[1]);
                this.listHotelRoom.add(new HotelRoom(roomNumber, TypeofRoom.valueOf(type), Status.valueOf(estado), employeeName));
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
        int total = listHotelRoom.size();
        for (HotelRoom hotelRoom : this.listHotelRoom) {
            json = new StringBuilder();
            json.append("  {");
            json.append("  \"roomNumber\":\"").append(escape(hotelRoom.getRoomNumber())).append("\",");
            json.append("  \"type\":\"").append(escape(hotelRoom.getType().name())).append("\",");
            json.append("  \"estado\":\"").append(escape(hotelRoom.getEstado().name())).append("\",");
            json.append("  \"employeeName\":\"").append(escape(hotelRoom.getEmployeeName())).append("\"");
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