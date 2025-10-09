# Bank Account Microservice

Ce projet reprend la démarche présentée dans les vidéos données en consigne afin de créer un micro-service Spring Boot permettant de gérer des comptes bancaires.

## Fonctionnalités principales

1. **Spring Boot & dépendances** : Projet Maven Spring Boot avec Web, Spring Data JPA, H2, Lombok, Spring Data REST, Spring GraphQL et SpringDoc OpenAPI.
2. **Entité `Compte`** : Gestion des comptes bancaires avec type, solde, statut et date de création.
3. **Spring Data JPA** : Repository `CompteRepository` exposé également via Spring Data REST avec une projection partielle.
4. **Tests DAO & service** : Tests unitaires pour valider les opérations JPA et la couche service.
5. **API RESTful** : Contrôleur `CompteRestController` pour les opérations CRUD, avec gestion des erreurs et validation.
6. **Swagger / OpenAPI** : Documentation générée automatiquement via SpringDoc, disponible sur `/swagger-ui.html` après démarrage de l'application.
7. **Spring Data REST** : Endpoints HAL automatiques avec projections et recherche par type (`/comptes/search/byType?type=COURANT`).
8. **DTOs & Mapper** : DTOs de requête et réponse avec un mapper centralisé.
9. **Couche service** : `CompteService` et son implémentation pour isoler la logique métier.
10. **GraphQL** : API GraphQL (queries/mutations) définie dans `src/main/resources/graphql/comptes.graphqls`.

## Exécution

```bash
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080` avec une base de données en mémoire (H2). L'interface H2 est accessible via `/h2-console`.

## Via Docker

Construire et lancer le service avec Docker Compose :

```bash
docker compose up --build
```

L'application sera accessible sur `http://localhost:8080`.

## Tests

```bash
mvn test
```

> Selon votre environnement, Maven peut nécessiter l'accès à Maven Central pour télécharger les dépendances.
