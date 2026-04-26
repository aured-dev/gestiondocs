package com.unadgestiondocs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;

@Repository
public interface ModuloRepository extends JpaRepository<Modulo, Long> {

}
