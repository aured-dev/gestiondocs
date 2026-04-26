package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import com.unadgestiondocs.app.entity.Documento;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;



public interface DocumentoService {
	public List<Documento> documentos();
	public List<Documento> documentosEstudiante(Integer id);
	public Iterable<Documento> findAll();
	public Page<Documento> findAll(Pageable pageable);
	public Optional<Documento> findById(Long id);
	public Documento save(Documento documento);
	public void deleteById(Long id);
	
}

