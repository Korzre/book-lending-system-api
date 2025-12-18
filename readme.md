# 📚 Sistema de empréstimo de livros - API
![](./img-book-lending-system-diagram.png)

## 🌟 Visão Geral do projeto

Este projeto é uma **API RESTful** desenvolvida com o objetivo de centralizar e gerenciar o **empréstimo de livros** em uma comunidade ou grupo privado. 

Ele atua como a espinha dorsal (*backend*) de uma plataforma de compartilhamento, permitindo que os membros listem seus livros e controlem o fluxo de empréstimos e devoluções de forma transparente e eficiente.

O foco deste **(MVP)** está em fornecer a lógica de negócios fundamental para:

1.  Gerenciar o inventário de livros (cadastro e consulta).
2.  Controlar o status de disponibilidade dos livros.
3.  Registrar e finalizar transações de empréstimo.

## 🎯 Escopo do MVP

O escopo desta versão inicial é estritamente limitado às funcionalidades essenciais de inventário e transação.

| Funcionalidade | Descrição |
| :--- | :--- |
| **Cadastro de Livros** | Registrar novos livros disponíveis, incluindo `título`, `autor`, `dono` (proprietário) e `gênero`. |
| **Consulta e Filtragem** | Listar todos os livros cadastrados, com a possibilidade de filtrar pelo `status` (`DISPONIVEL` ou `INDISPONIVEL`). |
| **Registro de Empréstimo** | Marcar um livro como emprestado, registrando o `quem_pegou` e a `previsao_devolucao`. Isso altera o *status* do livro para `INDISPONIVEL`. |
| **Registro de Devolução** | Finalizar um empréstimo, registrando a `data_devolucao` e alterando o *status* do livro de volta para `DISPONIVEL`. |
| **Listagem de Empréstimos** | Visualizar todos os registros de empréstimos, ativos ou finalizados. |


> **⚠️ Nota de escopo:**
> Por se tratar de uma versão MVP derivada de um projeto *freelancer* interno, este repositório **não inclui** funcionalidades de segurança (Autenticação/Autorização), relatórios avançados, ou o *frontend* consumidor da API, mantendo o foco no *core* da lógica de empréstimo.

## 🌐 Ecossistema e Tecnologias

O projeto utiliza uma arquitetura conteinerizada para garantir a portabilidade e facilitar a configuração rápida do ambiente de desenvolvimento.

| Categoria | Tecnologia | Uso no Projeto |
| :--- | :--- | :--- |
| **Backend** |  Java/Spring Boot| Responsável por hospedar a lógica da API e a camada de serviço. |
| **Banco de Dados** | **MySQL** | Sistema de Gerenciamento de Banco de Dados Relacional (SGBD) para armazenamento persistente dos dados. |
| **Conteinerização** | **Docker** e **Docker Compose** | Utilizados para construir e orquestrar os contêineres da aplicação e do banco de dados, simplificando o processo de *build* e execução local. |



## 🚀 Começando (Build e Execução)

Para colocar a API para rodar `docker-compose`.

### Pré-requisitos

Certifique-se de ter o **Docker** e o **Docker Compose** instalados em sua máquina.

### 1. Clonar o repositório

```bash
git clone https://github.com/Korzre/book-lending-system-api.git

cd book-lending-system-api
```

### 2. Rodar o App

```zsh
docker compose up -d
```

## 📚 Endpoints da API

Todos os endpoints utilizam a base `http://localhost:8080/api/livros`

### 📚 Endpoints da API

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/livros` | Cadastra um novo livro. |
| `GET` | `/api/livros` | Lista todos os livros. |
| `POST` | `/api/livros/{id}/emprestimos` | Realiza o empréstimo de um livro (Muda status para INDISPONIVEL). |
| `GET` | `/api/livros/emprestimos` | Lista todos os registros de empréstimos. |
| `GET` | `/api/livros/filtrar?status=...` | Filtra livros (Ex: `/api/livros/filtrar?status=INDISPONIVEL`). |
| `PUT` | `/api/livros/emprestimos/{id}/devolver` | Devolve o livro (Muda status para DISPONIVEL). |


##  Detalhes dos Endpoints

### 1. Cadastrar livro
**POST** `http://localhost:8080/api/livros`

**Entrada (Payload):**
```json
{
  "titulo": "1984",
  "autor": "George Orwell",
  "dono": "João",
  "genero": "Distopia",
  "status": "DISPONIVEL"
}
```

**Resposta**
```json
{
  "id": "4f41a433-c2e6-4d34-afed-9b518de6b827",
  "titulo": "1984",
  "autor": "George Orwell",
  "dono": "João",
  "genero": "Distopia",
  "status": "DISPONIVEL"
}
```

### 2. Listar livros
**GET** `http://localhost:8080/api/livros`

**Resposta**
```json
[
  {
    "id": "4f41a433-c2e6-4d34-afed-9b518de6b827",
    "titulo": "1984",
    "autor": "George Orwell",
    "dono": "João",
    "genero": "Distopia",
    "status": "DISPONIVEL"
  }
]
```
### 3. Criar empréstimo
Muda o status do livro automaticamente para INDISPONIVEL.

**id_livros = 4f41a433-c2e6-4d34-afed-9b518de6b827**

**POST** `http://localhost:8080/api/livros/4f41a433-c2e6-4d34-afed-9b518de6b827/emprestimos`


**Entrada (Payload):**
```json
{
  "quem_pegou": "John Doe",
  "previsao_devolucao": "2025-12-30"
}
```

**Resposta**
```json
{
  "id_emprestimo": "bfe2bd40-bb60-4972-87fd-38fb82eda768",
  "quem_pegou": "John Doe",
  "data_retirada": "2025-12-18",
  "previsao_devolucao": "2025-12-30",
  "titulo": "1984"
}
```

### 4. Filtrar por Status

**GET** `http://localhost:8080/api/livros/filtrar?status=INDISPONIVEL`

**Resposta**
```json
[
  {
    "id": "4f41a433-c2e6-4d34-afed-9b518de6b827",
    "titulo": "1984",
    "autor": "George Orwell",
    "dono": "João",
    "genero": "Distopia",
    "status": "INDISPONIVEL"
  }
]
```

### 5. Devolver livro
Muda o status do livro automaticamente para DISPONIVEL.

**id_livros = 4f41a433-c2e6-4d34-afed-9b518de6b827**

**PUT** `http://localhost:8080/api/livros/emprestimos/4f41a433-c2e6-4d34-afed-9b518de6b827/devolver`

**Resposta**
```json
{
  "Message": "1984 devolvido com sucesso!"
}
```

## ✉️ Contato

* **Autor:** Danilo Manuel
* **Email:** manueldanilo931@gmail.com
