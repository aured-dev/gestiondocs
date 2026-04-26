package com.unadgestiondocs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.TipoDocumento;

@Repository
public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Long> {

	@Query(value = "SELECT * FROM tipodocumento " +
            "ORDER BY ISNULL(prioridad), prioridad ASC", nativeQuery = true)
List<TipoDocumento> ordenarPorPrioridadNulosUltimos();
}
