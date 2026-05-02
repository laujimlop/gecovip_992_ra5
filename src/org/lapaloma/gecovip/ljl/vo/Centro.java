package org.lapaloma.gecovip.ljl.vo;

public class Centro {
	
	private int identificador;
	private String nombre;
	private String titularidad;
	private String titular;
	private String codigoCentro;
	private String areaTerritorial;
	private String direccion;
	private String telefono;
	private String fax;
	private String correoElectronico;
	
	
	// getters
	public int getIdentificador() {
		return identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public String getTitularidad() {
		return titularidad;
	}
	public String getTitular() {
		return titular;
	}
	public String getCodigoCentro() {
		return codigoCentro;
	}
	public String getAreaTerritorial() {
		return areaTerritorial;
	}
	public String getDireccion() {
		return direccion;
	}
	public String getTelefono() {
		return telefono;
	}
	public String getFax() {
		return fax;
	}
	public String getCorreoElectronico() {
		return correoElectronico;
	}
	
	// setters
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setTitularidad(String titularidad) {
		this.titularidad = titularidad;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public void setCodigoCentro(String codigoCentro) {
		this.codigoCentro = codigoCentro;
	}
	public void setAreaTerritorial(String areaTerritorial) {
		this.areaTerritorial = areaTerritorial;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public void setFax(String fax) {
		this.fax = fax;
	}
	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}
}
