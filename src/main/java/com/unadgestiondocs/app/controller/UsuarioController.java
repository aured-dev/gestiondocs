package com.unadgestiondocs.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unadgestiondocs.app.entity.Usuario;
import com.unadgestiondocs.app.repository.UsuarioRepository;

@RestController
@RequestMapping("api/usuario")
@CrossOrigin(origins = "*")
public class UsuarioController {
	@Autowired
	private UsuarioRepository uRepo;

	@PostMapping("/login")
	public ResponseEntity<?> loginUsuario(@RequestBody Usuario datosUsuario) {
		Usuario usuario = uRepo.findByIdUsuario(datosUsuario.getIdUsuario());

		if (usuario.getPassword().equals(datosUsuario.getPassword())) {
			return ResponseEntity.ok(usuario);
		}
		return (ResponseEntity<?>) ResponseEntity.internalServerError();

	}
}
