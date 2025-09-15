# Techno Web serveur

---

Rendu fin mai sur Moodle<br>
Seule ou en binôme<br>
Rapport (contenant ce qui c'est bien passer et moins bien passer + explication des divergences avec le TP1)

## JSK

serveur JavaSpark -> pas besoin de gerer les https <br>
FreeMarker -> injecter automatiquement des objet java dans une page HTML

Le fichier d'aide

## Liste des pages

- Liste des immeubles
- Liste des appartements d'un Proprietaire / Locataire
- Detail d'un appartement / immeuble / syndicat
- Fiche "identite"
- Connection / inscription
- Contact

## Première partie : Définir vos URIs

### Fenetre d'affichage

| URIs                      | description                                        | Requete SQL                                  |
|---------------------------|----------------------------------------------------|----------------------------------------------|
| GET /                     | liste des immeubles                                | ```SELECT * FROM Immeuble ORDER BY id ACS``` | 
| GET /liste/appart         | liste des appartements                             |                                              |
| GET /appart/id-appart     | Detail sur un appart                               |                                              |
| GET /personne/id-personne | Detail sur une personne                            |                                              |
| GET /immeuble/id-immeuble | Detail sur un immeuble                             |                                              |
| GET /syndc/id-syndic      | Detail sur un syndicat                             |                                              |
| GET /connexion            | Formulaire de connexion                            |                                              |
| GET /inscription          | Formulaire d'inscription                           |                                              |
| GET /contact/id-appart    | Information sur les contacts lier a un appartement |                                              |

### Fenetre de Modification

| URIs                                                | description                       | Requete SQL |
|-----------------------------------------------------|-----------------------------------|-------------|
| POST /                                              | Ajout d'un nouvelle immeuble      |             |
| POST /liste/appart                                  | Ajout d'un nouveau appartement    |             |
| GET /appart/id-appart/delete                        | Supprimer un immeuble             |             |
| GET /immeuble/id-immeuble/delete                    | Supprimer un appartement          |             |
| POST /appart/id-appart/achat                        | Acheter un appartement            |             |
| GET /appart/id-appart/vendre                        | Vendre un appartement             |             |
| GET /appart/id-appart/rompre                        | Rompre le bail                    |             |
| POST /appart/id-appart/signer                       | Signer un bail                    |             |
| POST /syndic/id-syndic/nouveau-referent/id-personne | Modifier le referent du syndicat  |             |
| POST /appart/id-appart/nouveau-syndic/id-syndic     | Changer le syndicat de l'immeuble |             |

## Codage