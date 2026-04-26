package com.unadgestiondocs.app.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;
import javax.persistence.Id;

/**
 * @author ROED26
 *
 */
@Entity
@Table (name="programa")
public class Programa implements Serializable {

	
	private static final long serialVersionUID = -7042126083583326820L;
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	@Column(name="codigo", length= 25, unique=true, nullable=false)
	private String codigo;
	@Column(name="nombre", length = 150, nullable=false)
	private String nombre;
	@Column(name="estado", length = 1, nullable=false)
	private String estado;
	@Column(name="tipo_programa", length = 5, nullable=false)
	private String tipoPrograma;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getTipoPrograma() {
		return tipoPrograma;
	}
	public void setTipoPrograma(String tipoPrograma) {
		this.tipoPrograma = tipoPrograma;
	}

	
}
