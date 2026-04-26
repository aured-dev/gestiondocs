package com.unadgestiondocs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.unadgestiondocs.app.entity.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {

	
	
	
	/*@Query(
			value="SELECT  *  "
					+ "FROM documento d join tipodocumento td on d.tipo_documento_id = td.id "
					+ "JOIN estudiante e on d.estudiante_id = e.id "
					+ "JOIN caja c on d.carpeta_id=c.id "
					+ "where d.estudiante_id=?1",
					nativeQuery = true
			)
	List<Documento> consultarDocumentosEstudiante(String identificacion);*/
	
	
	
	@Query(value="select * from "
			+ "documento d join tipodocumento tp on d.tipo_documento_id= tp.id "
			+ " join carpeta c on d.carpeta_id= c.id "	
			+ " join estudiante_programa ep on d.estudiante_programa_id= ep.id "
			+ " join programa p on ep.programa_id= p.id "
			+ "where ep.id=?1 "
			+ "order by tp.prioridad ASC, d.fecha asc", nativeQuery =true)
	List<Documento> consultarDocumentosEstudiante(Integer id);
}
