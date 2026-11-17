# TP 3 — API REST de guide touristique

Projet Jakarta EE 11 pour Payara 7. L'endpoint `GET /api/guide/lieu/{ville_ou_pays}` appelle Gemini avec LangChain4j et retourne le JSON demandé : nom, liste des endroits et prix moyen d'un repas. Le paramètre `?nb=4` règle le nombre de lieux (bonus), avec une valeur par défaut de 2.

Exemple après déploiement : `/tp3-guide-touristique-aymen/api/guide/lieu/Maroc?nb=4`. Définir `GEMINI_KEY` dans l'environnement du serveur Payara. Les réponses sont générées par le modèle et doivent être traitées comme des estimations.
