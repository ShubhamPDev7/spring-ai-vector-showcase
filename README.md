# Vibe Matcher: Semantic Search with PGVector and Spring AI

A Spring Boot backend application demonstrating modern vector database integrations using **Spring AI**. This project showcases how to move beyond traditional keyword searches by utilizing AI embeddings and mathematical cosine similarity to match a user's "vibe" to a dataset of songs.

## 🚀 Tech Stack
* **Framework:** Java 21 / Spring Boot 3.2+
* **AI Orchestration:** Spring AI
* **Database:** PostgreSQL with `pgvector` extension
* **Embeddings:** Local Ollama (`nomic-embed-text`)

## 🧠 Core Architecture

This project implements a Retrieval-Augmented Data flow:
1. **Data Ingestion:** A `CommandLineRunner` automatically executes on startup to ingest song lyrics and metadata (title, genre).
2. **Vectorization:** The lyrics are sent to a local Ollama model to be converted into 768-dimensional numerical vectors (embeddings).
3. **Vector Storage:** These embeddings are stored in a local PostgreSQL database using the `pgvector` extension.
4. **Semantic Search:** When a user queries the `/match-vibe` endpoint with a feeling (e.g., "I feel sad"), the text is embedded and compared against the database using Cosine Similarity to find the closest mathematical match, filtered dynamically by metadata.

## 🛠️ Local Setup Instructions

### 1. Start the PGVector Database
Ensure Docker is installed, then spin up the vector-enabled PostgreSQL container. *(Note: Running on port 5433 to avoid conflicts with standard local Postgres installations).*
```bash
docker run -d --name pgvector-db -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5433:5432 pgvector/pgvector:pg16
```
### 2. Start Local Ollama (For Embeddings)
Ensure Ollama is installed and running on your machine, then pull the required local embedding model:

Bash
ollama run nomic-embed-text
### 3. Application Properties
Ensure your src/main/resources/application.yml is configured to point to the correct database port and Ollama model:

````
YAML
spring:
  datasource:
    url: jdbc:postgresql://localhost:5433/postgres
    username: ${USERNAME}
    password: ${PASSWORD}
  ai:
    ollama:
      embedding:
        options:
          model: nomic-embed-text
    vectorstore:
      pgvector:
        initialize-schema: true
        dimensions: 768
````
### 4. Run & Test
Run the Spring Boot application. The application will automatically build the database schema and ingest the vectors.

Test the endpoint via your browser or Postman:

HTTP
````
GET http://localhost:8080/match-vibe?feeling=I am feeling sad and want to give up
````
Expected Response:

JSON
````
[
  "Fix You"
]
````
***
