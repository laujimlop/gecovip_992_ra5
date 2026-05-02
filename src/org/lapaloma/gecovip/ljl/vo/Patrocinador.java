package org.lapaloma.gecovip.ljl.vo;

public class Patrocinador {
	
	private int identificador;
	private String nombre;
	private byte []imgLogo;
	
	// getters
	public int getIdentificador() {
		return identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public byte[] getImgLogo() {
		return imgLogo;
	}
	
	// setters
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setImgLogo(byte[] imgLogo) {
		this.imgLogo = imgLogo;
	}
	
}
