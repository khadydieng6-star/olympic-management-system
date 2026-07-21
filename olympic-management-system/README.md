# Olympic Management System

Plateforme de gestion des Jeux Olympiques développée dans le cadre de l'examen Web Services (Master 1, Semestre 2). Le projet expose les mêmes données via **deux types de web services** :

- une **API REST** pour les applications web et mobiles ;
- un **Web Service SOAP** pour le système d'information historique.

## Sommaire

- [Architecture](#architecture)
- [Technologies utilisées](#technologies-utilisées)
- [Structure du projet](#structure-du-projet)
- [Installation et lancement](#installation-et-lancement)
- [Documentation de l'API REST (Swagger)](#documentation-de-lapi-rest-swagger)
- [Endpoints REST](#endpoints-rest)
- [Web Service SOAP](#web-service-soap)
- [Collection Postman](#collection-postman)
- [Auteur](#auteur)

## Architecture

Le projet suit une architecture en couches classique :

```
Controller / Endpoint  →  Service  →  Repository  →  Base de données (MySQL)
```

- **entity** : les classes représentant les données (Athlete, Discipline, Epreuve, Resultat, Medaille)
- **repository** : accès aux données via Spring Data JPA (aucune requête SQL écrite à la main)
- **service** : logique métier (calcul des médailles, du classement par points, des statistiques)
- **controller** : expose l'API REST (JSON)
- **soap** : expose le Web Service SOAP (XML), avec sa configuration et son endpoint dédiés

Les deux types de web services (REST et SOAP) partagent les mêmes entités et le même repository pour les athlètes, garantissant une seule source de vérité pour les données.

## Technologies utilisées

| Catégorie | Technologie |
|---|---|
| Langage | Java 17 |
| Framework | Spring Boot 4.1.0 |
| API REST | Spring Web (Spring MVC) |
| Web Service SOAP | Spring Web Services (Spring-WS) |
| Accès aux données | Spring Data JPA (Hibernate) |
| Base de données | MySQL (via XAMPP) |
| Validation | Jakarta Bean Validation (`spring-boot-starter-validation`) |
| Documentation API | springdoc-openapi (Swagger UI) |
| Génération de code | Lombok |
| Build | Maven |
| Tests manuels | Postman |

## Structure du projet

```
olympic-management-system/
├── src/main/java/sn/olympic/olympicmanagementsystem/
│   ├── entity/         → Athlete, Discipline, Epreuve, Resultat, Medaille
│   ├── repository/     → AthleteRepository, DisciplineRepository, EpreuveRepository, ResultatRepository
│   ├── service/        → MedailleService, DashboardService
│   ├── controller/     → AthleteController, DisciplineController, EpreuveController,
│   │                      ResultatController, MedailleController, DashboardController
│   ├── soap/           → WebServiceConfig, AthleteEndpoint
│   └── OlympicManagementSystemApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── wsdl/athletes.xsd
├── pom.xml
└── README.md
```

## Installation et lancement

### Prérequis

- Java 17
- Maven 3.9
- MySQL (via XAMPP) démarré sur le port 3306
- Une base de données nommée `olympic_db` créée dans phpMyAdmin

### Configuration

Le fichier `src/main/resources/application.properties` contient déjà la configuration de connexion à MySQL :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/olympic_db
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
server.port=8082
```

Les tables sont créées et mises à jour automatiquement au démarrage (`ddl-auto=update`), aucune commande SQL manuelle n'est nécessaire.

### Lancer le projet

```bash
git clone <URL_DU_DEPOT>
cd olympic-management-system
mvn spring-boot:run
```

L'application démarre sur : `http://localhost:8082`

## Documentation de l'API REST (Swagger)

Une fois l'application démarrée, la documentation interactive est disponible à :

```
http://localhost:8082/swagger-ui.html
```

Elle liste automatiquement toutes les routes REST, leurs paramètres, et permet de les tester directement depuis le navigateur.

## Endpoints REST

### Athlètes — `/api/athletes`

| Méthode | URL | Description |
|---|---|---|
| POST | `/api/athletes` | Créer un athlète |
| GET | `/api/athletes` | Lister tous les athlètes |
| GET | `/api/athletes/{id}` | Consulter un athlète |
| PUT | `/api/athletes/{id}` | Modifier un athlète (complet) |
| PATCH | `/api/athletes/{id}` | Modifier un athlète (partiel) |
| DELETE | `/api/athletes/{id}` | Supprimer un athlète |
| GET | `/api/athletes/recherche?nom=&nationalite=&discipline=&sexe=` | Recherche multicritère |

### Disciplines — `/api/disciplines`

| Méthode | URL | Description |
|---|---|---|
| POST | `/api/disciplines` | Créer une discipline |
| GET | `/api/disciplines` | Lister toutes les disciplines |
| GET | `/api/disciplines/{id}` | Consulter une discipline |
| PUT | `/api/disciplines/{id}` | Modifier une discipline |
| DELETE | `/api/disciplines/{id}` | Supprimer une discipline |
| GET | `/api/disciplines/{nomDiscipline}/athletes` | Athlètes d'une discipline |

### Épreuves — `/api/epreuves`

| Méthode | URL | Description |
|---|---|---|
| POST | `/api/epreuves` | Créer une épreuve |
| GET | `/api/epreuves` | Lister toutes les épreuves |
| GET | `/api/epreuves/{id}` | Consulter une épreuve |
| PUT | `/api/epreuves/{id}` | Modifier une épreuve |
| DELETE | `/api/epreuves/{id}` | Supprimer une épreuve |
| GET | `/api/epreuves/recherche/date?date=` | Recherche par date |
| GET | `/api/epreuves/recherche/discipline?nom=` | Recherche par discipline |

### Résultats — `/api/resultats`

| Méthode | URL | Description |
|---|---|---|
| POST | `/api/resultats` | Enregistrer un résultat (médaille attribuée automatiquement selon le rang) |
| GET | `/api/resultats` | Lister tous les résultats |
| GET | `/api/resultats/{id}` | Consulter un résultat |
| GET | `/api/resultats/athlete/{athleteId}` | Résultats d'un athlète |
| GET | `/api/resultats/epreuve/{epreuveId}/podium` | Podium d'une épreuve (3 premiers) |
| DELETE | `/api/resultats/{id}` | Supprimer un résultat |

### Médailles — `/api/medailles`

| Méthode | URL | Description |
|---|---|---|
| GET | `/api/medailles/tableau` | Tableau des médailles, classé par pays (or puis argent puis bronze) |

### Tableau de bord — `/api/dashboard`

| Méthode | URL | Description |
|---|---|---|
| GET | `/api/dashboard/athletes/total` | Nombre total d'athlètes |
| GET | `/api/dashboard/pays/total` | Nombre de pays participants |
| GET | `/api/dashboard/medailles/total` | Nombre de médailles par type (or, argent, bronze) |
| GET | `/api/dashboard/classement/points` | Classement des pays par points (or = 7, argent = 4, bronze = 1) |
| GET | `/api/dashboard/medailles/par-pays` | Nombre de médaillés par pays |

## Web Service SOAP

Le Web Service SOAP est destiné au système d'information historique et expose la consultation des athlètes.

- **URL du service** : `http://localhost:8082/ws`
- **WSDL** : `http://localhost:8082/ws/athletes.wsdl`
- **Namespace** : `http://olympic.sn/athletes`

### Opérations disponibles

| Opération | Description |
|---|---|
| `getAthleteRequest` | Consulter un athlète par son identifiant |
| `getAllAthletesRequest` | Lister tous les athlètes |

### Exemple de requête SOAP — consulter un athlète

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ath="http://olympic.sn/athletes">
   <soapenv:Header/>
   <soapenv:Body>
      <ath:getAthleteRequest>
         <ath:id>1</ath:id>
      </ath:getAthleteRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

À envoyer en **POST** sur `http://localhost:8082/ws`, avec l'en-tête `Content-Type: text/xml`.

## Collection Postman

Une collection Postman complète (`Olympic_Management_System.postman_collection.json`) est fournie à la racine du dépôt. Elle regroupe toutes les routes REST, organisées par ressource (Athletes, Disciplines, Epreuves, Resultats, Medailles, Dashboard), avec des exemples de corps de requête prêts à l'emploi.

Elle utilise une variable `base_url` (par défaut `http://localhost:8082`) pour faciliter le changement de port si nécessaire.

## Auteur

Projet réalisé dans le cadre de l'examen Web Services — Master 1, Semestre 2.
