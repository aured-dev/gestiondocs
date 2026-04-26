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
import com.unadgestiondocs.app.entity.Caja;
import com.unadgestiondocs.app.service.BandejaService;
import com.unadgestiondocs.app.service.CajaService;

@RestController
@RequestMapping("api/caja")
@CrossOrigin(origins="*")
public class CajaController {

	@Autowired
	private CajaService cajaService;
	

	/*listar tipos de documento*/

	@GetMapping("listar")
	public ResponseEntity<List<Caja>> listaBandejas(){
		List<Caja> list = cajaService.cajas();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	

	@PostMapping("/registrar")
	public ResponseEntity<Caja> create(@RequestBody Caja caja){
		return new ResponseEntity<>(cajaService.save(caja),HttpStatus.CREATED);

	
	 
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<Caja> oCaja = cajaService.findById(id);
		
		if(!oCaja.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oCaja); 

	}
	
	@GetMapping("consecutivocaja")
	 public ResponseEntity<String> getNumContrato(){
		 String consecutivoCaja = cajaService.consecutivoCaja();
		 if(consecutivoCaja==null) {
			 return new ResponseEntity<>("1", HttpStatus.OK); 
			 
		 }else {
			 int newconsecutivoCaja = Integer.parseInt(consecutivoCaja);
			 
			 
			 return new ResponseEntity<>(""+(newconsecutivoCaja+1), HttpStatus.OK); 
			 
		 }

	 }
	
	@GetMapping("numerocarpetas/{consecutivoCaja}")
	public ResponseEntity<String> getNumeroCarpetas(@PathVariable int consecutivoCaja){
		String numCarpetas = cajaService.numeroCarpetas(consecutivoCaja);
		 if(numCarpetas==null) {
			 return new ResponseEntity<>("0", HttpStatus.OK); 
			 
		 }else {
			 		 
			 return new ResponseEntity<>(numCarpetas, HttpStatus.OK); 
			 
		 }
	}
	
	@GetMapping("cajasabiertas")
	public ResponseEntity<List<Caja>> listaCajasAbiertas(){
		List<Caja> list = cajaService.cajasAbiertas();
		return new ResponseEntity(list, HttpStatus.OK);
	}
}
