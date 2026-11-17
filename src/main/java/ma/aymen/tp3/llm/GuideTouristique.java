package ma.aymen.tp3.llm;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
public interface GuideTouristique {
    @SystemMessage("Tu es un guide touristique. Reponds uniquement avec un JSON valide, sans Markdown. Indique les principaux endroits a visiter et le prix moyen d'un repas dans la devise locale. La reponse suit exactement : {\"ville_ou_pays\":\"nom\",\"endroits_a_visiter\":[\"lieu 1\",\"lieu 2\"],\"prix_moyen_repas\":\"prix devise\"}. Respecte le nombre de lieux demande.")
    String places(@UserMessage String demande);
}
