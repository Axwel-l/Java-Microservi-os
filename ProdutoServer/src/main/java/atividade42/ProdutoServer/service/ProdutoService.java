package atividade42.ProdutoServer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import atividade42.ProdutoServer.domain.Produto;
import atividade42.ProdutoServer.exception.RecursoNaoEncontradoException;
import atividade42.ProdutoServer.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

	private final ProdutoRepository repository;

	public Produto cadastrar(Produto produto) {
		produto.setId(null);
		return repository.insert(produto);
	}

	public Produto alterar(String id, Produto dados) {
		buscarPorId(id);
		dados.setId(id);
		return repository.save(dados);
	}

	public List<Produto> buscarTodos(String nome) {
		if (nome == null || nome.isBlank()) {
			return repository.findAll();
		}
		return repository.findByNomeContainingIgnoreCase(nome);
	}

	public Produto buscarPorId(String id) {
		return repository.findById(id)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
	}

	public Produto buscarPorCodigo(String codigo) {
		return repository.findByCodigo(codigo)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com código: " + codigo));
	}
}
