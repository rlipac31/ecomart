package richardLipa.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/generador")
public class GeneradorProductosController {
    private final ChatClient chatClient;

    public GeneradorProductosController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }


    @GetMapping
    String generation(String userInput) {
        var pregunta = "dame 5 productos ecologicos";

        try {
            return this.chatClient.prompt()
                    .user(pregunta)
                    .call()
                    .content();
        } catch (Exception e) {
            // Imprime el error para ver qué está sucediendo
            e.printStackTrace();
            return "Error al llamar a la API: " + e.getMessage();
        }

    }
}



