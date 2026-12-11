# Justification du choix de l'architecture hexagonale 

## 1. Pourquoi cette architecture ?

Dans le cadre de notre projet DVF, nous avons choisi de tenter l'architecture hexagonale qu'on a pu découvrir en cours d'architecture logicielle.

Au début cette architecture nous semblait assez complexe, notamment avec les notions de ports et d'adaptateurs. Mais car il y a tjrs un mais en avançant dans la conception, nous avons compris que son objectif principal est de séparer la logique métier des technologies utilisées.
Son but ultime est l'évolutivité. Peut être même la scalabilité ...

## 2. Organisation de notre architecture

Notre architecture est divisée en plusieurs parties :

- **Le cœur métier** : contient les services, les modèles et les règles de notre application.
- **Les ports API** : définissent les fonctionnalités proposées par notre application.
- **Les ports SPI** : définissent les besoins du cœur métier envers l'extérieur.
- **Les adaptateurs** : permettent de faire le lien entre le cœur métier et les technologies. 

Dans notre projet si nous souhaitons remplacer H2 par une autre base de données après 5 ans nous devons principalement modifier l'adaptateur de persistance et sa config, sans toucher à la logique métier.

## 3. Application à notre projet DVF

Nous avons identifié trois services principaux :

- `TransactionService` : recherche des transactions immobilières.
- `ImportService` : import des données CSV par lots de 100 000 lignes.
- `RapportService` : gestion des demandes de rapports PDF.

Nous avons également prévu une file d'attente commune pour respecter la contrainte imposant la génération d'un seul PDF à la fois.

Le cœur métier communique avec les technologies H2, CSV, la bibliothèque PDF et MinIO à travers des interfaces et des adaptateurs.

## 4. Avantages et limites

Cette architecture présente plusieurs avantages :

- Une meilleure séparation des responsabilités.
- Une réduction du couplage entre le métier et la technique.
- Une maintenance et une évolution du projet qui devient alors "facile".
- La possibilité de tester les services métier indépendamment des technologies externes.

Mais ! elle demande ++++ de réflexion au départ. Elle nécessite aussi la création de plusieurs interfaces et adaptateurs, alors qu'une architecture en couches aurait probablement été plus rapide à mettre en place pour un projet de cette taille.

## 5. Conclusion

L'objectif de ce projet est aussi de nous permettre d'apprendre à concevoir une application avant de la développer.

L'architecture hexagonale nous aide à comprendre qu'une application ne se résume pas à du code qui fonctionne. Elle doit également être organisée, compréhensible, maintenable et capable d'évoluer. Cela en devient tout un art !
