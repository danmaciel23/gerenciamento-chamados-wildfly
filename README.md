# HelpDesk Java

Sistema de gerenciamento de chamados desenvolvido com Java, Jakarta EE, JAX-RS, JPA, PostgreSQL e WildFly.

O projeto foi desenvolvido com o objetivo de praticar o desenvolvimento de aplicações Java corporativas, trabalhando com API REST, persistência de dados, organização em camadas e implantação em servidor de aplicações.

## Sobre o projeto

O HelpDesk permite gerenciar chamados de suporte técnico, armazenando informações como título, descrição, solicitante, status e data de abertura.

A aplicação foi organizada em camadas para separar as responsabilidades e facilitar a manutenção:

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints REST.
- **Service:** concentra as regras de negócio e validações.
- **Repository:** realiza as operações de persistência utilizando JPA.
- **Model:** representa as entidades utilizadas pela aplicação.

### Funcionamento atual

O fluxo de dados foi desenvolvido da seguinte maneira:

1. Os chamados são enviados por meio de requisições HTTP para a API REST.
2. As requisições são testadas utilizando o Postman.
3. O Controller recebe os dados e encaminha para o Service.
4. O Service realiza as validações necessárias.
5. O Repository utiliza o EntityManager para persistir os dados no PostgreSQL.
6. A interface web realiza uma consulta à API e apresenta os chamados já armazenados no banco.

**Importante:** a página web atualmente possui apenas a funcionalidade de listagem. Os registros são inseridos por meio da API REST, utilizando o Postman como ferramenta de teste.

## Tecnologias e ferramentas

| Tecnologia | Utilização |
|---|---|
| Java 27 | Linguagem de programação utilizada no projeto |
| Jakarta EE 11 | Plataforma para desenvolvimento da aplicação |
| JAX-RS | Implementação da API REST |
| JPA / Hibernate | Mapeamento objeto-relacional e persistência |
| PostgreSQL 19 | Banco de dados relacional |
| WildFly 42 | Servidor de aplicações e implantação do sistema |
| Apache Maven | Gerenciamento de dependências e build |
| HTML5 | Estrutura da interface web |
| CSS3 | Estilização da interface |
| JavaScript | Consumo da API e atualização da listagem |
| Postman | Testes e envio de requisições HTTP |

## Implantação no WildFly

Um dos principais objetivos técnicos do projeto foi trabalhar com a implantação de uma aplicação Java em um servidor de aplicações.

Foi utilizado o **WildFly 42.0.0.Final**, responsável por executar a aplicação e gerenciar recursos do ambiente Jakarta EE, incluindo componentes EJB, injeção de dependências e transações JTA.

O processo de implantação foi realizado utilizando o pacote WAR gerado pelo Maven.



## API REST

A API disponibiliza os seguintes endpoints:

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/chamados` | Lista todos os chamados |
| GET | `/api/chamados/{id}` | Consulta um chamado pelo ID |
| POST | `/api/chamados` | Cadastra um novo chamado |
| PUT | `/api/chamados/{id}` | Atualiza os dados de um chamado |
| PATCH | `/api/chamados/{id}/status` | Atualiza o status |
| DELETE | `/api/chamados/{id}` | Exclui um chamado |

### Exemplo de cadastro utilizando Postman

**Método:** POST

**URL:**

```text
http://localhost:8080/helpdesk-java/api/chamados
```

**Body (JSON):**

```json
{
  "titulo": "Computador não liga",
  "descricao": "Equipamento não está iniciando.",
  "solicitante": "João da Silva"
}
```

Após o envio, a API valida os dados e realiza a gravação no PostgreSQL.

O retorno esperado para um cadastro realizado com sucesso é HTTP 201 Created.

## Interface web

A interface foi desenvolvida utilizando HTML, CSS e JavaScript puro, sem frameworks externos.

Atualmente, possui uma página simples para visualização dos chamados cadastrados.

Funcionalidades implementadas:

- Listagem dos chamados armazenados no banco.
- Exibição do ID, título, solicitante, status e data de abertura.
- Identificação visual dos diferentes status.
- Contagem total de chamados.
- Atualização manual da listagem.

A consulta é realizada diretamente pela API REST,

## Estrutura do projeto

```text
helpdesk-java/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/helpdesk/
│       │       ├── config/
│       │       │   └── ApplicationConfig.java
│       │       ├── controller/
│       │       │   ├── HealthResource.java
│       │       │   └── ChamadoResource.java
│       │       ├── model/
│       │       │   └── Chamado.java
│       │       ├── repository/
│       │       │   └── ChamadoRepository.java
│       │       └── service/
│       │           └── ChamadoService.java
│       ├── resources/
│       │   └── META-INF/
│       │       └── persistence.xml
│       └── webapp/
│           ├── index.html
│           ├── css/
│           │   └── style.css
│           └── js/
│               └── app.js
├── pom.xml
└── README.md
```

## Executando o projeto

Para executar o projeto localmente, é necessário ter instalado:

- JDK 27.
- Apache Maven.
- PostgreSQL.
- WildFly 42.0.0.Final.

Após configurar o ambiente:

1. Execute `mvn clean package` na raiz do projeto.
2. Inicie o WildFly.
3. Copie o WAR gerado para o diretório `standalone/deployments`.
4. Acesse a aplicação pelo navegador.

**Interface web:**

http://localhost:8080/helpdesk-java/

**API de chamados:**

http://localhost:8080/helpdesk-java/api/chamados

**Verificação da API:**

http://localhost:8080/helpdesk-java/api/health

---

## Objetivos de aprendizado alcançados 

O desenvolvimento deste projeto proporcionou experiência prática com:

- Programação Java e orientação a objetos.
- Desenvolvimento de APIs REST com Jakarta EE.
- Separação de responsabilidades utilizando arquitetura em camadas.
- Persistência de dados com JPA e Hibernate.
- Gerenciamento de dependências e build com Maven.
- Configuração de DataSource e conexão JDBC.
- Implantação e execução de aplicações WAR no WildFly.
- Testes de endpoints utilizando Postman.
