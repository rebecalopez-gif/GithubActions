package com.tartanga.incidencias;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class GestorIndicenciasTest {

    @Test
    void registraIncidenciasYDevuelveUnaCopiaDeLaLista() {
        GestorIncidencias gestor = new GestorIncidencias();
        Incidencia incidencia = new Incidencia("1", "Teclado roto", "Abierta", "Alta");

        gestor.registrarIncidencia(incidencia);
        List<Incidencia> incidencias = gestor.listarIncidencias();

        assertEquals(1, incidencias.size());
        assertSame(incidencia, incidencias.get(0));

        incidencias.clear();
        assertEquals(1, gestor.listarIncidencias().size());
    }

    @Test
    void cambiaEstadoCuandoEncuentraElIdentificador() {
        GestorIncidencias gestor = new GestorIncidencias();
        Incidencia incidencia = new Incidencia("1", "Teclado roto", "Abierta", "Alta");
        gestor.registrarIncidencia(incidencia);

        assertTrue(gestor.cambiarEstado("1", "Cerrada"));
        assertEquals("Cerrada", incidencia.getEstado());
    }

    @Test
    void devuelveFalseCuandoNoEncuentraElIdentificador() {
        GestorIncidencias gestor = new GestorIncidencias();

        assertFalse(gestor.cambiarEstado("inexistente", "Cerrada"));
    }

    @Test
    void rechazaRegistrarUnaIncidenciaNula() {
        GestorIncidencias gestor = new GestorIncidencias();

        assertThrows(IllegalArgumentException.class, () -> gestor.registrarIncidencia(null));
    }

    @Test
    void rechazaIdentificadoresNulosOVaciosAlCambiarEstado() {
        GestorIncidencias gestor = new GestorIncidencias();

        assertThrows(IllegalArgumentException.class, () -> gestor.cambiarEstado(null, "Cerrada"));
        assertThrows(IllegalArgumentException.class, () -> gestor.cambiarEstado(" ", "Cerrada"));
    }

    @Test
    void rechazaEstadosNulosOVaciosAlCambiarEstado() {
        GestorIncidencias gestor = new GestorIncidencias();

        assertThrows(IllegalArgumentException.class, () -> gestor.cambiarEstado("1", null));
        assertThrows(IllegalArgumentException.class, () -> gestor.cambiarEstado("1", " "));
    }
}
