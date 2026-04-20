# SimpleAPI 🚀

Uma API de ultra-baixa latência desenvolvida com **Java 25**, baseada no ecossistema **Project Reactor** e **Netty**, compilada nativamente com **GraalVM 25**.

A `SimpleAPI` foi projetada para ser executada em ambientes de missão crítica (Kubernetes), oferecendo um footprint de memória extremamente reduzido e tempo de inicialização (startup) instantâneo.

## 🛠 Tecnologias

* **Java 25** (Utilizando Virtual Threads e as últimas JEPs de performance).
* **GraalVM 25** (Native Image para compilação estática).
* **Reactor Netty** (Servidor HTTP não-bloqueante).
* **Logback** (Configuração programática em Java para evitar overhead de XML).

---

## 🚀 Endpoints da API

A API trabalha exclusivamente com payloads codificados em **Base64** para garantir a integridade dos dados trafegados.

### 1. Greet (GET)
Retorna uma saudação personalizada.
* **URL:** `/greet/{name}`
* **Método:** `GET`
* **Parâmetro:** `{name}` deve ser uma String em **Base64**.
* **Exemplo:** `/greet/R2VtaW5p` (Saudação para "Gemini")

### 2. Echo (POST)
Retorna exatamente o payload recebido.
* **URL:** `/echo`
* **Método:** `POST`
* **Body:** Plain Text em **Base64**.

### 3. CEP (GET)
Retorna informacoes sobre o cep informado.
* **URL:** `/cep/{cep}`
* **Método:** `GET`
* **Body:** Informa o endereço do CEP.
---

## 🩺 Monitoramento (Observability)

A aplicação expõe uma porta dedicada (`8081`) para saúde e métricas, isolando o tráfego de gerenciamento do tráfego de negócio.

| Endpoint   | Descrição                                      | Formato             |
|------------|------------------------------------------------|---------------------|
| `/health`  | Liveness/Readiness Probe para Kubernetes.      | JSON                |
| `/metrics` | Métricas de JVM e Threads (Padrão Prometheus). | Prometheus Text 0.0.4 |

---

## 📦 Compilação Nativa (GraalVM)

Para gerar o executável nativo, utilize o comando abaixo:

```bash
mvn -Pnative native:compile