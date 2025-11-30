# Spring Observability Grafana

Ce projet démontre l’observabilité d’un microservice Spring Boot en intégrant Grafana, Loki, Tempo, Actuator, Logback et SLF4J.  
Il expose deux endpoints REST et envoie logs + traces + métriques vers la stack Grafana.

---

## Fonctionnalités principales

- API REST interne : liste des produits (H2)
- API REST externe : posts JSONPlaceholder via RestClient
- Logging enrichi avec traceId + spanId
- Export des logs vers **Loki**
- Tracing distribué via **Tempo**
- Exposition complète via Spring Boot Actuator

---

## Endpoints de l’API

| Méthode | Endpoint        | Description                         |
| ------- | --------------- | ----------------------------------- |
| GET     | `/api/products` | Retourne la liste des produits (H2) |
| GET     | `/api/posts`    | Récupère les posts JSONPlaceholder  |

---

## Stack Observabilité Grafana

* **Tempo** : collecte des traces (`/api/v2/spans`)
* **Loki** : collecte des logs
* **Grafana** : visualisation (logs + traces + métriques)

---

## Résumé

Projet complet démontrant :

* logging centralisé (Loki)
* tracing distribué (Tempo)
* métriques Actuator
* observabilité Spring Boot 3
