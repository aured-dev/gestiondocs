package com.unadgestiondocs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Bandeja;

@Repository
public interface BandejaRepository extends JpaRepository<Bandeja, Long> {
	
	@Query(
			value="SELECT * "
					+ "FROM bandeja ban JOIN modulo modul ON  ban.fk_modulo = modul.id "
					+ "where modul.id=? order by ban.id asc",
		 nativeQuery = true
		)
		List<Bandeja> bandejasPorModulo(int id);

}
