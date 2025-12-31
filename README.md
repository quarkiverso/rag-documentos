# RAG Documentos

Proyecto de ejemplo para el artículo de [RAG en Quarkus: un asistente que responde sobre tus documentos](https://quarkiverso.io/inteligencia-artificial/rag-quarkus-langchain4j/) sobre RAG con LangChain4j.

## ¿Qué demuestra?

Cómo crear un asistente que responde basándose en tus propios documentos usando RAG.

## Agregar documentos

Coloca archivos `.txt` o `.pdf` en:

```
src/main/resources/documentos/
```

El proyecto incluye una receta como ejemplo.

## Requisitos

- Java 17+
- Podman o Docker

## Ejecutar

```bash
quarkus dev
```