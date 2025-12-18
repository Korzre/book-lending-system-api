# 📚 Book Lending System - API
![](./img-book-lending-system-diagram.png)

## 🌟 Project Overview

This project is a **RESTful API** developed with the goal of centralizing and managing **book lending** within a community or private group.

It acts as the backbone (*backend*) of a sharing platform, allowing members to list their books and control the flow of loans and returns in a transparent and efficient manner.

The focus of this **(MVP)** is to provide the fundamental business logic for:

1. Managing book inventory (registration and querying).
2. Controlling book availability status.
3. Recording and finalizing loan transactions.

## 🎯 MVP Scope

The scope of this initial version is strictly limited to the essential inventory and transaction functionalities.

| Feature | Description |
| :--- | :--- |
| **Book Registration** | Register new available books, including `titulo`, `autor`, `dono` (owner), and `genero`. |
| **Query and Filtering** | List all registered books, with the ability to filter by `status` (`DISPONIVEL` or `INDISPONIVEL`). |
| **Loan Registration** | Mark a book as borrowed, recording the `quem_pegou` and `previsao_devolucao`. This changes the book's *status* to `INDISPONIVEL`. |
| **Return Registration** | Finalize a loan, recording the `data_devolucao` and changing the book's *status* back to `DISPONIVEL`. |
| **Loan Listing** | View all loan records, active or finalized. |


> **⚠️ Scope note:**
> As this is an MVP version derived from an internal *freelance* project, this repository **does not include** security features (Authentication/Authorization), advanced reports, or the *frontend* that consumes the API, keeping the focus on the *core* lending logic.

## 🌐 Ecosystem and Technologies

The project uses a containerized architecture to ensure portability and facilitate quick development environment setup.

| Category | Technology | Use in Project |
| :--- | :--- | :--- |
| **Backend** | Java/Spring Boot | Responsible for hosting the API logic and service layer. |
| **Database** | **MySQL** | Relational Database Management System (RDBMS) for persistent data storage. |
| **Containerization** | **Docker** and **Docker Compose** | Used to build and orchestrate application and database containers, simplifying the local *build* and execution process. |



## 🚀 Getting Started (Build and Execution)

To get the API running with `docker-compose`.

### Prerequisites

Make sure you have **Docker** and **Docker Compose** installed on your machine.

### 1. Clone the repository
```bash
git clone https://github.com/Korzre/book-lending-system-api.git

cd book-lending-system-api
```


### 2. Run the App

```zsh
docker compose up -d
```

## 📚 API Endpoints

All endpoints use the base `http://localhost:8080/api/livros`

### 📚 API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/livros` | Registers a new book. |
| `GET` | `/api/livros` | Lists all books. |
| `POST` | `/api/livros/{id}/emprestimos` | Performs a book loan (Changes status to INDISPONIVEL). |
| `GET` | `/api/livros/emprestimos` | Lists all loan records. |
| `GET` | `/api/livros/filtrar?status=...` | Filters books (Ex: `/api/livros/filtrar?status=INDISPONIVEL`). |
| `PUT` | `/api/livros/emprestimos/{id}/devolver` | Returns the book (Changes status to DISPONIVEL). |


## Endpoint Details

### 1. Register book
**POST** `http://localhost:8080/api/livros`

**Input (Payload):**
```json
{
  "titulo": "1984",
  "autor": "George Orwell",
  "dono": "João",
  "genero": "Distopia",
  "status": "DISPONIVEL"
}
```

**Response**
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

### 2. List books
**GET** `http://localhost:8080/api/livros`

**Response**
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

### 3. Create loan
Automatically changes the book status to INDISPONIVEL.

**id_livros = 4f41a433-c2e6-4d34-afed-9b518de6b827**

**POST** `http://localhost:8080/api/livros/4f41a433-c2e6-4d34-afed-9b518de6b827/emprestimos`


**Input (Payload):**
```json
{
  "quem_pegou": "John Doe",
  "previsao_devolucao": "2025-12-30"
}
```

**Response**
```json
{
  "id_emprestimo": "bfe2bd40-bb60-4972-87fd-38fb82eda768",
  "quem_pegou": "John Doe",
  "data_retirada": "2025-12-18",
  "previsao_devolucao": "2025-12-30",
  "titulo": "1984"
}
```

### 4. Filter by Status

**GET** `http://localhost:8080/api/livros/filtrar?status=INDISPONIVEL`

**Response**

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

### 5. Return book
Automatically changes the book status to DISPONIVEL.

**id_livros = 4f41a433-c2e6-4d34-afed-9b518de6b827**

**PUT** `http://localhost:8080/api/livros/emprestimos/4f41a433-c2e6-4d34-afed-9b518de6b827/devolver`

**Response**
```json
{
  "Message": "1984 devolvido com sucesso!"
}
```
## ✉️ Contact

* **Author:** Danilo Manuel
* **Email:** manueldanilo931@gmail.com