package com.unadgestiondocs.app.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.UrlResource;
import com.unadgestiondocs.app.entity.Documento;
import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.service.DocumentoService;

@RestController
@RequestMapping("api/documento")
@CrossOrigin(origins = "*")
public class DocumentoController {

	@Autowired
	private DocumentoService documentoService;

	@Value("${documentos.ruta.base}")
	private String carpetaBase;
	/* listar tipos de documento */

	@GetMapping("listar")
	public ResponseEntity<List<Documento>> listaBandejas() {
		List<Documento> list = documentoService.documentos();
		return new ResponseEntity(list, HttpStatus.OK);
	}

	@GetMapping("documentoEstudiante/{id}")
	public ResponseEntity<List<Documento>> listaDocumentosEstudiante(@PathVariable Integer id) {
		List<Documento> list = documentoService.documentosEstudiante(id);

		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@PostMapping("/registrar")
	public ResponseEntity<Documento> create(@RequestBody Documento documento) {

		return new ResponseEntity<>(documentoService.save(documento), HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id) {
		Optional<Documento> oDocumento = documentoService.findById(id);

		if (!oDocumento.isPresent()) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(oDocumento);

	}

	@DeleteMapping("eliminar/{id}")
	public void eliminarPrograma(@PathVariable Long id) {
		Optional<Documento> documento = this.documentoService.findById(id);
		
		if(documento.get().getRutaArchivo()!=null){
			 Path pathArchivo = Paths.get(carpetaBase,documento.get().getRutaArchivo());
	         try {
				Files.deleteIfExists(pathArchivo);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		this.documentoService.deleteById(id);
	}
	
	@PostMapping("upload")
	public ResponseEntity<Map<String, Object>> uploadDocumento(
	        @RequestPart("file") MultipartFile file,
	        @RequestPart("estudianteIdentificacion") String estudianteIdentificacion,
	        @RequestPart("documento") Documento documento) {
	    
	    Map<String, Object> response = new HashMap<>();

	    try {
	        if (!file.getContentType().equals("application/pdf")) {
	            response.put("success", false);
	            response.put("message", "Solo se permiten archivos PDF.");
	            return ResponseEntity.badRequest().body(response);
	        }

	        String carpetaEstudiante = Paths.get(carpetaBase, "estudiante_" + estudianteIdentificacion).toString();
	        File directorio = new File(carpetaEstudiante);
	        if (!directorio.exists()) {
	            directorio.mkdirs();
	        }

	        String fileName = "documento_" +
	                new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".pdf";

	        Path rutaArchivo = Paths.get(carpetaEstudiante, fileName);
	        Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

	        String rutaRelativa = Paths.get("estudiante_" + estudianteIdentificacion, fileName).toString();
	        documento.setRutaArchivo(rutaRelativa);
	        documentoService.save(documento);

	        response.put("success", true);
	        response.put("message", "Archivo guardado correctamente.");
	        return ResponseEntity.ok(response);
	        
	    } catch (Exception e) {
	        response.put("success", false);
	        response.put("message", "Error al subir el archivo: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	    }
	}

	
	@PostMapping("obtener-documento")
	public ResponseEntity<Resource> verDocumento(@RequestBody String rutaArchivo) throws IOException {
	    // Quitar comillas si vienen del JSON
	    rutaArchivo = rutaArchivo.replace("\"", "");

	    Path pathArchivo = Paths.get(carpetaBase, rutaArchivo);
	    Resource recurso = new UrlResource(pathArchivo.toUri());

	    if (!recurso.exists() || !recurso.isReadable()) {
	        return ResponseEntity.notFound().build();
	    }

	    return ResponseEntity.ok()
	            .contentType(MediaType.APPLICATION_PDF)
	            .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + recurso.getFilename() + "\"")
	            .body(recurso);
	}

}
