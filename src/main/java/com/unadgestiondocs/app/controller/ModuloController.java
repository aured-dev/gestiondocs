package com.unadgestiondocs.app.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.Modulo;
import com.unadgestiondocs.app.entity.TipoDocumento;
import com.unadgestiondocs.app.service.EstudianteService;
import com.unadgestiondocs.app.service.ModuloService;
import com.unadgestiondocs.app.service.TipoDocumentoService;

@RestController
@RequestMapping("api/modulo")
@CrossOrigin(origins="*")
public class ModuloController {

	@Autowired
	private ModuloService moduloService;
	

	/*listar tipos de documento*/

	@GetMapping("listar")
	public ResponseEntity<List<Modulo>> listaTipoDocumentos(){
		List<Modulo> list = moduloService.modulos();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	

	@PostMapping("/registrar")
	public ResponseEntity<Modulo> create(@RequestBody Modulo modulo){
		return new ResponseEntity<>(moduloService.save(modulo),HttpStatus.CREATED);

	
	 
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<Modulo> oModulo = moduloService.findById(id);
		
		if(!oModulo.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oModulo); 

	}
}
