# ⚽ API de Jogadores - Spring Boot

Uma API REST simples desenvolvida em **Java com Spring Boot**, criada para gerenciar informações de jogadores de futebol.  
O projeto foi estruturado com boas práticas e suporte completo a operações CRUD (Create, Read, Update, Delete).

---

## 🚀 Tecnologias Utilizadas

- **Java 21+**
- **Spring Boot 3**
- **Maven**
- **Jackson** (para manipulação de JSON)
- **Jakarta Annotations**
- **IDE recomendada:** IntelliJ IDEA ou VS Code com extensão Spring Boot Tools

---

## 📁 Estrutura do Projeto

```
projeto-api-Jogadores/
│
├── src/
│   ├── main/
│   │   ├── java/br/com/fecaf/
│   │   │   ├── Controller/
│   │   │   │   └── JogadorController.java
│   │   │   └── Model/
│   │   │       └── Jogador.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data/jogadores.json
│   └── test/
│
├── pom.xml
└── README.md
```

---

## 🧠 Funcionalidades

✅ **GET** `/api/v1/jogadores` → Lista todos os jogadores  
✅ **GET** `/api/v1/jogadores/{id}` → Busca um jogador pelo ID  
✅ **POST** `/api/v1/jogadores` → Adiciona um novo jogador  
✅ **PUT** `/api/v1/jogadores/{id}` → Atualiza informações de um jogador existente  
✅ **DELETE** `/api/v1/jogadores/{id}` → Remove um jogador da lista  

---

## 🧩 Exemplo de Objeto JSON (`jogadores.json`)

```json
[
  {
    "id": 1,
    "nome": "Matheus Muniz",
    "posicao": "Zagueiro",
    "altura": 1.76,
    "peso": 78.0,
    "nacionalidade": "Brasileiro",
    "club": "Corinthians",
    "salario": 50000.0,
    "numerosCamisa": 3,
    "golsMarcados": 4,
    "status": "Ativo"
  }
]
```

---

## ⚙️ Como Executar o Projeto

### 1️⃣ Clonar o repositório

```bash
git clone https://github.com/Matheus003/projeto-api-Jogadores
cd projeto-api-Jogadores
```

### 2️⃣ Compilar o projeto

```bash
mvn clean install
```

### 3️⃣ Rodar o servidor

```bash
mvn spring-boot:run
```

A aplicação será iniciada em:

👉 **http://localhost:8080**

---

## 🧪 Testando os Endpoints

Você pode usar **Postman**, **Insomnia** ou **curl** para testar a API.

### ➤ Listar todos os jogadores
```bash
GET http://localhost:8080/api/v1/jogadores
```

### ➤ Buscar jogador por ID
```bash
GET http://localhost:8080/api/v1/jogadores/1
```

### ➤ Adicionar novo jogador
```bash
POST http://localhost:8080/api/v1/jogadores
Content-Type: application/json

{
  "nome": "Rafael Silva",
  "posicao": "Atacante",
  "altura": 1.82,
  "peso": 79.5,
  "nacionalidade": "Brasileiro",
  "club": "Palmeiras",
  "salario": 80000.0,
  "numerosCamisa": 9,
  "golsMarcados": 15,
  "status": "Ativo"
}
```

### ➤ Atualizar jogador
```bash
PUT http://localhost:8080/api/v1/jogadores/1
Content-Type: application/json

{
  "nome": "Matheus Muniz",
  "posicao": "Zagueiro",
  "altura": 1.77,
  "peso": 77.0,
  "nacionalidade": "Brasileiro",
  "club": "Corinthians",
  "salario": 55000.0,
  "numerosCamisa": 3,
  "golsMarcados": 5,
  "status": "Ativo"
}
```

### ➤ Deletar jogador
```bash
DELETE http://localhost:8080/api/v1/jogadores/1
```

---

## 🧰 Dica de Desenvolvimento

- O JSON de jogadores é carregado automaticamente ao iniciar o projeto (`data/jogadores.json`);
- Todas as rotas estão liberadas com `@CrossOrigin(origins = "*")`, permitindo integração com **front-ends React, Angular ou Vue**;
- A API é facilmente expansível — você pode adicionar persistência com **Spring Data JPA** ou **MongoDB** futuramente.

---

## 🧑‍💻 Autor

**Matheus Muniz**  
📍 Desenvolvedor Java & Spring Boot  
💼 Projeto acadêmico - Faculdade Fecaf  
🔗 [GitHub](https://github.com/Matheus003) | [LinkedIn](https://www.linkedin.com/in/matheus-rafaldini-0629962ab/
)

---

## 📜 Licença

Este projeto é de uso **educacional e livre**.  
Sinta-se à vontade para usar, modificar e contribuir! 🚀
