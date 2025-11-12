package com.edu.uptc.handlinghotel.persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class FilePlain {

    public FilePlain() {
    }

    private String readFile(String rutaNombre) {
        StringBuilder contenido = new StringBuilder();
        try {
            FileReader fr = new FileReader(rutaNombre);
            BufferedReader br = new BufferedReader(fr);
            String linea;
            while ((linea = br.readLine()) != null) {
                contenido.append(linea)
                        .append("\n");
            }
            br.close();
            fr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return contenido.toString();
    }


    public void writeFile(String rutaNombre, String content) {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(rutaNombre))) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    protected List<String> reader(String rutaNombre){
        List<String> output = new ArrayList<>();
        StringTokenizer tokens = new StringTokenizer(
                this.readFile(rutaNombre),"\n");
        while (tokens.hasMoreElements()) {
            output.add(tokens.nextToken());
        }
        return output;
    }

    protected void writer(String rutaNombre, List<String> file){
        StringBuilder strContent = new StringBuilder();
        file.forEach(record -> strContent.append(record)
                .append("\n"));
        writeFile(rutaNombre, strContent.toString());
    }
}
