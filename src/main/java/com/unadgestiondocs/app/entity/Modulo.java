package com.unadgestiondocs.app.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "modulo")
public class Modulo implements Serializable {

	private static final long serialVersionUID = -8566649390918765530L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "nombre", nullable = false)
	private String nombre;
	@JsonIgnore
	@OneToMany(cascade = CascadeType.MERGE, mappedBy = "modulo")
	private List<Bandeja> bandejas;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Bandeja> getBandejas() {
		return bandejas;
	}

	public void setBandejas(List<Bandeja> bandejas) {
		this.bandejas = bandejas;
	}

}
