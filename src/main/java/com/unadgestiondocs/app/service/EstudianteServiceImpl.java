package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.mapping.Any;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.models.ReporteInventario;
import com.unadgestiondocs.app.repository.EstudianteRepository;

@Service
@Transactional
public class EstudianteServiceImpl implements EstudianteService{

	@Autowired 
	private EstudianteRepository estudianteRepository;
	
	
	public List<Estudiante> estudiantes(){
		return estudianteRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Estudiante> findAll() {
		
		return this.estudianteRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Estudiante> findAll(Pageable pageable) {

		return this.estudianteRepository.findAll(pageable);
	}
	

	@Override
	@Transactional(readOnly=true)
	public Optional<Estudiante> findById(Long id) {
		
		return this.estudianteRepository.findById(id);
	}

	@Override
	@Transactional
	public Estudiante save(Estudiante estudiante) {

		return this.estudianteRepository.save(estudiante);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.estudianteRepository.deleteById(id);
		
	}
	
	@Override
	@Transactional
	public List<Estudiante> estudianteSPorPeriodo(String periodo){
	 return this.estudianteRepository.estudianteSPorPeriodo(periodo);
	}
	@Override
	@Transactional
	public List<Estudiante> estudianteSPorVigencia(String vigencia){
	 return this.estudianteRepository.estudianteSPorVigencia(vigencia);
	}
	@Override
	@Transactional
	public List<Estudiante> estudianteSPorEstado(String estado){
	 return this.estudianteRepository.estudianteSPorEstado(estado);
	}
	
	@Override
	@Transactional(readOnly=true)
	public List<Map<String,Object>> estudianteSPorReporte(String periodo){
		return this.estudianteRepository.estudianteSPorReporte(periodo);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Map<String,Object>> estudiantesPorReporteAnio(String anio){
		return this.estudianteRepository.estudiantesPorReporteAnio(anio);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Map<String,Object>> estudiantesReporteTodos(String estado){
		return this.estudianteRepository.estudiantesReporteTodos(estado);
	}
	

}
