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

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "carpeta")
public class Carpeta implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3334236728425641621L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "codseriedoc", nullable = false, length = 150)
	private String codSerieDoc;
	@Column(name = "serieosubserie", nullable = false, length = 150)
	private String serieOSubSerieDoc;
	@Column(name = "unidadadmincentro", nullable = false, length = 100)
	private String unidadAdminCentro;
	@Column(name = "consecutivocaja")
	private int consecutivoCaja;
	@Column(name = "consecutivocarpeta")
	private int consecutivoCarpeta;
	@Column(name = "numfolios")
	private int numFolios;
	@Column(name = "fechadesde")
	private Date fechaDesde;
	@Column(name = "fechahasta")
	private Date fechaHasta;
	@Column(name = "calsificacioninfo", nullable = false)
	private String clasificacionInfo;
	@ManyToOne(cascade = CascadeType.MERGE)
	// @ManyToOne (cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	@JoinColumn(name = "fk_caja", nullable = false)
	private Caja caja;
	@OneToMany(mappedBy = "carpeta")
	@JsonBackReference
	private List<Documento> documentos;

	public Long getId() {
		return id;
	}

	@JsonIgnore
	public List<Documento> getDocumento() {
		return documentos;
	}

	public void setDocumento(List<Documento> documentos) {
		this.documentos = documentos;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodSerieDoc() {
		return codSerieDoc;
	}

	public void setCodSerieDoc(String codSerieDoc) {
		this.codSerieDoc = codSerieDoc;
	}

	public String getSerieOSubSerieDoc() {
		return serieOSubSerieDoc;
	}

	public void setSerieOSubSerieDoc(String serieOSubSerieDoc) {
		this.serieOSubSerieDoc = serieOSubSerieDoc;
	}

	public String getUnidadAdminCentro() {
		return unidadAdminCentro;
	}

	public void setUnidadAdminCentro(String unidadAdminCentro) {
		this.unidadAdminCentro = unidadAdminCentro;
	}

	public int getConsecutivoCaja() {
		return consecutivoCaja;
	}

	public void setConsecutivoCaja(int consecutivoCaja) {
		this.consecutivoCaja = consecutivoCaja;
	}

	public int getConsecutivoCarpeta() {
		return consecutivoCarpeta;
	}

	public void setConsecutivoCarpeta(int consecutivoCarpeta) {
		this.consecutivoCarpeta = consecutivoCarpeta;
	}

	public int getNumFolios() {
		return numFolios;
	}

	public void setNumFolios(int numFolios) {
		this.numFolios = numFolios;
	}

	public Date getFechaDesde() {
		return fechaDesde;
	}

	public void setFechaDesde(Date fechaDesde) {
		this.fechaDesde = fechaDesde;
	}

	public Date getFechaHasta() {
		return fechaHasta;
	}

	public void setFechaHasta(Date fechaHasta) {
		this.fechaHasta = fechaHasta;
	}

	public String getClasificacionInfo() {
		return clasificacionInfo;
	}

	public void setClasificacionInfo(String clasificacionInfo) {
		this.clasificacionInfo = clasificacionInfo;
	}

	public Caja getCaja() {
		return caja;
	}

	public void setCaja(Caja caja) {
		this.caja = caja;
	}

}
