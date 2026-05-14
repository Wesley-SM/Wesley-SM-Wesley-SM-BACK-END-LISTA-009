# Lista 009 


##  Tecnologias e Dependências
*   **Java 17 / 23**: Linguagem base do projeto[cite: 2].
*   **Spring Boot 3.x / 4.x**: Framework para a construção da API[cite: 2].
*   **Spring Data JPA**: Para abstração da camada de persistência[cite: 2].
*   **H2 Database**: Banco de dados em memória para desenvolvimento ágil[cite: 2].
*   **Lombok**: Utilizado para reduzir a verbosidade (Getters/Setters)[cite: 2].
*   **Maven**: Gerenciador de dependências e automação de build[cite: 2].

## Estrutura de Pastas
O projeto segue a estrutura padrão Maven/Spring:
- `model`: Contém a Entidade `Jogo` que mapeia a tabela `tb_jogos` no banco de dados.
- `dto`: Contém `JogoRequestDTO` (entrada) e `JogoResponseDTO` (saída).
- `mapper`: Classe `JogoMapper` que realiza a conversão entre Entidade e DTO.
- `repository`: Interface `JogoRepository` que estende `JpaRepository`.
- `controller`: `JogoController` que expõe os endpoints da API.

##  Como Testar a Aplicação



#### Cadastro de Jogo (POST)
![Cadastro de Jogo](./screenshots/criarjogo.png)

#### Listagem de Jogos (GET)
![Listagem de Jogos](./screenshots/respostaJOGO.png)

#### Banco de Dados H2
![Console H2](./screenshots/BANCO-VAZIO.png)
![Console H2](./screenshots/Cheio.png)

### 1. Execução
Execute a classe principal `GameCatalogApplication.java` através do seu IDE. O servidor iniciará por padrão na porta **8080**[cite: 2].

### 2. Endpoints Disponíveis
*   **Listar Jogos**: `GET http://localhost:8080/jogos`
*   **Buscar por ID**: `GET http://localhost:8080/jogos/{id}`
*   **Cadastrar Jogo**: `POST http://localhost:8080/jogos`

**Exemplo de JSON para o POST:**
```json
{
  "titulo": "Rust",
  "estudio": "Facepunch Studios",
  "anoLancamento": 2013,
  "preco": 103.49,
  "disponivel": true
  },
  {
    "titulo": "Farming Simulator 22",
    "estudio": "Giants Software",
    "anoLancamento": 2021,
    "preco": 159.00,
    "disponivel": true
  },
  {
    "titulo": "Arma Reforger",
    "estudio": "Bohemia Interactive",
    "anoLancamento": 2022,
    "preco": 89.99,
    "disponivel": true
  }
]