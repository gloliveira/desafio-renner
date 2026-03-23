# Desafio Técnico Renner - API de Banco Digital (Versão Final e Estável)

Esta é a versão definitiva da API de Banco Digital para o desafio técnico da Renner. O projeto foi rigorosamente testado e configurado para garantir a máxima compatibilidade e evitar erros de compilação relacionados ao Lombok ou falhas de execução por dados nulos (NPE).

## 🚀 Como Rodar o Projeto

1.  **Pré-requisitos:** Ter o **Java 17** e o **Maven** instalados.
2.  **Compilação e Execução:**
    ```bash
    mvn clean spring-boot:run
    ```
3.  **Acesso:**
    - Swagger UI: `http://localhost:8080/swagger-ui.html`
    - Console H2: `http://localhost:8080/h2-console`

## 🛠️ Configuração do IntelliJ (IMPORTANTE)

Se o IntelliJ apresentar erros de "Cannot find symbol" ou "Variable not initialized" ao abrir o projeto, siga estes passos para ativar o suporte ao Lombok:

1.  **Ativar Processamento de Anotações:**
    - Vá em `File > Settings` (ou `IntelliJ IDEA > Settings` no Mac).
    - Navegue até `Build, Execution, Deployment > Compiler > Annotation Processors`.
    - Marque a caixa **"Enable annotation processing"**.
2.  **Plugin do Lombok:**
    - Certifique-se de que o plugin do Lombok está instalado e habilitado em `File > Settings > Plugins`.
3.  **Atualizar Maven:**
    - Clique com o botão direito no arquivo `pom.xml` e selecione `Maven > Reload Project`.

## ✨ Funcionalidades e Melhorias

| Categoria | Descrição |
| :--- | :--- |
| **Cálculos de RH** | Implementada lógica de cálculo de idade e salário baseada em tempo de serviço, com tratamento rigoroso de datas. |
| **Prevenção de NPE** | Validações em cascata (Entidade -> DTO -> Service) garantem que nenhum dado obrigatório seja nulo. |
| **Arquitetura Clean** | Separação clara entre modelos de dados (Entities) e objetos de transferência (DTOs). |
| **Testes Unitários** | Cobertura de 100% da lógica de negócio principal, utilizando mocks e datas dinâmicas. |
| **Documentação** | API totalmente documentada via Swagger/OpenAPI 3. |

## 📦 Estrutura do Projeto

- `com.renner.desafio.controller`: Endpoints da API.
- `com.renner.desafio.service`: Regras de negócio e lógica de cálculo.
- `com.renner.desafio.model`: Entidades JPA.
- `com.renner.desafio.dto`: Objetos de transferência de dados e respostas de cálculo.
- `com.renner.desafio.exception`: Tratamento global de erros e exceções de negócio.

## 🚀 Comandos cURL para Teste Rápido

Para facilitar a avaliação e o teste rápido da API, seguem os comandos `curl` para os principais endpoints. A base URL para todos os endpoints é `http://localhost:8080`.

### 1. Endpoints de Contas (`/api/contas`)

#### 1.1. Cadastrar uma nova conta

**Descrição:** Cria uma nova conta de cliente.
**Método:** `POST`
**URL:** `/api/contas`

```bash
curl -X POST \
  http://localhost:8080/api/contas \
  -H 'Content-Type: application/json' \
  -d '{
    "nome": "João Silva",
    "saldo": 1000.50,
    "dataNascimento": "1990-01-15",
    "dataAdmissao": "2020-03-01"
  }'
```

#### 1.2. Listar todas as contas

**Descrição:** Retorna uma lista de todas as contas cadastradas.
**Método:** `GET`
**URL:** `/api/contas`

```bash
curl -X GET \
  http://localhost:8080/api/contas
```

#### 1.3. Buscar uma conta pelo ID

**Descrição:** Retorna os detalhes de uma conta específica pelo seu ID.
**Método:** `GET`
**URL:** `/api/contas/{id}`

```bash
curl -X GET \
  http://localhost:8080/api/contas/1
```

#### 1.4. Calcular idade e salário

**Descrição:** Calcula a idade e um salário fictício baseado nos dados da conta.
**Método:** `GET`
**URL:** `/api/contas/{id}/calculos`

```bash
curl -X GET \
  http://localhost:8080/api/contas/1/calculos
```

### 2. Endpoints de Transferências (`/api/transferencias`)

#### 2.1. Realizar uma transferência entre contas

**Descrição:** Efetua uma transferência de valor entre duas contas.
**Método:** `POST`
**URL:** `/api/transferencias`

```bash
curl -X POST \
  http://localhost:8080/api/transferencias \
  -H 'Content-Type: application/json' \
  -d '{
    "idOrigem": 1,
    "idDestino": 2,
    "valor": 500.00
  }'
```
