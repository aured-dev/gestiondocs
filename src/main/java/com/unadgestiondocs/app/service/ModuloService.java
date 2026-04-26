package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;

public interface ModuloService {
	public List<Modulo> modulos();
	public Iterable<Modulo> findAll();
	public Page<Modulo> findAll(Pageable pageable);
	public Optional<Modulo> findById(Long id);
	public Modulo save(Modulo modulo);
	public void deleteById(Long id);
	
}

