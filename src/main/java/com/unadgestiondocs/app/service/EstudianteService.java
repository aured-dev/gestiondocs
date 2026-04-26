package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.mapping.Any;
import org.springframework.data.domain.Page; 

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.models.ReporteInventario;

public interface EstudianteService {
	public List<Estudiante> estudiantes();
	public List<Estudiante> estudianteSPorPeriodo(String periodo);
	public List<Estudiante> estudianteSPorVigencia(String vigencia);
	public List<Estudiante> estudianteSPorEstado(String estado);
	public List<Map<String,Object>> estudianteSPorReporte(String periodo);
	public List<Map<String,Object>> estudiantesPorReporteAnio(String anio);
	public List<Map<String,Object>> estudiantesReporteTodos(String estado);
	public Iterable<Estudiante> findAll();
	public Page<Estudiante> findAll(Pageable pageable);
	public Optional<Estudiante> findById(Long id);
	public Estudiante save(Estudiante estudiante);
	public void deleteById(Long id);
	
}

