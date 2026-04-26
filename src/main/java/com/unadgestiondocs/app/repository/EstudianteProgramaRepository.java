package com.unadgestiondocs.app.repository;

import java.util.List;
import java.util.Map;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.EstudiantePrograma;

@Repository
public interface EstudianteProgramaRepository extends JpaRepository<EstudiantePrograma, Long> {


	@Query(value="select * from estudiante_programa "
			+ "where estudiante_id = ?1", nativeQuery =true)
	List<EstudiantePrograma> programasPorEstudiante(Long idEstudiante);
	
	@Query(value="select * from estudiante_programa "
			+ "where periodo=?1", nativeQuery =true)
	List<EstudiantePrograma> estudiantesPorPeriodo(String periodo);
	
}
