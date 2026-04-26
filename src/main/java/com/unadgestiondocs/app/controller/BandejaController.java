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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.service.BandejaService;

@RestController
@RequestMapping("api/bandeja")
@CrossOrigin(origins="*")
public class BandejaController {

	@Autowired
	private BandejaService bandejaService;
	

	/*listar tipos de documento*/

	@GetMapping("listar")
	public ResponseEntity<List<Bandeja>> listaBandejas(){
		List<Bandeja> list = bandejaService.bandejas();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	@GetMapping("/listarpormodulos/{idmodulo}")
	 public ResponseEntity<List<Bandeja>> getContratos(@PathVariable("idmodulo") int idModulo){
		 List<Bandeja> bandejas = bandejaService.bandejasPorModulo(idModulo);
		 	 
		 return new ResponseEntity<>(bandejas, HttpStatus.OK); 
		
	 }
	 

	@PostMapping("/registrar")
	public ResponseEntity<Bandeja> create(@RequestBody Bandeja bandeja){
		return new ResponseEntity<>(bandejaService.save(bandeja),HttpStatus.CREATED);

	
	 
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<Bandeja> oBandeja = bandejaService.findById(id);
		
		if(!oBandeja.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oBandeja); 

	}
}
