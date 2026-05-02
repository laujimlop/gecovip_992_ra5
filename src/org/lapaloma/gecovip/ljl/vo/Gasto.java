package org.lapaloma.gecovip.ljl.vo;

import java.util.Date;

public class Gasto {
	
	private int identificador;
	private String cantidad;
	private String observacion;
	private Date fechaGasto;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private ProyectoInstitutoCurso proyInstCur;
	private Concepto concepto;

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
	public Date getFechaGasto() {
		return fechaGasto;
	}
	public Date getFechaCReacion() {
		return fechaCreacion;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public ProyectoInstitutoCurso getProyInstCur() {
		return proyInstCur;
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
	public void setFechaGasto(Date fechaGasto) {
		this.fechaGasto = fechaGasto;
	}
	public void setFechaCReacion(Date fechaCReacion) {
		this.fechaCreacion = fechaCReacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public void setProyInstCur(ProyectoInstitutoCurso proyInstCur) {
		this.proyInstCur = proyInstCur;
	}
	
	
}
