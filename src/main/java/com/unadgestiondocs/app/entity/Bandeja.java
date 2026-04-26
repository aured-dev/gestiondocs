package com.unadgestiondocs.app.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="bandeja")
public class Bandeja implements Serializable{
	
	private static final long serialVersionUID = 1387258374072095425L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="nombre", nullable=false)
	private String nombre;
	@JsonIgnore
	@OneToMany(cascade = CascadeType.MERGE, mappedBy = "bandeja")
	private List<Caja> cajas;
	
	public Modulo getModulo() {
		return modulo;
	}
	public void setModulo(Modulo modulo) {
		this.modulo = modulo;
	}
	@ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	@JoinColumn(name = "FK_MODULO", nullable = false)
	private Modulo modulo;
	
	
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
	public List<Caja> getCajas() {
		return cajas;
	}
	public void setCajas(List<Caja> cajas) {
		this.cajas = cajas;
	}
	
	
	
	
}
