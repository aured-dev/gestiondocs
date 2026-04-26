package com.unadgestiondocs.app.service;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.EstudiantePrograma;
import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;

public interface EstudianteProgramaService {
	public List<EstudiantePrograma> obtenerProgramasPorEstudiante(Long id);
	public List<EstudiantePrograma> estudiantesPorPeriodo(String periodo);
	public List<EstudiantePrograma> findAll();
	public EstudiantePrograma save(EstudiantePrograma estudiantePrograma);
}

