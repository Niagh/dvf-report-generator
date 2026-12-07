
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



## Source des données

[Demandes de valeurs foncières géolocalisées](https://www.data.gouv.fr/fr/datasets/demandes-de-valeurs-foncieres-geolocalisees/)

## Soutenance

Date : 15 décembre 2026.
