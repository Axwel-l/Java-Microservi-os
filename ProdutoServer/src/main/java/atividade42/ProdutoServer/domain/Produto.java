package atividade42.ProdutoServer.domain;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "produto")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

	@Id
	private String id;

	@NotBlank(message = "O código é obrigatório")
	@Size(min = 2, max = 10, message = "O código deve ter de 2 a 10 caracteres")
	@Indexed(unique = true)
	private String codigo;

	@NotBlank(message = "O nome é obrigatório")
	@Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
	private String nome;

	@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
	private String descricao;

	@NotNull(message = "O valor é obrigatório")
	@DecimalMin(value = "0.0", message = "O valor não pode ser negativo")
	private BigDecimal valor;
}
