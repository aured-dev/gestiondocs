package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Carpeta;
import com.unadgestiondocs.app.repository.CarpetaRepository;

@Service
@Transactional
public class CarpetaServiceImpl implements CarpetaService{

	@Autowired 
	private CarpetaRepository carpetaRepository;
	
	
	public List<Carpeta> carpetas(){
		return carpetaRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Carpeta> findAll() {
		
		return this.carpetaRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Carpeta> findAll(Pageable pageable) {

		return this.carpetaRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Carpeta> findById(Long id) {
		
		return this.carpetaRepository.findById(id);
	}

	@Override
	@Transactional
	public Carpeta save(Carpeta carpeta) {

		return this.carpetaRepository.save(carpeta);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.carpetaRepository.deleteById(id);
		
	}
	@Override
	@Transactional	
	public Carpeta consultarCarpetaEstudianteDoc(Long idDoc){
		return this.carpetaRepository.consultarCarpetaEstudiante(idDoc);
	}
	@Override
	@Transactional
	public List<Carpeta> carpetasPorCaja(Long idCaja){
		return this.carpetaRepository.carpetasPorCaja(idCaja);
	}

}
