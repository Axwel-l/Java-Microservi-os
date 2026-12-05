package atividade42.ProdutoServer.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import atividade42.ProdutoServer.domain.Produto;

public interface ProdutoRepository extends MongoRepository<Produto, String> {

	Optional<Produto> findByCodigo(String codigo);

	List<Produto> findByNomeContainingIgnoreCase(String nome);
}
