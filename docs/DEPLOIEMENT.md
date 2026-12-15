# Proposition de déploiement

## Infrastructure

L'application est déployée localement sur une seule machine.

| Technologie | Responsabilité |
|---|---|
| Java 25 et Spring Boot | Exécution de l'application |
| H2 | Stockage des transactions DVF |
| Docker | Exécution du service de stockage S3 |
| RustFS | Stockage persistant des rapports PDF |
| Thymeleaf | Interface utilisateur |
| Swagger | Documentation de l'API REST |

## Ports utilisés

| Port | Service |
|---|---|
| 8080 | Application web |
| 9000 | API S3 |
| 9001 | Console RustFS |

## Justification des choix

Nous avons privilégié une solution simple, gratuite et locale, conformément au principe KISS.

RustFS est exécuté dans un conteneur Docker avec un volume persistant.

Initialement, nous avions choisi MinIO. En raison d'un problème de téléchargement de son image Docker, nous avons utilisé RustFS, également compatible S3.

Grâce à l'architecture hexagonale, ce changement n'a pas nécessité de modification de la logique métier.

Une seule instance de l'application est déployée afin de garantir la génération d'un seul PDF à la fois grâce à un worker unique.

## Limites et améliorations possibles

- La base H2 et les demandes sont conservées en mémoire.
- Les PDF restent stockés dans le volume Docker.
- Pour une mise en production, une base persistante, une file d'attente durable, une authentification, HTTPS et une supervision pourraient être ajoutés.