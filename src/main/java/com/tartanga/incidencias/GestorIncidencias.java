package com.tartanga.incidencias;

import java.util.ArrayList;
import java.util.List;

public class GestorIncidencias {

    private final List<Incidencia> incidencias = new ArrayList<>();

    public void registrarIncidencia(Incidencia incidencia) {
        if (incidencia == null) {
            throw new IllegalArgumentException("La incidencia no puede ser null");
        }
        incidencias.add(incidencia);
    }

    public List<Incidencia> listarIncidencias() {
        return new ArrayList<>(incidencias);
    }

    public boolean cambiarEstado(String id, String nuevoEstado) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID no puede estar vacío");
        }

        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío");
        }

        for (Incidencia incidencia : incidencias) {

            if (incidencia.getId().equals(id)) {

                incidencia.setEstado(nuevoEstado);
                return true;
            }
        }

        return false;
    }
}