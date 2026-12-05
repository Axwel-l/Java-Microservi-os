package atividade42.ClienteServer.exception;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratadorDeErros {

	@ExceptionHandler(RecursoNaoEncontradoException.class)
	public ResponseEntity<Map<String, Object>> naoEncontrado(RecursoNaoEncontradoException e) {
		return resposta(HttpStatus.NOT_FOUND, e.getMessage(), null);
	}

	@ExceptionHandler(DuplicateKeyException.class)
	public ResponseEntity<Map<String, Object>> duplicado(DuplicateKeyException e) {
		return resposta(HttpStatus.CONFLICT, "Já existe um cliente com esse CPF ou email", null);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> invalido(MethodArgumentNotValidException e) {
		Map<String, String> campos = new LinkedHashMap<>();
		e.getBindingResult().getFieldErrors()
				.forEach(erro -> campos.put(erro.getField(), erro.getDefaultMessage()));
		return resposta(HttpStatus.BAD_REQUEST, "Dados inválidos", campos);
	}

	private ResponseEntity<Map<String, Object>> resposta(HttpStatus status, String mensagem, Map<String, String> campos) {
		Map<String, Object> corpo = new LinkedHashMap<>();
		corpo.put("momento", Instant.now().toString());
		corpo.put("status", status.value());
		corpo.put("mensagem", mensagem);
		if (campos != null) {
			corpo.put("campos", campos);
		}
		return ResponseEntity.status(status).body(corpo);
	}
}
