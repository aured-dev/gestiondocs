package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.unadgestiondocs.app.entity.Programa;

public interface ProgramaService {
	public List<Programa> programas();
	public Iterable<Programa> findAll();
	public Page<Programa> findAll(Pageable pageable);
	public Optional<Programa> findById(Long id);
	public Programa save(Programa programa);
	public void deleteById(Long id);
}
