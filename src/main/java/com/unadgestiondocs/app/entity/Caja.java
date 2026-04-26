package com.unadgestiondocs.app.entity;

import java.io.Serializable;
import java.util.Date;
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
@Table(name="caja")
public class Caja implements Serializable{
	 /**
	 * 
	 */
	private static final long serialVersionUID = 8202840043196927616L;
	//c - caja
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="seccion", nullable = true, length=100)
	private String seccion;
	@Column(name="subseccion", nullable = true, length=100)
	private String subseccion;
	@Column(name="seriegrupodocumental", nullable = true, length=100)
	private String serieGrupoDocumental;
	@Column(name="carpoficinainicio", nullable = true)
	private int cOficinaInicio;
	@Column(name="carpoficinafin")
	private int cOficinaFin;
	@Column(name="carpconcecutivoinicio", nullable = true)
	private int cConsecutivoInicio;
	@Column(name="carpconsecutivofin", nullable=true)
	private int cConsecutivoFin;
	@Column(name="fechaincio", nullable = false)
	private Date fechaInicio;
	@Column(name="fechafin")
	private Date fechaFin;
	@Column(name="aniotransferencia")
	private int anioTransferencia;
	@Column(name="numcoficina")
	private int numCOficina;
	@Column(name="numcajaconsecutivo")
	private int numCajaConsecutivo;
	@JsonIgnore
	@OneToMany(cascade = CascadeType.MERGE, mappedBy = "caja")
	private List<Carpeta> carpeta;
	
	@ManyToOne(cascade = CascadeType.MERGE)
	@JoinColumn(name = "FK_BANDEJA", nullable = true)
	private Bandeja bandeja;

	@Column(name="estado")
	private String estado;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSeccion() {
		return seccion;
	}

	public void setSeccion(String seccion) {
		this.seccion = seccion;
	}

	public String getSubseccion() {
		return subseccion;
	}

	public void setSubseccion(String subseccion) {
		this.subseccion = subseccion;
	}

	public String getSerieGrupoDocumental() {
		return serieGrupoDocumental;
	}

	public void setSerieGrupoDocumental(String serieGrupoDocumental) {
		this.serieGrupoDocumental = serieGrupoDocumental;
	}

	public int getcOficinaInicio() {
		return cOficinaInicio;
	}

	public void setcOficinaInicio(int cOficinaInicio) {
		this.cOficinaInicio = cOficinaInicio;
	}

	public int getcOficinaFin() {
		return cOficinaFin;
	}

	public void setcOficinaFin(int cOficinaFin) {
		this.cOficinaFin = cOficinaFin;
	}

	public int getcConsecutivoInicio() {
		return cConsecutivoInicio;
	}

	public void setcConsecutivoInicio(int cConsecutivoInicio) {
		this.cConsecutivoInicio = cConsecutivoInicio;
	}

	public int getcConsecutivoFin() {
		return cConsecutivoFin;
	}

	public void setcConsecutivoFin(int cConsecutivoFin) {
		this.cConsecutivoFin = cConsecutivoFin;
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

	public int getAnioTransferencia() {
		return anioTransferencia;
	}

	public void setAnioTransferencia(int anioTransferencia) {
		this.anioTransferencia = anioTransferencia;
	}

	public int getNumCOficina() {
		return numCOficina;
	}

	public void setNumCOficina(int numCOficina) {
		this.numCOficina = numCOficina;
	}

	public int getNumCajaConsecutivo() {
		return numCajaConsecutivo;
	}

	public void setNumCajaConsecutivo(int numCajaConsecutivo) {
		this.numCajaConsecutivo = numCajaConsecutivo;
	}

	public List<Carpeta> getCarpeta() {
		return carpeta;
	}

	public void setCarpeta(List<Carpeta> carpeta) {
		this.carpeta = carpeta;
	}

	public Bandeja getBandeja() {
		return bandeja;
	}

	public void setBandeja(Bandeja bandeja) {
		this.bandeja = bandeja;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	

	 
	 

}
