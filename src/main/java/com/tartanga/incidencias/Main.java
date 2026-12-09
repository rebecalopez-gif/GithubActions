package com.tartanga.incidencias;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        GestorIncidencias gestor = new GestorIncidencias();

        gestor.registrarIncidencia(
                new Incidencia(
                        "1",
                        "No funciona el teclado",
                        "Abierta",
                        "Alta"));

        gestor.registrarIncidencia(
                new Incidencia(
                        "2",
                        "Pantalla rota",
                        "Abierta",
                        "Media"));

        System.out.println("INCIDENCIAS CREADAS");

        for (Incidencia i : gestor.listarIncidencias()) {
            System.out.println(i);
        }

        JsonManager json = new JsonManager();

        json.guardarIncidencias(gestor.listarIncidencias(),"incidencias.json");

        List<Incidencia> cargadas =json.cargarIncidencias("incidencias.json");

        System.out.println("\nINCIDENCIAS CARGADAS");

        for (Incidencia i : cargadas) {
            System.out.println(i);
        }
    }
}