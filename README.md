# TP 13 · Gestion de comptes avec SOAP

Projet Maven sous Java 17 avec Spring Boot, Apache CXF, JPA et H2 en mémoire.
Démarrer l’application avec `mvn spring-boot:run`. La base est réinitialisée
au redémarrage.

## Service BanqueWS

Importer le WSDL `http://localhost:8082/services/ws?wsdl` dans un projet SOAP
de SoapUI pour obtenir les requêtes des quatre opérations.

| Opération | Résultat |
|---|---|
| `getComptes()` | Liste des comptes triés par ID |
| `getCompteById(id)` | Compte correspondant, ou réponse vide |
| `createCompte(solde, type)` | Nouveau compte avec sa date de création |
| `deleteCompte(id)` | `true` si le compte a été supprimé, `false` si l’ID est absent |

Le type peut être `COURANT` ou `EPARGNE`. Pour consulter les données,
ouvrir `http://localhost:8082/h2-console` et utiliser l’URL JDBC
`jdbc:h2:mem:testdb`, l’utilisateur `sa` et un mot de passe vide.
