package com.unadgestiondocs.app.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "estudiante")
public class Estudiante implements Serializable {

	private static final long serialVersionUID = 8200795925492358625L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "identificacion", length = 10, nullable = false, unique = true)
	private String identificacion;
	@Column(name = "nombres", length = 80, nullable = false)
	private String nombres;
	@Column(name = "primapellido", length = 25, nullable = false)
	private String primApellido;
	@Column(name = "segapellido", length = 25)
	private String segApellido;
	@Column(name = "tipoidentificacion", length = 5, nullable = false)
	private String tipoIdentificacion;
	@Column(name = "estado", length = 20, nullable = false)
	private String estado;
	@Column(name = "genero", length = 1, nullable = false)
	private String genero;
	@Column(name = "email", length = 150, nullable = true)
	private String email;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getPrimApellido() {
		return primApellido;
	}

	public void setPrimApellido(String primApellido) {
		this.primApellido = primApellido;
	}

	public String getSegApellido() {
		return segApellido;
	}

	public void setSegApellido(String segApellido) {
		this.segApellido = segApellido;
	}

	public String getTipoIdentificacion() {
		return tipoIdentificacion;
	}

	public void setTipoIdentificacion(String tipoIdentificacion) {
		this.tipoIdentificacion = tipoIdentificacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
