package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.unadgestiondocs.app.entity.Programa;
import com.unadgestiondocs.app.repository.ProgramaRepository;

@Service
@Transactional
public class ProgramaServiceImpl implements ProgramaService{

	@Autowired 
	private ProgramaRepository programaRepository;
	
	
	public List<Programa> programas(){
		return programaRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Programa> findAll() {
		
		return this.programaRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Programa> findAll(Pageable pageable) {

		return this.programaRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Programa> findById(Long id) {
		
		return this.programaRepository.findById(id);
	}

	@Override
	@Transactional
	public Programa save(Programa programa) {

		return this.programaRepository.save(programa);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.programaRepository.deleteById(id);
		
	}
}
