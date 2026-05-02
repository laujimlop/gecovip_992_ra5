package org.lapaloma.gecovip.ljl.vo;

public class Proyecto {
	
	private int identificador;
	public String nombre;
	protected String description;
	String urlLogo;
	private Centro centro;
	
	
	
	// getters
	public int getIdentificador() {
		return identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public String getDescription() {
		return description;
	}
	public String getUrlLogo() {
		return urlLogo;
	}
	public Centro getCentro() {
		return centro;
	}
	
	// setters
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setUrlLogo(String urlLogo) {
		this.urlLogo = urlLogo;
	}
	public void setCentro(Centro centro) {
		this.centro = centro;
	}
	
	
}
