package atividade42.ProdutoServer.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import atividade42.ProdutoServer.domain.Produto;
import atividade42.ProdutoServer.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/produto")
@RequiredArgsConstructor
public class ProdutoController {

	private final ProdutoService service;

	@PostMapping
	public ResponseEntity<Produto> cadastrar(@RequestBody @Valid Produto produto) {
		Produto salvo = service.cadastrar(produto);
		return ResponseEntity.created(URI.create("/produto/" + salvo.getId())).body(salvo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produto> alterar(@PathVariable String id, @RequestBody @Valid Produto produto) {
		return ResponseEntity.ok(service.alterar(id, produto));
	}

	@GetMapping
	public ResponseEntity<List<Produto>> buscarTodos(@RequestParam(required = false) String nome) {
		return ResponseEntity.ok(service.buscarTodos(nome));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscarPorId(@PathVariable String id) {
		return ResponseEntity.ok(service.buscarPorId(id));
	}

	@GetMapping("/codigo/{codigo}")
	public ResponseEntity<Produto> buscarPorCodigo(@PathVariable String codigo) {
		return ResponseEntity.ok(service.buscarPorCodigo(codigo));
	}
}
