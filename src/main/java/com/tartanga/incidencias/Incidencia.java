package com.tartanga.incidencias;

import java.util.Objects;

public class Incidencia {
	private String id;
	private String descripcion;
	private String estado;
	private String importancia;

	public Incidencia() {
		id = "";
		descripcion = "";
		estado = "";
		importancia = "";
	}

	public Incidencia(Incidencia i) {
		this.id = i.id;
		this.descripcion = i.descripcion;
		this.estado = i.estado;
		this.importancia = i.importancia;
	}

	public Incidencia(String i, String d, String e, String im) {
		this.id = i;
		this.descripcion = d;
		this.estado = e;
		this.importancia = im;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getImportancia() {
		return importancia;
	}

	public void setImportancia(String importancia) {
		this.importancia = importancia;
	}

	@Override
	public String toString() {
		return ("ID: " + id + ", descripción: " + descripcion + ", estado: " + estado + ", importancia: "
				+ importancia);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, descripcion, estado, importancia);
	}
}
