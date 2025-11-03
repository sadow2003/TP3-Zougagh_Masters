package ma.emsi.zougagh.tp3_zougagh_m.Llm;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

// This annotation makes this class a CDI bean
@ApplicationScoped
public class LlmClient {
    private ChatMemory chatMemory;

    // This annotation tells CDI that this method *produces* a bean
    @Produces
    public GuideTouristique createGuide() {

        // 1. Get your API Key
        String apiKey = System.getenv("TP2_ZougaghMounsif");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("La variable d'environnement GOOGLE_API_KEY n'est pas définie.");
        }

        // 2. Build the Model
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash") // ou un autre modèle
                .build();
        this.chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        // 3. Create and return the service
        // CDI will see this and be able to inject it
        return AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }
}