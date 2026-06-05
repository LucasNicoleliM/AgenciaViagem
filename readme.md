# API de Agência de Viagens

Projeto desenvolvido com Java e Spring Boot para o desafio da disciplina de Desenvolvimento de Aplicações Web.

## Funcionalidades

- Cadastro de destinos de viagem
- Listagem de destinos
- Pesquisa de destinos por nome ou localização
- Visualização de detalhes de um destino
- Avaliação de destinos
- Exclusão de destinos

## Tecnologias Utilizadas

- Java 23
- Spring Boot
- Maven

## Estrutura do Projeto

```text
src/main/java
└── br/com/agencia/agencia_viagem
    ├── AgenciaViagemApplication.java
    ├── controller
    │   └── DestinoController.java
    ├── service
    │   └── DestinoService.java
    └── model
        └── Destino.java
```

## Endpoints

### Cadastrar Destino

POST

```http
http://localhost:8080/destinos
```

Body:

```json
{
  "id": 1,
  "nome": "Gramado",
  "localizacao": "Rio Grande do Sul",
  "descricao": "Cidade turística",
  "notaMedia": 0,
  "quantidadeAvaliacoes": 0
}
```

### Listar Destinos

GET

```http
http://localhost:8080/destinos
```

### Buscar Destino por ID

GET

```http
http://localhost:8080/destinos/{id}
```

### Pesquisar Destino

GET

```http
http://localhost:8080/destinos/pesquisar?termo=Gramado
```

### Avaliar Destino

PATCH

```http
http://localhost:8080/destinos/{id}/avaliar?nota=10
```

### Excluir Destino

DELETE

```http
http://localhost:8080/destinos/{id}
```

## Executando o Projeto

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Acesse a pasta:

```bash
cd agencia-viagem
```

Execute:

```bash
mvn spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

## Autor

Lucas Nicoleli