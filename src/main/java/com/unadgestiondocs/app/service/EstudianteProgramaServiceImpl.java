package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.EstudiantePrograma;
import com.unadgestiondocs.app.repository.BandejaRepository;
import com.unadgestiondocs.app.repository.EstudianteProgramaRepository;
import com.unadgestiondocs.app.repository.ModuloRepository;

@Service
@Transactional
public class EstudianteProgramaServiceImpl implements EstudianteProgramaService{

	@Autowired 
	private EstudianteProgramaRepository estudianteProgramaRepository;
		
	public List<EstudiantePrograma> obtenerProgramasPorEstudiante(Long id) {
		return estudianteProgramaRepository.programasPorEstudiante(id);
	}
	
	public List<EstudiantePrograma> findAll() {
		return estudianteProgramaRepository.findAll();
	}
	
	
	@Override
	@Transactional
	public EstudiantePrograma save(EstudiantePrograma estudiantePrograma) {

		return this.estudianteProgramaRepository.save(estudiantePrograma);
	}
	
	@Override
	@Transactional	
	public List<EstudiantePrograma> estudiantesPorPeriodo(String periodo){
		 return this.estudianteProgramaRepository.estudiantesPorPeriodo(periodo);
	}

	

}
