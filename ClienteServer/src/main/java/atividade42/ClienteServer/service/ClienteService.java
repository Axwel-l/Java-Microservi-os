package atividade42.ClienteServer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import atividade42.ClienteServer.domain.Cliente;
import atividade42.ClienteServer.exception.RecursoNaoEncontradoException;
import atividade42.ClienteServer.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

	private final ClienteRepository repository;

	public Cliente cadastrar(Cliente cliente) {
		cliente.setId(null);
		return repository.insert(cliente);
	}

	public Cliente alterar(String id, Cliente dados) {
		buscarPorId(id);
		dados.setId(id);
		return repository.save(dados);
	}

	public List<Cliente> buscarTodos(String nome) {
		if (nome == null || nome.isBlank()) {
			return repository.findAll();
		}
		return repository.findByNomeContainingIgnoreCase(nome);
	}

	public Cliente buscarPorId(String id) {
		return repository.findById(id)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado: " + id));
	}

	public Cliente buscarPorCpf(String cpf) {
		return repository.findByCpf(cpf)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com CPF: " + cpf));
	}
}
