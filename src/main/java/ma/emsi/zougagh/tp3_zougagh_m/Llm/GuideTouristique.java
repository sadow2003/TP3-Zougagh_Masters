package ma.emsi.zougagh.tp3_zougagh_m.Llm;


// IMPORTS OBLIGATOIRES
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage; // <-- LE CHANGEMENT EST ICI
import dev.langchain4j.service.V;

public interface GuideTouristique {

    @SystemMessage("""
        Tu es un guide touristique expert.
        Pour le lieu suivant (ville ou pays), donne-moi les {{nombre}} principaux endroits à visiter
        ainsi que le prix moyen d'un repas dans la devise locale.

        Ta réponse DOIT être UNIQUEMENT au format JSON suivant, sans aucun autre texte.
        N'utilise pas Markdown.

        {
          "ville_ou_pays": "nom de la ville ou du pays",
          "endroits_a_visiter": ["endroit 1", "endroit 2", "..."],
          "prix_moyen_repas": "<prix> <devise du pays>"
        }
        """)
        // L'ANNOTATION CORRECTE EST @UserMessage
    String obtenirInfos(@UserMessage String lieu, @V("nombre") int nombre);
}