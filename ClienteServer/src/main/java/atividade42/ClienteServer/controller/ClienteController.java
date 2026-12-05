package atividade42.ClienteServer.controller;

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

import atividade42.ClienteServer.domain.Cliente;
import atividade42.ClienteServer.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

	private final ClienteService service;

	@PostMapping
	public ResponseEntity<Cliente> cadastrar(@RequestBody @Valid Cliente cliente) {
		Cliente salvo = service.cadastrar(cliente);
		return ResponseEntity.created(URI.create("/cliente/" + salvo.getId())).body(salvo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Cliente> alterar(@PathVariable String id, @RequestBody @Valid Cliente cliente) {
		return ResponseEntity.ok(service.alterar(id, cliente));
	}

	@GetMapping
	public ResponseEntity<List<Cliente>> buscarTodos(@RequestParam(required = false) String nome) {
		return ResponseEntity.ok(service.buscarTodos(nome));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarPorId(@PathVariable String id) {
		return ResponseEntity.ok(service.buscarPorId(id));
	}

	@GetMapping("/cpf/{cpf}")
	public ResponseEntity<Cliente> buscarPorCpf(@PathVariable String cpf) {
		return ResponseEntity.ok(service.buscarPorCpf(cpf));
	}
}
