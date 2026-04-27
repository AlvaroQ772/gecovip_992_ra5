package org.lapaloma.gecovip.arqv.vo;

/**
 *
 ** Proyecto
 * @author Álvaro Raúl QUezada Valladares-IES Virgen De La Paloma
 * @Date27 abr 2026
 *
 *
 */

public class Proyecto {
	private int identificador;
	private String nombre;
	private String descripcion;
	private String urlLogo;

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getUrlLogo() {
		return urlLogo;
	}

	public void setUrlLogo(String urlLogo) {
		this.urlLogo = urlLogo;
	}

}