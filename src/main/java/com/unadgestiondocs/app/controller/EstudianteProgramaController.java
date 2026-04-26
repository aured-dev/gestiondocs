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
import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.entity.EstudiantePrograma;
import com.unadgestiondocs.app.service.BandejaService;
import com.unadgestiondocs.app.service.EstudianteProgramaService;

@RestController
@RequestMapping("api/estudiante-programas")
@CrossOrigin(origins="*")
public class EstudianteProgramaController {

	@Autowired
	private EstudianteProgramaService estudianteProgramaService;
	

	
	
	@GetMapping("/listarporestudiante/{idEstudiante}")
	 public ResponseEntity<List<EstudiantePrograma>> getProgramasEstudiante(@PathVariable("idEstudiante") Long idEstudiante){
		 List<EstudiantePrograma> programasEstudiante = estudianteProgramaService.obtenerProgramasPorEstudiante(idEstudiante);
		 	 
		 return new ResponseEntity<>(programasEstudiante, HttpStatus.OK); 
		
	 }
	
	@GetMapping("/listar")
	 public ResponseEntity<List<EstudiantePrograma>> getProgramasEstudianteAll(){
		 List<EstudiantePrograma> programasEstudiante = estudianteProgramaService.findAll();
		 	 
		 return new ResponseEntity<>(programasEstudiante, HttpStatus.OK); 
		
	 }
	 
	@PostMapping("/registrar")
	public ResponseEntity<EstudiantePrograma> create(@RequestBody EstudiantePrograma estudiantePrograma) {
		return new ResponseEntity<>(estudianteProgramaService.save(estudiantePrograma), HttpStatus.CREATED);

	}
	

	@GetMapping("/porperiodo/{periodo}")
	public ResponseEntity<List<EstudiantePrograma>> estudiantePorPeriodo(@PathVariable String periodo) {
		List<EstudiantePrograma> lista = this.estudianteProgramaService.estudiantesPorPeriodo(periodo);
		
		return new ResponseEntity<List<EstudiantePrograma>>(lista, HttpStatus.OK);

	}

	
}
