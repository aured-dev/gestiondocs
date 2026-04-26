package com.unadgestiondocs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unadgestiondocs.app.entity.Programa;

@Repository
public interface ProgramaRepository extends JpaRepository<Programa, Long> {

}
