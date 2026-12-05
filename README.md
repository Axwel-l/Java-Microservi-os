# MicroServiços

Atividade do módulo 42 da EBAC: três microsserviços em Spring Boot que cadastram, alteram e buscam **clientes** e **produtos**, guardando os dados no MongoDB.

## Serviços

| Serviço | Porta | O que faz |
|---|---|---|
| **ConfigServer** | 8888 | Servidor de configuração (Spring Cloud Config) |
| **ClienteServer** | 8081 | Cadastro, alteração e busca de clientes |
| **ProdutoServer** | 8082 | Cadastro, alteração e busca de produtos |

O ClienteServer e o ProdutoServer usam o ConfigServer se ele estiver rodando. Se não estiver, sobem só com o próprio `application.properties`.

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring Cloud 2026.0.0 (Config e OpenFeign)
- Spring Data MongoDB
- Bean Validation (Jakarta)
- Lombok
- Maven

## Estrutura

```
MicroServiços/
├── pom.xml                  (agregador: compila os 3 serviços juntos)
├── ConfigServer/
├── ClienteServer/
│   └── src/main/java/atividade42/ClienteServer/
│       ├── controller/      rotas HTTP
│       ├── domain/          entidade Cliente e validações
│       ├── exception/       respostas de erro
│       ├── repository/      acesso ao MongoDB
│       └── service/         regras de cadastrar, alterar e buscar
└── ProdutoServer/
    └── src/main/java/atividade42/ProdutoServer/
        └── (mesma organização do ClienteServer)
```

## Pré-requisitos

- JDK 21
- Maven 3.9 ou superior (ou o `mvnw` que vem em cada serviço)
- Docker Desktop, para rodar o MongoDB

## Como rodar

### 1. Subir o MongoDB

```bash
docker run -d --name vendas-online-mongo -p 27017:27017 \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=admin \
  -v vendas-online-mongo-data:/data/db \
  --restart unless-stopped mongo:5.0
```

Se o contêiner já existir, basta abrir o Docker Desktop: ele sobe sozinho.

### 2. Compilar

Na pasta `MicroServiços`:

```bash
mvn clean package
```

### 3. Executar

Pela IDE: abra a classe `ClienteServerApplication` ou `ProdutoServerApplication` e execute o método `main`.

Pelo terminal:

```bash
java -jar ClienteServer/target/ClienteServer-0.0.1-SNAPSHOT.jar
java -jar ProdutoServer/target/ProdutoServer-0.0.1-SNAPSHOT.jar
```

## Rotas

### Cliente (`http://localhost:8081`)

| Ação | Método | Rota |
|---|---|---|
| Cadastrar | `POST` | `/cliente` |
| Alterar | `PUT` | `/cliente/{id}` |
| Buscar todos | `GET` | `/cliente` |
| Buscar por nome | `GET` | `/cliente?nome=ana` |
| Buscar por id | `GET` | `/cliente/{id}` |
| Buscar por CPF | `GET` | `/cliente/cpf/{cpf}` |

Exemplo de corpo para cadastrar ou alterar:

```json
{
  "nome": "Ana Souza",
  "cpf": "12345678901",
  "email": "ana@exemplo.com",
  "telefone": "11999999999",
  "endereco": "Rua das Flores, 10",
  "cidade": "São Paulo",
  "estado": "SP"
}
```

Regras:
- `nome`, `cpf` e `email` são obrigatórios.
- `cpf`: 11 dígitos, só números. Não pode se repetir.
- `email`: formato válido. Não pode se repetir.
- `telefone`: 10 ou 11 dígitos, só números.
- `estado`: 2 letras.

### Produto (`http://localhost:8082`)

| Ação | Método | Rota |
|---|---|---|
| Cadastrar | `POST` | `/produto` |
| Alterar | `PUT` | `/produto/{id}` |
| Buscar todos | `GET` | `/produto` |
| Buscar por nome | `GET` | `/produto?nome=caneta` |
| Buscar por id | `GET` | `/produto/{id}` |
| Buscar por código | `GET` | `/produto/codigo/{codigo}` |

Exemplo de corpo para cadastrar ou alterar:

```json
{
  "codigo": "P001",
  "nome": "Caneta azul",
  "descricao": "Caneta esferográfica",
  "valor": 2.50
}
```

Regras:
- `codigo`, `nome` e `valor` são obrigatórios.
- `codigo`: de 2 a 10 caracteres. Não pode se repetir.
- `valor`: não pode ser negativo.

## Respostas

| Situação | Status |
|---|---|
| Cadastro feito | `201 Created` |
| Alteração ou busca feita | `200 OK` |
| Dados inválidos | `400 Bad Request` (com a mensagem de cada campo) |
| Id, CPF ou código não encontrado | `404 Not Found` |
| CPF, email ou código repetido | `409 Conflict` |

Exemplo de erro de validação:

```json
{
  "momento": "2026-12-05T01:36:48.153Z",
  "status": 400,
  "mensagem": "Dados inválidos",
  "campos": {
    "cpf": "O CPF deve ter 11 dígitos, só números",
    "email": "Email inválido"
  }
}
```
