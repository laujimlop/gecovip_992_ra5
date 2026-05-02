package org.lapaloma.gecovip.ljl.vo;

import java.util.Date;

public class Ingreso {
	
	private int identificador;
	private String cantidad;
	private String observacion;
	private Date fechaIngreso;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private ProyectoInstitutoCurso proyInstCur;
	private Patrocinador patrocinador;
	
	// getters
	public int getIdentificador() {
		return identificador;
	}
	public String getCantidad() {
		return cantidad;
	}
	public String getObservacion() {
		return observacion;
	}
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public ProyectoInstitutoCurso getProyInstCur() {
		return proyInstCur;
	}
	public Patrocinador getPatrocinador() {
		return patrocinador;
	}
	
	// setters
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public void setProyInstCur(ProyectoInstitutoCurso proyInstCur) {
		this.proyInstCur = proyInstCur;
	}
	public void setPatrocinador(Patrocinador patrocinador) {
		this.patrocinador = patrocinador;
	}
	
}
