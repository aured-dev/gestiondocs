package com.unadgestiondocs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Carpeta;
import com.unadgestiondocs.app.entity.Documento;

@Repository
public interface CarpetaRepository extends JpaRepository<Carpeta, Long> {

	/*@Query(
			value="INSERT INTO "
					+ "carpeta (consecutivocaja,consecutivocarpeta,fechadesde,fechahasta,numfolios,serieosubserie,unidadadmincentro,fk_caja)"
					+ "value(?1,?2,?3,?4,?5,?6,?7,?8)",
					nativeQuery = true
			)
	Carpeta registrarCarpeta(consecutivocaja,consecutivocarpeta,fechadesde,fechahasta,numfolios,serieosubserie,unidadadmincentro,Long fk_caja);
*/
	@Query(value="select * from "
			+ "Carpeta c join documento d on c.id= d.carpeta_id "
			+ "where d.id=?1", nativeQuery =true)
	Carpeta consultarCarpetaEstudiante(Long idDoc);
	
	@Query(value="Select * from carpeta where fk_caja=?1 ", nativeQuery=true)
	List<Carpeta> carpetasPorCaja(Long id);
}
