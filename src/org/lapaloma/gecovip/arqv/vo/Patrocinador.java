package org.lapaloma.gecovip.arqv.vo;

/**
 *
 ** Patrocinador
 * 
 * @author Álvaro Raúl QUezada Valladares-IES Virgen De La Paloma
 * @Date27 abr 2026
 *
 *
 */

public class Patrocinador {

	private int identificador;
	private String nombre;
	private byte[] imgLogo;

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

	public byte[] getImgLogo() {
		return imgLogo;
	}

	public void setImgLogo(byte[] imgLogo) {
		this.imgLogo = imgLogo;
	}

}
