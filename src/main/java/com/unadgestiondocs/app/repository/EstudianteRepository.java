package com.unadgestiondocs.app.repository;

import java.util.List;
import java.util.Map;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Estudiante;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

	@Query(value="select * from estudiante "
			+ "where periodo=?1", nativeQuery =true)
	List<Estudiante> estudianteSPorPeriodo(String periodo);
	
	@Query(value="select * from estudiante "
			+ "where periodo like ?1%", nativeQuery =true)
	List<Estudiante> estudianteSPorVigencia(String vigencia);

	@Query(value="select * from estudiante "
			+ "where estado = ?1", nativeQuery =true)
	List<Estudiante> estudianteSPorEstado(String estado);
	
	@Query(value="SELECT "
			+ "    res.*, "
			+ "    c.id AS idc, "
			+ "    c.calsificacioninfo, "
			+ "    c.codseriedoc, "
			+ "    c.consecutivocaja, "
			+ "    c.consecutivocarpeta, "
			+ "    c.fechadesde, "
			+ "    c.fechahasta, "
			+ "    c.numfolios, "
			+ "    c.serieosubserie,  "
			+ "    c.unidadadmincentro "
			+ "FROM ( "
			+ "    SELECT "
			+ "        est.*, "
			+ "        d.carpeta_id, "
			+ "        p.nombre AS nomprograma, "
			+ "        ep.periodo "
			+ "    FROM estudiante_programa ep "
			+ "    JOIN estudiante est ON ep.estudiante_id = est.id "
			+ "    JOIN programa p ON ep.programa_id = p.id "
			+ "    JOIN documento d ON ep.id = d.estudiante_programa_id "
			+ "    GROUP BY est.id, d.carpeta_id, p.nombre, ep.periodo "
			+ ") res "
			+ "JOIN carpeta c ON res.carpeta_id = c.id "
			+ "WHERE res.periodo = ?1  "
			+ "ORDER BY c.consecutivocaja ASC, c.consecutivocarpeta ASC"
			+ "",nativeQuery = true)
	List<Map<String,Object>> estudianteSPorReporte(String periodo);
	
	@Query(value="select res.*, c.id as idc, c.calsificacioninfo, c.codseriedoc, c.consecutivocaja, "
			+ "c.consecutivocarpeta, c.fechadesde, c.fechahasta, c.numfolios, c.serieosubserie,  "
			+ "c.unidadadmincentro from "
			+ "(SELECT "
			+ "    est.*, "
			+ "    d.carpeta_id, "
			+ "    p.nombre AS nomprograma, "
			+ "    ep.periodo "
			+ "FROM estudiante_programa ep "
			+ "JOIN estudiante est ON ep.estudiante_id = est.id "
			+ "JOIN programa p ON ep.programa_id = p.id "
			+ "JOIN documento d ON ep.id = d.estudiante_programa_id "
			+ "GROUP BY est.id, d.carpeta_id, p.nombre) res join carpeta c on res.carpeta_id=c.id "
			+ " where res.periodo like ?1% "
			+ "order by consecutivocaja asc, consecutivocarpeta asc",nativeQuery = true)
	List<Map<String,Object>> estudiantesPorReporteAnio(String anio);
	
	@Query(value="SELECT "
			+ "    res.*, "
			+ "    c.id AS idc, "
			+ "    c.calsificacioninfo, "
			+ "    c.codseriedoc, "
			+ "    c.consecutivocaja, "
			+ "    c.consecutivocarpeta, "
			+ "    c.fechadesde, "
			+ "    c.fechahasta, "
			+ "    c.numfolios, "
			+ "    c.serieosubserie,  "
			+ "    c.unidadadmincentro "
			+ "FROM ( "
			+ "    SELECT "
			+ "        est.*, "
			+ "        d.carpeta_id, "
			+ "        p.nombre AS nomprograma, "
			+ "        ep.periodo "
			+ "    FROM estudiante_programa ep "
			+ "    JOIN estudiante est ON ep.estudiante_id = est.id "
			+ "    JOIN programa p ON ep.programa_id = p.id "
			+ "    JOIN documento d ON ep.id = d.estudiante_programa_id "
			+ "    GROUP BY est.id, d.carpeta_id, p.nombre "
			+ ") res "
			+ "JOIN carpeta c ON res.carpeta_id = c.id "
			+ "WHERE res.estado = ?1 "
			+ "ORDER BY c.consecutivocaja ASC, c.consecutivocarpeta ASC "
			+ "",nativeQuery = true)
	List<Map<String,Object>> estudiantesReporteTodos(String estado);
	
	
}
