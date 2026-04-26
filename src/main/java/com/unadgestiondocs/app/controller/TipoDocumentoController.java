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
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.TipoDocumento;
import com.unadgestiondocs.app.service.EstudianteService;
import com.unadgestiondocs.app.service.TipoDocumentoService;

@RestController
@RequestMapping("api/tipodocumento")
@CrossOrigin(origins="*")
public class TipoDocumentoController {

	@Autowired
	private TipoDocumentoService tipoDocumentoService;
	

	/*listar tipos de documento*/

	@GetMapping("listar")
	public ResponseEntity<List<TipoDocumento>> listaTipoDocumentos(){
		List<TipoDocumento> list = tipoDocumentoService.tiposDocumentos();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	

	@PostMapping("/registrar")
	public ResponseEntity<TipoDocumento> create(@RequestBody TipoDocumento tipoDocumento){
		return new ResponseEntity<>(tipoDocumentoService.save(tipoDocumento),HttpStatus.CREATED);

	
	 
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<TipoDocumento> oTipoDocumento = tipoDocumentoService.findById(id);
		
		if(!oTipoDocumento.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oTipoDocumento); 

	}
	
	@DeleteMapping("eliminar/{id}")
	public void eliminarPrograma(@PathVariable Long id) {
		this.tipoDocumentoService.deleteById(id);
	}
}
