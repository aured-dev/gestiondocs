package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Documento;
import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.repository.DocumentoRepository;



@Service
@Transactional
public class DocumentoServiceImpl implements DocumentoService{

	@Autowired 
	private DocumentoRepository documentoRepository;
	
	
	public List<Documento> documentos(){
		return documentoRepository.findAll();
	}
	
	
	public List<Documento> documentosEstudiante(Integer id){
		return documentoRepository.consultarDocumentosEstudiante(id);
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Documento> findAll() {
		
		return this.documentoRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Documento> findAll(Pageable pageable) {

		return this.documentoRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Documento> findById(Long id) {
		
		return this.documentoRepository.findById(id);
	}

	@Override
	@Transactional
	public Documento save(Documento carpeta) {

		return this.documentoRepository.save(carpeta);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.documentoRepository.deleteById(id);
		
	}

}
