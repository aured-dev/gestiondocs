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

import com.unadgestiondocs.app.entity.Caja;
import com.unadgestiondocs.app.entity.Carpeta;
import com.unadgestiondocs.app.entity.Documento;
import com.unadgestiondocs.app.service.CarpetaService;

@RestController
@RequestMapping("api/carpeta")
@CrossOrigin(origins="*")
public class CarpetaController {

	@Autowired
	private CarpetaService carpetaService;
	

	/*listar tipos de documento*/

	@GetMapping("listar")
	public ResponseEntity<List<Carpeta>> listaBandejas(){
		List<Carpeta> list = carpetaService.carpetas();
		return new ResponseEntity(list, HttpStatus.OK);
	}
	
	

	@PostMapping("/registrar")
	public ResponseEntity<Carpeta> create(@RequestBody Carpeta carpeta){
		
		System.out.println("datp: "+carpeta.getCaja().getSeccion());
		/*Carpeta nuevaCarpeta = new Carpeta();
		
		nuevaCarpeta.setClasificacionInfo(carpeta.getClasificacionInfo());
		nuevaCarpeta.setCodSerieDoc(carpeta.getCodSerieDoc());
		nuevaCarpeta.setConsecutivoCaja(carpeta.getConsecutivoCaja());
		nuevaCarpeta.setConsecutivoCarpeta(carpeta.getConsecutivoCarpeta());
		nuevaCarpeta.setNumFolios(carpeta.getNumFolios());
		nuevaCarpeta.setSerieOSubSerieDoc(carpeta.getSerieOSubSerieDoc());
		nuevaCarpeta.setUnidadAdminCentro(carpeta.getUnidadAdminCentro());

		Caja caja = new Caja();
		caja.setId(carpeta.getCaja().getId());
		caja.setAnioTransferencia(carpeta.getCaja().getAnioTransferencia());
		caja.setBandeja(carpeta.getCaja().getBandeja());
		caja.setEstado(carpeta.getCaja().getEstado());
		caja.setNumCajaConsecutivo(carpeta.getCaja().getNumCajaConsecutivo());
		caja.setSeccion(carpeta.getCaja().getSeccion());
		caja.setSubseccion(carpeta.getCaja().getSubseccion());
		caja.setSerieGrupoDocumental(carpeta.getCaja().getSerieGrupoDocumental());
		
		nuevaCarpeta.setCaja(caja);
		*/
		return new ResponseEntity<>(carpetaService.save(carpeta),HttpStatus.CREATED);

	
	 
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id){
		Optional<Carpeta> oCarpeta = carpetaService.findById(id);
		
		if(!oCarpeta.isPresent()) {
		return ResponseEntity.notFound().build();	
		}
		
		return ResponseEntity.ok(oCarpeta); 

	}
	
	@GetMapping("/carpetaestudiante/{id}")
	public ResponseEntity<?> consultarCarpetaEstudiante(@PathVariable Long id){
		Carpeta oCarpeta = carpetaService.consultarCarpetaEstudianteDoc(id);
		
		return new ResponseEntity<>(oCarpeta, HttpStatus.OK);	
		 

	}
	
	@GetMapping("listarporcaja/{idCaja}")
	public ResponseEntity<List<Carpeta>> listaBandejas(@PathVariable Long idCaja){
		List<Carpeta> list = carpetaService.carpetasPorCaja(idCaja);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
}

