package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;
import com.unadgestiondocs.app.repository.ModuloRepository;
import com.unadgestiondocs.app.repository.TipoDocumentoRepository;

@Service
@Transactional
public class ModuloServiceImpl implements ModuloService{

	@Autowired 
	private ModuloRepository moduloRepository;
	
	
	public List<Modulo> modulos(){
		return moduloRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Modulo> findAll() {
		
		return this.moduloRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Modulo> findAll(Pageable pageable) {

		return this.moduloRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Modulo> findById(Long id) {
		
		return this.moduloRepository.findById(id);
	}

	@Override
	@Transactional
	public Modulo save(Modulo modulo) {

		return this.moduloRepository.save(modulo);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.moduloRepository.deleteById(id);
		
	}

}
