package com.tartanga.incidencias;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonManager {

    private final ObjectMapper mapper;

    public JsonManager() {
        mapper = new ObjectMapper();
    }

    public void guardarIncidencias(List<Incidencia> incidencias, String nombreFichero) {

        try {
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(nombreFichero), incidencias);

            System.out.println("Incidencias guardadas correctamente");

        } catch (IOException e) {
            System.out.println("Error al guardar incidencias");
            e.printStackTrace();
        }
    }

    public List<Incidencia> cargarIncidencias(String nombreFichero) {

        try {
            return mapper.readValue(
                    new File(nombreFichero),
                    new TypeReference<List<Incidencia>>() {
                    });

        } catch (IOException e) {
            System.out.println("Error al cargar incidencias");
            return new ArrayList<>();
        }
    }
}