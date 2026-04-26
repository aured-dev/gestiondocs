package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.unadgestiondocs.app.entity.Caja;


public interface CajaService {
	public List<Caja> cajas();
	public Iterable<Caja> findAll();
	public Page<Caja> findAll(Pageable pageable);
	public Optional<Caja> findById(Long id);
	public Caja save(Caja caja);
	public void deleteById(Long id);
	public String consecutivoCaja();
	public String numeroCarpetas(int consecutivoCaja);
	public List<Caja> cajasAbiertas();
	
}

