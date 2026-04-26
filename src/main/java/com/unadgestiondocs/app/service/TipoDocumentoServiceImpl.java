package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.TipoDocumento;
import com.unadgestiondocs.app.repository.TipoDocumentoRepository;

@Service
@Transactional
public class TipoDocumentoServiceImpl implements TipoDocumentoService{

	@Autowired 
	private TipoDocumentoRepository tipoDocumentoRepository;
	
	
	public List<TipoDocumento> tiposDocumentos() {
	    return tipoDocumentoRepository.ordenarPorPrioridadNulosUltimos();
	}
	
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<TipoDocumento> findAll() {
		
		return this.tipoDocumentoRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<TipoDocumento> findAll(Pageable pageable) {

		return this.tipoDocumentoRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<TipoDocumento> findById(Long id) {
		
		return this.tipoDocumentoRepository.findById(id);
	}

	@Override
	@Transactional
	public TipoDocumento save(TipoDocumento tipoDocumento) {

		return this.tipoDocumentoRepository.save(tipoDocumento);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.tipoDocumentoRepository.deleteById(id);
		
	}

}
