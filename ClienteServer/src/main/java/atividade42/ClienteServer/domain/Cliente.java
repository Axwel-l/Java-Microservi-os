package atividade42.ClienteServer.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "cliente")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

	@Id
	private String id;

	@NotBlank(message = "O nome é obrigatório")
	@Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
	private String nome;

	@NotBlank(message = "O CPF é obrigatório")
	@Pattern(regexp = "\\d{11}", message = "O CPF deve ter 11 dígitos, só números")
	@Indexed(unique = true)
	private String cpf;

	@NotBlank(message = "O email é obrigatório")
	@Email(message = "Email inválido")
	@Indexed(unique = true)
	private String email;

	@Pattern(regexp = "\\d{10,11}", message = "O telefone deve ter 10 ou 11 dígitos, só números")
	private String telefone;

	@Size(max = 100, message = "O endereço deve ter no máximo 100 caracteres")
	private String endereco;

	@Size(max = 50, message = "A cidade deve ter no máximo 50 caracteres")
	private String cidade;

	@Size(min = 2, max = 2, message = "O estado deve ter 2 letras (ex: SP)")
	private String estado;
}
