package org.lapaloma.gecovip.ljl.vo;

public class Concepto {
	
	private int identificador;
	protected String nombre;
	protected String descripcion;
	
	// getters
	public int getIdentificador() {
		return identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	
	// setters
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
