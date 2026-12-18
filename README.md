# Activité pratique n°1 — Gestion de comptes bancaires

Le microservice Spring Boot gère des comptes courants et d'épargne. H2 contient deux exemples fictifs au démarrage.

## Lancer et tester

Utiliser Java 21. Depuis ce dépôt, lancer Maven avec `./mvnw spring-boot:run` ou `.\mvnw.cmd spring-boot:run` sous Windows. Le port est 8081. Exécuter `./mvnw test` pour tester le DAO, le CRUD REST, les projections, OpenAPI et GraphQL.

| Interface | URL |
|---|---|
| CRUD REST | http://localhost:8081/bankAccounts |
| Swagger UI | http://localhost:8081/swagger-ui/index.html |
| OpenAPI | http://localhost:8081/v3/api-docs |
| Spring Data REST avec projection | http://localhost:8081/data/accounts?projection=summary |
| GraphiQL | http://localhost:8081/graphiql |
| GraphQL | http://localhost:8081/graphql |

Le fichier `accounts.http` contient des requêtes à exécuter dans un client REST. Le CRUD REST et GraphQL utilisent le même service et les mêmes DTOs. Le service contrôle le montant, le code devise et le type. L'interface Spring Data REST expose les lectures et la projection `summary`.

La base de démonstration en mémoire est réinitialisée au redémarrage.
