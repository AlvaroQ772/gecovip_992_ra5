package org.lapaloma.gecovip.arqv.vo;

import java.util.List;

/**
 *
 ** Concepto
 * 
 * @author Álvaro Raúl QUezada Valladares-IES Virgen De La Paloma
 * @Date27 abr 2026
 *
 *
 */

public class Concepto {
	private int identificador;
	String nombre;
	String descripcion;
	private List<Gasto> listaGastos;

	public List<Gasto> getListaGastos() {
		return listaGastos;
	}

	public void setListaGastos(List<Gasto> listaGastos) {
		this.listaGastos = listaGastos;
	}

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
}