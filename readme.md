# API de Agência de Viagens

Projeto desenvolvido com Java e Spring Boot para o desafio da disciplina de Desenvolvimento de Aplicações Web.

# Funcionalidades

- Cadastro de destinos de viagem
- Listagem de destinos
- Pesquisa de destinos por nome ou localização
- Visualização de detalhes de um destino
- Avaliação de destinos
- Exclusão de destinos
- Autenticação de usuários
- Controle de acesso por perfil (ROLE_ADMIN e ROLE_USER)

# Tecnologias Utilizadas

- Java 23
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven

# Estrutura do Projeto

src/main/java

└── br/com/agencia/agencia_viagem

├── AgenciaViagemApplication.java

├── config

│ └── SecurityConfig.java

├── controller

│ └── DestinoController.java

├── service

│ ├── DestinoService.java

│ └── UsuarioService.java

├── repository

│ ├── DestinoRepository.java

│ └── UsuarioRepository.java

└── model

├── Destino.java

└── Usuario.java

# Banco de Dados

A aplicação foi preparada para integração com PostgreSQL utilizando Spring Data JPA.

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/agencia_viagem
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Segurança

A autenticação foi implementada com Spring Security.

Perfis disponíveis:

ROLE_ADMIN
ROLE_USER

As permissões são controladas através da classe:

SecurityConfig.java

Usuários são carregados através de:

UsuarioRepository.java
UsuarioService.java
Endpoints
Cadastrar Destino

POST

http://localhost:8080/destinos

Body:

{
  "id": 1,
  "nome": "Gramado",
  "localizacao": "Rio Grande do Sul",
  "descricao": "Cidade turística",
  "notaMedia": 0,
  "quantidadeAvaliacoes": 0
}
Listar Destinos

GET

http://localhost:8080/destinos
Buscar Destino por ID

GET

http://localhost:8080/destinos/{id}
Pesquisar Destino

GET

http://localhost:8080/destinos/pesquisar?termo=Gramado
Avaliar Destino

PATCH

http://localhost:8080/destinos/{id}/avaliar?nota=10
Excluir Destino

DELETE

http://localhost:8080/destinos/{id}
Executando o Projeto

Clone o repositório:

git clone URL_DO_REPOSITORIO

Acesse a pasta:

cd agencia-viagem

Execute:

mvn spring-boot:run

A aplicação ficará disponível em:

http://localhost:8080
Autor

Lucas Nicoleli
