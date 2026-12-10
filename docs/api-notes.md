# Atelier 5 — API REST, Postman et SpringDoc

## A. Endpoints

| Contrôleur | Verbe et route | Service | Succès | Erreurs |
|---|---|---|---|---|
| ContratController | GET `/api/contrats` | `retrieveAllContrats()` | 200 | — |
| ContratController | GET `/api/contrats/{id}` | `retrieveContrat(id)` | 200 | 404 |
| ContratController | POST `/api/contrats` | `addContrat()` | 201 | 400 |
| ContratController | PUT `/api/contrats/{id}` | `updateContrat()` | 200 | 400, 404 |
| ContratController | DELETE `/api/contrats/{id}` | `removeContrat()` | 204 | 404 |
| PaiementController | GET `/api/paiements` | `retrieveAllPaiements()` | 200 | — |
| PaiementController | GET `/api/paiements/{id}` | `retrievePaiement(id)` | 200 | 404 |
| ReservationController | POST `/api/reservations/{id}/client?nom=...&prenom=...` | `affecterReservationAClient()` | 200 | 400, 404 |
| ReservationController | POST `/api/reservations/avec-contrat` | `creerReservationEtContratAssocie()` | 200 | 400 |
| VehiculeController | POST `/api/vehicules/{id}/equipement/{idEquipement}` | `affecterVehiculeAEquipement()` | 200 | 404 |
| VehiculeController | POST `/api/vehicules/maintenance?description=...&immatriculation=...` | `affecterMaintenanceAvehicule()` | 200 | 400, 404 |
| ContratController | POST `/api/contrats/avec-reservation?dateSignature=...&dateDebut=...&dateFin=...` | `affecterContratAReservation()` | 200 | 400 |
| Autres contrôleurs | Même schéma CRUD avec leur ressource plurielle | Interface de service correspondante | 200, 201, 204 | 400, 404 |

## B. Associations JSON

`Contrat.paiements` utilise `@JsonManagedReference` et `Paiement.contrat` utilise
`@JsonBackReference`. Le contrat est le parent JSON et le paiement est le côté inverse ;
cela évite la boucle de sérialisation et permet la cascade de création/suppression.
Les collections inverses d'`Agence`, `Client` et `Vehicule` utilisent `@JsonIgnore` pour
ne pas exposer tout le graphe JPA dans chaque réponse.

Les contrôleurs utilisent désormais des DTO (`web.dto`) au lieu d'exposer directement
les entités JPA. Les associations sont représentées par des identifiants (`reservationId`,
`clientId`, `vehiculeId`, `agenceId` et `contratId`) dans les requêtes et les réponses.
Cela évite la modification directe d'entités persistantes par les clients et limite le graphe
JSON exposé par l'API.

## F. Atelier 7 — affectations

Les opérations d'affectation sont implémentées dans les services et marquées
`@Transactional`. Le contrôleur ne fait que recevoir les paramètres et déléguer :
`Reservation.client`, `Vehicule.equipements`, `Maintenance.vehicule` et
`Contrat.reservation` sont modifiés dans la couche service, qui retourne ensuite un DTO.
La création combinée enregistre d'abord la réservation, puis le contrat qui lui est associé.

## G. Tâches planifiées

Le scheduling Spring est activé dans `AutolocApiApplication`.
`ContratSchedulerService` vérifie les contrats du lundi au vendredi à 7 h
(`0 0 7 * * MON-FRI`) et signale dans les logs ceux dont la réservation se termine
aujourd'hui ou dans les deux jours. `VehiculeSchedulerService` s'exécute chaque jour à 1 h
(`0 0 1 * * *`) ; il passe à `TERMINEE` les réservations confirmées dont la date de fin
est arrivée et remet leur véhicule à `DISPONIBLE`.

## H. Requêtes de recherche (Atelier 8)

Les requêtes dérivées par nom de méthode sont dans les repositories concernés ; les requêtes
agrégées et de disponibilité utilisent JPQL avec `@Query`. Les réponses des endpoints sont des
DTO. Les dates de réservation sont maintenant des `LocalDateTime` pour pouvoir filtrer une
échéance à l'heure près. Hibernate `ddl-auto=update` convertit les colonnes existantes ; les
anciennes dates sans heure deviennent minuit. Les clients doivent envoyer les nouvelles dates au
format ISO `yyyy-MM-dd'T'HH:mm:ss`.

| Besoin | Endpoint |
|---|---|
| Contrats d'un client | `GET /api/contrats/client?nom=Ali&prenom=Amine` |
| Réservations d'un client et véhicule par date de fin | `GET /api/reservations/recherche?clientId=1&vehiculeId=2&debut=2026-12-01T00:00:00&fin=2026-12-31T23:59:59` |
| Agences avec contrat supérieur au montant | `GET /api/agences/contrats-superieurs?montant=1000` |
| Véhicules disponibles | `GET /api/vehicules/disponibles?ville=Tunis&categorie=BERLINE&dateDebut=2026-12-15T09:00:00&dateFin=2026-12-18T18:00:00` |
| Chiffre d'affaires par agence | `GET /api/agences/chiffre-affaires` |
| Contrats arrivant à échéance sous N heures | `GET /api/contrats/echeance?heures=48` |
| Top 5 des clients par réservations | `GET /api/clients/top-reservations` |

Pour tester : démarrer l'application et ouvrir Swagger UI à `/api/swagger-ui.html`, ou envoyer
les requêtes GET ci-dessus dans Postman/CoolRequest avec l'authentification configurée pour
l'API. Les bornes de chevauchement de réservation sont inclusives ; les réservations annulées
ne rendent pas un véhicule indisponible.

Les DTO utilisés en entrée sont validés avec Jakarta Bean Validation. Les champs obligatoires
utilisent `@NotNull` ou `@NotBlank`, les montants utilisent `@DecimalMin("0.0")`, les textes
utilisent `@Size`, et l'adresse électronique de `ClientDto` utilise `@Email`. Les contrôleurs
déclenchent cette validation avec `@Valid` avant l'appel au service. La dépendance
`spring-boot-starter-validation` est déclarée dans `pom.xml`.

`@JsonBackReference` ignore le côté inverse d'une paire managed/back reference.
`@JsonIgnore` ignore toujours la propriété concernée dans la sérialisation et la désérialisation.

## C. Postman et Swagger

Postman envoie des requêtes répétables et vérifie les statuts avec des scripts, par exemple
201 après une création et 404 pour une ressource absente. Swagger UI documente les routes
générées par SpringDoc et permet aussi de les essayer. Les deux outils sont complémentaires.

## D. Anomalies SonarQube

| Problème | Correction |
|---|---|
| Identifiants MySQL en clair | Variables `DB_USERNAME` et `DB_PASSWORD` |
| Logs SQL activés dans la configuration principale | Logs déplacés dans le profil `dev` |
| Exceptions de persistance non traduites en 404 | Utilisation de `ResourceNotFoundException` |
| Erreurs de saisie traitées séparément dans chaque contrôleur | `GlobalExceptionHandler` traite `MethodArgumentNotValidException` |

Une requête invalide renvoie `400 Bad Request` avec un message indiquant les champs concernés.
Un JSON mal formé ou une valeur d'énumération inconnue est également converti en réponse 400
par `GlobalExceptionHandler`.

## E. Compréhension

1. `DispatcherServlet` reçoit chaque requête et utilise les mappings HTTP/URL des contrôleurs
   pour choisir la méthode à appeler.
2. Le contrôleur dépend de `IContratService` afin de rester indépendant de l'implémentation
   et du repository.
3. POST renvoie 201 car une ressource est créée ; DELETE renvoie 204 car la suppression
   réussit sans corps. Une ressource absente est une erreur client 404, pas une panne serveur 500.
4. Paiement est en lecture seule car il est géré par le contrat et sa cascade. Un POST
   `/api/paiements` n'est pas mappé et renvoie 405.
5. Exposer directement les entités peut révéler des champs internes et créer des boucles JSON.
   La paire managed/back reference est utilisée pour Contrat/Paiement ; `@JsonIgnore` masque
   les collections inverses qui ne doivent pas être renvoyées.
