package com.unadgestiondocs.app.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.unadgestiondocs.app.entity.Programa;
import com.unadgestiondocs.app.service.ProgramaService;

@RestController
@RequestMapping("api/programa")
@CrossOrigin(origins="*")
public class ProgramaController {

	
	@Autowired
	private ProgramaService programaService;
	

	/*listar programas*/

	@GetMapping("listar")
	public ResponseEntity<List<Programa>> listaProgramas(){
		List<Programa> list = programaService.programas();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	
	/*registrar estudiante*/
	@PostMapping("/registrar")
	public ResponseEntity<?> create(@RequestBody Programa programa){
		return ResponseEntity.status(HttpStatus.CREATED).body(programaService.save(programa));

	
	
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<Programa> oPrograma = programaService.findById(id);
		
		if(!oPrograma.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oPrograma); 

	}
	
	@DeleteMapping("eliminar/{id}")
	public void eliminarPrograma(@PathVariable Long id) {
		this.programaService.deleteById(id);
	}
}
