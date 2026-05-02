package org.lapaloma.gecovip.ljl.vo;

import java.util.Date;

public class CursoAcademico {
	
	private String codigo;
	private Date fechaInicio;
	private Date fechaFin;
	private String nombre;
	
	// getters
	public String getCodigo() {
		return codigo;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public String getNombre() {
		return nombre;
	}
	
	// setters
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
}
