package com.unadgestiondocs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.unadgestiondocs.app.entity.Caja;

@Repository
public interface CajaRepository extends JpaRepository<Caja, Long> {

	@Query(
			value="SELECT numcajaconsecutivo FROM caja ORDER by id DESC LIMIT 1",
			nativeQuery = true
			)
	String consecutivoCaja();
	
	@Query(
			value="SELECT COUNT(c.id) as carpetas "
					+ "FROM caja c JOIN carpeta car ON c.id = car.fk_caja "
					+ "where c.numcajaconsecutivo=?1",
					nativeQuery = true
			)
	String numeroCarpetas(int consecutivoCaja);
	
	@Query(
			value="SELECT * FROM caja "
					+ "where estado='A'",
					nativeQuery = true
			)
	List<Caja> cajasAbiertas();
}
