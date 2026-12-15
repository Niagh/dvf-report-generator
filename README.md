
# DVF Report Generator

## Présentation du projet

Projet M1 Architecture Logicielle à l' ESGI.

Développement d'une application Web donnant accès aux
données DVF (Demandes de Valeurs Foncières) en produisant
un rapport PDF.

## Besoins fonctionnels

- Importer les 100 000 premières lignes du fichier CSV
  au lancement de l'application dans une base H2.
- Importer les 100 000 lignes suivantes toutes les 5 minutes.
- Mettre à disposition un formulaire HTML permettant de
  renseigner une longitude, une latitude et un rayon en mètres.
- Générer un PDF listant les transactions effectuées
  dans la zone demandée.
- Stocker le PDF dans un bucket S3 à l'aide d'une
  solution gratuite et locale.
- Mettre en place une file d'attente commune à tous
  les utilisateurs afin de générer un seul PDF à la fois.
- Mettre à disposition une API REST en lecture seule
  avec une seule méthode GET, documentée via Swagger.

## Architecture logicielle

- Concevoir une architecture logicielle complète et tenter l'hexagonale.
- Documenter l'architecture en UML.
- Utiliser ArchiMate.
- Développer une solution avec le framework Spring.
- Proposer une solution de déploiement.

## Modélisation UML

- Diagramme de cas d'utilisation.
- Diagramme de classes.
- Diagramme de séquence.
- Diagramme d'état-transition.
- Diagramme d'activité.

L'ensemble des diagrammes sera regroupé dans un PDF.

## Gestion de projet

Le projet est organisé selon une démarche Agile à l'aide de GitHub Projects.

- Création d'un Product Backlog structuré en tâches et sous-tâches.
- Définition des objectifs et des critères d'acceptation.
- Priorisation et estimation des tâches.
- Suivi de l'avancement à travers un tableau Kanban.
- Gestion des dépendances entre les tickets.
- Versionnement du code avec Git et GitHub.
- Utilisation de branches de développement et de Pull Requests.
- Validation des fonctionnalités à l'aide de tests.

### Organisation du Kanban

| Statut | Signification |
|---|---|
| Backlog | Tâches identifiées |
| Ready | Tâches prêtes à être réalisées |
| In progress | Tâches en cours |
| In review | Tâches en attente de validation |
| Done | Tâches terminées et validées |

### Liens du projet

- [Repository GitHub](https://github.com/Niagh/dvf-report-generator)
- [Tableau Kanban](https://github.com/users/Niagh/projects/2)

## Lancement de l'application

### Prérequis

- Java 25
- Docker Desktop
- Git
- Fichier CSV DVF dans `data/dvf.csv`

### Démarrage du stockage S3

Lors de la première utilisation :

```powershell
docker run -d --name dvf-rustfs -p 127.0.0.1:9000:9000 -p 127.0.0.1:9001:9001 -v dvf-rustfs-data:/data -e RUSTFS_ACCESS_KEY=dvfadmin -e RUSTFS_SECRET_KEY=dvfpassword2026 -e RUSTFS_CONSOLE_ENABLE=true rustfs/rustfs:latest /data
```

Pour les démarrages suivants :

```powershell
docker start dvf-rustfs
```

### Démarrage de Spring Boot

Configurer JAVA_HOME avec le chemin du JDK 25 installé.

```powershell
$env:S3_ACCESS_KEY = "dvfadmin"
$env:S3_SECRET_KEY = "dvfpassword2026"
.\mvnw.cmd spring-boot:run
```

Ces identifiants sont réservés à la démonstration locale.

### Interfaces disponibles

| Interface | Adresse |
|---|---|
| Application Web | http://localhost:8080 |
| Console H2 | http://localhost:8080/h2-console |
| Swagger | http://localhost:8080/swagger-ui/index.html |
| RustFS | http://localhost:9001 |

## Documentation

- [Diagrammes UML](docs/uml)
- [Proposition de déploiement](docs/DEPLOIEMENT.md)

## Choix technique

RustFS remplace MinIO pour le stockage S3 local.
Ce changement ne nécessite aucune modification de la logique métier grâce à l'architecture hexagonale.

## Source des données

[Demandes de valeurs foncières géolocalisées](https://www.data.gouv.fr/fr/datasets/demandes-de-valeurs-foncieres-geolocalisees/)

## Soutenance

Date : 15 décembre 2026.
