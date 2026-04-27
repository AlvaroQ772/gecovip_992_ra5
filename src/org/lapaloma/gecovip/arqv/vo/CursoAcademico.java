package org.lapaloma.gecovip.arqv.vo;

/**
*
*CursoAcademico
*@author Álvaro Raúl QUezada Valladares-IES Virgen De La Paloma
*@Date27 abr 2026
*
*
*/

import java.util.Date; 

public class CursoAcademico {
    private String codigo;
    private Date fechaInicio;
    private Date fechaFin;
    private String nombre;
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
    
}