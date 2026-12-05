package atividade42.ClienteServer.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import atividade42.ClienteServer.domain.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String> {

	Optional<Cliente> findByCpf(String cpf);

	List<Cliente> findByNomeContainingIgnoreCase(String nome);
}
