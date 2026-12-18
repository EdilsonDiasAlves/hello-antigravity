# Hello Antigravity

Projeto simples em **Spring Boot** com **Kotlin**, **Gradle Wrapper (`gradlew`)** e **Swagger (OpenAPI)**, configurado para iniciar na porta `8021` e expor uma rota `GET` que retorna `{ "text": "hello antigravity" }`.

## Especificações

- **Linguagem:** Kotlin `2.4.10`
- **Java (Runtime):** `26.0.2` (compilado com `sourceCompatibility` / `targetCompatibility` / `JvmTarget.JVM_21`)
- **Framework:** Spring Boot `4.2.0`
  - `spring-boot-starter-web`
  - `jackson-module-kotlin`
  - `kotlin-reflect`
  - `spring-boot-starter-test` + `spring-boot-starter-webmvc-test` + `kotlin-test-junit5`
- **Documentação / Swagger:** `springdoc-openapi-starter-webmvc-ui:3.3.0`
- **Gerenciador de pacotes / Build:** Gradle `9.6.0` (via `./gradlew`) com `io.spring.dependency-management:1.1.7`
- **Porta da aplicação:** `8021` (configurada em `src/main/resources/application.properties`)

## Estrutura do Projeto

- `build.gradle.kts` — Dependências, plugins do Kotlin/Spring Boot e alvo JVM `21`
- `settings.gradle.kts` — Nome do projeto (`hello-antigravity`)
- `src/main/resources/application.properties` — Configuração da porta (`server.port=8021`)
- `src/main/kotlin/com/example/helloantigravity/HelloAntigravityApplication.kt` — Ponto de entrada e metadados OpenAPI
- `src/main/kotlin/com/example/helloantigravity/HelloController.kt` — Controller REST com a rota `GET /hello` e `GreetingResponse`
- `src/test/kotlin/com/example/helloantigravity/HelloControllerTest.kt` — Testes automatizados com `MockMvc`

## Como Iniciar o Projeto

No diretório raiz do projeto (`/home/edilson/workspace/hello-antigravity`):

### 1. Executar em modo de desenvolvimento

```bash
./gradlew bootRun
```

### 2. Gerar e executar o `.jar`

```bash
./gradlew bootJar
java -jar build/libs/hello-antigravity-0.0.1-SNAPSHOT.jar
```

### 3. Rodar os testes

```bash
./gradlew test
```

## Endpoints Disponíveis

Com a aplicação rodando na porta `8021`:

- **Rota GET:** `http://localhost:8021/hello`
  ```bash
  curl http://localhost:8021/hello
  ```
  Resposta:
  ```json
  {"text":"hello antigravity"}
  ```
- **Swagger UI:** `http://localhost:8021/swagger-ui/index.html`
- **Especificação OpenAPI (JSON):** `http://localhost:8021/v3/api-docs`
