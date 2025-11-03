package ma.emsi.zougagh.tp3_zougagh_m.Llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {

    @SystemMessage("""
        Tu es un guide touristique expert.
        Pour le lieu suivant (ville ou pays), donne-moi les 2 principaux endroits à visiter
        ainsi que le prix moyen d'un repas dans la devise locale.

        Ta réponse DOIT être UNIQUEMENT au format JSON suivant, sans aucun autre texte.
        N'utilise pas Markdown.

        {
          "ville_ou_pays": "nom de la ville ou du pays",
          "endroits_a_visiter": ["endroit 1", "endroit 2"],
          "prix_moyen_repas": "<prix> <devise du pays>"
        }
        """)
    String obtenirInfos(String lieu);
}