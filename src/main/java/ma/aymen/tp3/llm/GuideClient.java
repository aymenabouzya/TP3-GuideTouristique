package ma.aymen.tp3.llm;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.annotation.PostConstruct;
@ApplicationScoped
public class GuideClient {
    private GuideTouristique assistant;
    @PostConstruct void init() {
        String key=System.getenv("GEMINI_KEY");
        if(key==null||key.isBlank()) throw new IllegalStateException("Configurez GEMINI_KEY dans Payara.");
        var model=GoogleGenAiChatModel.builder().apiKey(key).modelName("gemini-2.5-flash").temperature(0.3)
                .responseFormat(ResponseFormat.JSON).build();
        assistant=AiServices.builder(GuideTouristique.class).chatModel(model).build();
    }
    public String places(String place,int count){return assistant.places("Lieu : "+place+". Donne exactement "+count+" lieux.");}
}
