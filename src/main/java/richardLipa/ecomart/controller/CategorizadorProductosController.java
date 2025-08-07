package richardLipa.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categorizar")
public class CategorizadorProductosController {
    private final ChatClient chatClient;

    public CategorizadorProductosController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }


    @GetMapping
    String categorizarProductos(String producto) {
        var instrucion = "tu eres  quien categoriza el producto";

        try {
            return this.chatClient.prompt()
                    .system(instrucion)
                    .user(producto)
                    .options(ChatOptions.builder().temperature(0.9).build())
                    .call()
                    .content();
        } catch (Exception e) {
            // Imprime el error para ver qué está sucediendo
            e.printStackTrace();
            return "Error al llamar a la API: " + e.getMessage();
        }

    }
}



