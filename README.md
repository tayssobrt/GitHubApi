# GitHub User API

API REST desenvolvida em Spring Boot para consulta de usuários do GitHub, consumindo a [API pública do GitHub](https://api.github.com).

---

## 🚀 Tecnologias

- Java 17
- Spring Boot
- Spring Web (RestTemplate)
- Lombok

---

## 📁 Estrutura do Projeto

```
src/main/java/com/GitHubApi/GitHubApi/
├── config/
│   └── RestTemplateConfig.java
├── dto/
│   └── GitUserDTO.java
├── service/
│   └── GitUserService.java
├── controller/
│   └── GitUserController.java
└── GitHubApiApplication.java
```

---

## ▶️ Como executar

```bash
# Clone o repositório
git clone https://github.com/tayssobrt/GitHubApi.git

# Acesse a pasta
cd githubapi

# Execute o projeto
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

---

## 📡 Endpoints

### Buscar usuário pelo username

```
GET /usuarios/{username}
```

**Exemplo:**
```
GET http://localhost:8080/usuarios/torvalds
```

**Resposta:**
```json
{
  "login": "torvalds",
  "name": "Linus Torvalds",
  "public_repos": 8,
  "followers": 230000,
  "location": "Portland, OR",
  "bio": "Linux kernel developer"
}
```

---

## ⚠️ Erros possíveis

| Status | Motivo |
|--------|--------|
| `400` | Username inválido ou não informado |
| `404` | Usuário não encontrado no GitHub |
| `500` | Erro ao consultar a API do GitHub |

---

## 📌 Observações

- Não requer autenticação para consultas básicas
- A API utiliza a [GitHub REST API](https://api.github.com) como fonte de dados
- Campos retornados: `login`, `name`, `public_repos`, `followers`, `location`, `bio`
