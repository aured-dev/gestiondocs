package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import com.unadgestiondocs.app.entity.Carpeta;
import com.unadgestiondocs.app.entity.Documento;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;



public interface CarpetaService {
	public List<Carpeta> carpetas();
	public List<Carpeta> carpetasPorCaja(Long idCaja);
	public Carpeta consultarCarpetaEstudianteDoc(Long idDoc);
	public Iterable<Carpeta> findAll();
	public Page<Carpeta> findAll(Pageable pageable);
	public Optional<Carpeta> findById(Long id);
	public Carpeta save(Carpeta carpeta);
	public void deleteById(Long id);
	
}

