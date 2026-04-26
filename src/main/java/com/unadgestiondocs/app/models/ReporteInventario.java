package com.unadgestiondocs.app.models;

import java.io.Serializable;

import com.unadgestiondocs.app.entity.Carpeta;
import com.unadgestiondocs.app.entity.Documento;
import com.unadgestiondocs.app.entity.Estudiante;

public class ReporteInventario implements Serializable{
	
	private Estudiante estudiante;
	
	public Estudiante getEstudiante() {
		return estudiante;
	}
	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}
	
	

}
