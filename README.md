
#  API de gestion des commandes

Cette application est une API REST développée avec Spring Boot. Elle permet de gérer des clients, des produits, des commandes et leurs lignes de commande associées.



##  Fonctionnalités

- Gestion des clients : Créer, consulter, modifier et supprimer des clients (CRUD)
- Gestion des produits : Créer, consulter, modifier et supprimer des produits (CRUD)
- Gestion des commandes : Créer, consulter, modifier et supprimer des commandes (CRUD)
- Lignes de commande : Associer des produits à une commande avec prix et quantité dans `order_details`
- Documentation interactive : Tester et explorer l'API via Swagger UI



##  Modèle de données

- Un Client peut passer plusieurs Commandes.
- Une Commande appartient à un seul Client.
- Une Commande contient une ou plusieurs Lignes de commande (`order_details`).
- Chaque Ligne de commande fait référence à un Produit.

&gt; Remarque : La quantité et le prix d'achat sont enregistrés dans `order_details` pour conserver l'historique des prix lors des commandes.



## Technologies utilisées

- Java : 17
- Framework : Spring Boot 3.x
- Persistance : Spring Data JPA / Hibernate
- Base de données : MySQL
- Gestionnaire de dépendances : Maven
- Utilitaire : Lombok
- Documentation API : Springdoc OpenAPI / Swagger UI



##  Configuration et Installation

1. Base de données :
   Créez la base de données MySQL `testPO` avant de démarrer l’application :
   ```sql
   CREATE DATABASE testPO;



1. Configuration (src/main/resources/application.properties):


spring.datasource.username=root
spring.datasource.password=
spring.datasource.url=jdbc:mysql://localhost:3306/testPO?useSSL=false&amp;serverTimezone=UTC
spring.jpa.hibernate.ddl-auto=update
server.port=8000



##  Démarrage de l'application

1. Ouvrez le projet dans votre IDE (IntelliJ / VS Code).
2. Effectuez un Reload Maven pour télécharger l'ensemble des dépendances.
3. Lancez la classe principale `CoursApplication`.

L'API est accessible à l'adresse : http://localhost:8000 La documentation interactive Swagger est accessible à l'adresse : http://localhost:8000/swagger-ui/index.html


##  Endpoints de l'API

Tous les endpoints prennent en charge les opérations standard GET, POST, PUT et DELETE.

| Ressource              | URL                     |
| ---------------------- | ----------------------- |
| **Clients**            | `/api/v1/clients`       |
| **Produits**           | `/api/v1/products`      |
| **Commandes**          | `/api/v1/commandes`     |
| **Lignes de commande** | `/api/v1/order-details` |

*Exemple : Pour consulter ou modifier un client spécifique, ajoutez son identifiant à l'URL :/api/v1/clients/1



