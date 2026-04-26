package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page; 

import com.unadgestiondocs.app.entity.TipoDocumento;

public interface TipoDocumentoService {
	public List<TipoDocumento> tiposDocumentos();
	public Iterable<TipoDocumento> findAll();
	public Page<TipoDocumento> findAll(Pageable pageable);
	public Optional<TipoDocumento> findById(Long id);
	public TipoDocumento save(TipoDocumento tipoDocumento);
	public void deleteById(Long id);
	
}

