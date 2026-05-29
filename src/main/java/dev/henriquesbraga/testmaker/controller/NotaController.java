package dev.henriquesbraga.testmaker.controller;

import dev.henriquesbraga.testmaker.model.Nota;
import dev.henriquesbraga.testmaker.service.NotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {

	private final NotaService notaService;

	public NotaController(NotaService notaService) {
		this.notaService = notaService;
	}

	@GetMapping
	public List<Nota> listarTodas() {
		return notaService.listarTodas();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Nota> buscarPorId(@PathVariable Long id) {
		return notaService.buscarPorId(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Nota> criar(@RequestBody Nota nota) {
		Nota notaCriada = notaService.criar(nota);
		return ResponseEntity.status(HttpStatus.CREATED).body(notaCriada);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Nota> atualizar(@PathVariable Long id, @RequestBody Nota nota) {
		return notaService.atualizar(id, nota)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if (!notaService.deletar(id)) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.noContent().build();
	}
}
