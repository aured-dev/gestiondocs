package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;

public interface BandejaService {
	public List<Bandeja> bandejas();
	public List<Bandeja> bandejasPorModulo(int idModulo);
	public Iterable<Bandeja> findAll();
	public Page<Bandeja> findAll(Pageable pageable);
	public Optional<Bandeja> findById(Long id);
	public Bandeja save(Bandeja bandeja);
	public void deleteById(Long id);
	
}

