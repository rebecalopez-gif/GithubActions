package com.tartanga.incidencias;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class IncidenciaTest {

    @Test
    void constructorVacioInicializaLosCamposComoCadenasVacias() {
        Incidencia incidencia = new Incidencia();

        assertEquals("", incidencia.getId());
        assertEquals("", incidencia.getDescripcion());
        assertEquals("", incidencia.getEstado());
        assertEquals("", incidencia.getImportancia());
    }

    @Test
    void constructorCompletoYModificadoresGuardanLosValores() {
        Incidencia incidencia = new Incidencia("1", "Teclado roto", "Abierta", "Alta");

        assertEquals("1", incidencia.getId());
        assertEquals("Teclado roto", incidencia.getDescripcion());
        assertEquals("Abierta", incidencia.getEstado());
        assertEquals("Alta", incidencia.getImportancia());

        incidencia.setId("2");
        incidencia.setDescripcion("Pantalla rota");
        incidencia.setEstado("Cerrada");
        incidencia.setImportancia("Media");

        assertEquals("2", incidencia.getId());
        assertEquals("Pantalla rota", incidencia.getDescripcion());
        assertEquals("Cerrada", incidencia.getEstado());
        assertEquals("Media", incidencia.getImportancia());
    }

    @Test
    void constructorCopiaLosCamposDeLaIncidencia() {
        Incidencia original = new Incidencia("1", "Teclado roto", "Abierta", "Alta");

        Incidencia copia = new Incidencia(original);

        assertEquals(original.getId(), copia.getId());
        assertEquals(original.getDescripcion(), copia.getDescripcion());
        assertEquals(original.getEstado(), copia.getEstado());
        assertEquals(original.getImportancia(), copia.getImportancia());
    }
}
