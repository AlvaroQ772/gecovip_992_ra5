package org.lapaloma.gecovip.arqv.vo;

import java.util.Date;

/**
 *
 ** Gasto
 * 
 * @author Álvaro Raúl QUezada Valladares-IES Virgen De La Paloma
 * @Date27 abr 2026
 *
 *
 */

public class Gasto {

	private int identificador;
	private String cantidad;
	private String observacion;
	private Date fechaGasto;
	private Date fechaCreacion;
	private Date fechaModificacion;

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public String getCantidad() {
		return cantidad;
	}

	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Date getFechaGasto() {
		return fechaGasto;
	}

	public void setFechaGasto(Date fechaGasto) {
		this.fechaGasto = fechaGasto;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

}
