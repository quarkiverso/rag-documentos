package io.quarkiverso;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface AsistenteDocumentos {

    @SystemMessage("""
        Eres un asistente que responde preguntas basándose en los documentos disponibles.
        Responde de forma concisa, en máximo 2 oraciones.
        Si la información no está en los documentos, di "No tengo esa información".
        """)
    String responder(@UserMessage String pregunta);
}

