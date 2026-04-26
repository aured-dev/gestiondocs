package com.unadgestiondocs.app.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name="documento")
public class Documento implements Serializable{
	
	private static final long serialVersionUID = 8200795925492358625L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="fecha", nullable=false)
	private Date fecha;
	@Column(name="numfolios", nullable= false)
	private int numfolios;
	// Mapping to the other table
    @OneToOne(cascade = CascadeType.MERGE)
	@JoinColumn(name = "tipo_documento_id", nullable = false)
    private TipoDocumento tipoDocumento;
	@ManyToOne
    private EstudiantePrograma estudiantePrograma;
    //@ManyToOne
    @ManyToOne(cascade = CascadeType.MERGE)
	@JoinColumn(name = "carpeta_id", nullable = false)
    private Carpeta carpeta;
    
    @Column(name = "ruta_archivo")
    private String rutaArchivo;
    
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public int getNumfolios() {
		return numfolios;
	}
	public void setNumfolios(int numfolios) {
		this.numfolios = numfolios;
	}
	public TipoDocumento getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(TipoDocumento tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public EstudiantePrograma getEstudiantePrograma() {
		return estudiantePrograma;
	}
	public void setEstudiantePrograma(EstudiantePrograma estudiantePrograma) {
		this.estudiantePrograma = estudiantePrograma;
	}
	public Carpeta getCarpeta() {
		return carpeta;
	}
	public void setCarpeta(Carpeta carpeta) {
		this.carpeta = carpeta;
	}
	public String getRutaArchivo() {
		return rutaArchivo;
	}
	public void setRutaArchivo(String rutaArchivo) {
		this.rutaArchivo = rutaArchivo;
	}
	
	
	
	
}
