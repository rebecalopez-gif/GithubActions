package com.tartanga.incidencias;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JsonManagerTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void guardaYCargaIncidenciasEnJson() {
        JsonManager jsonManager = new JsonManager();
        Path fichero = directorioTemporal.resolve("incidencias.json");
        List<Incidencia> originales = List.of(
                new Incidencia("1", "Teclado roto", "Abierta", "Alta"),
                new Incidencia("2", "Pantalla rota", "En curso", "Media"));

        jsonManager.guardarIncidencias(originales, fichero.toString());

        List<Incidencia> cargadas = jsonManager.cargarIncidencias(fichero.toString());

        assertEquals(2, cargadas.size());
        assertEquals("1", cargadas.get(0).getId());
        assertEquals("Teclado roto", cargadas.get(0).getDescripcion());
        assertEquals("Abierta", cargadas.get(0).getEstado());
        assertEquals("Alta", cargadas.get(0).getImportancia());
        assertEquals("2", cargadas.get(1).getId());
        assertEquals("Pantalla rota", cargadas.get(1).getDescripcion());
        assertEquals("En curso", cargadas.get(1).getEstado());
        assertEquals("Media", cargadas.get(1).getImportancia());
    }

    @Test
    void cargarDevuelveListaVaciaSiElFicheroNoExiste() {
        JsonManager jsonManager = new JsonManager();
        Path ficheroInexistente = directorioTemporal.resolve("no-existe.json");

        assertEquals(List.of(), jsonManager.cargarIncidencias(ficheroInexistente.toString()));
    }
}
