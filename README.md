# Rapport de Projet Microservices

## 🎥 Démonstration

[Voir la démonstration complète sur YouTube]([https://www.youtube.com/watch?v=YOUR_VIDEO_ID](https://youtu.be/gAU1CXgI5N8?si=beuYfZ-0tKvYaXEO))

## Introduction

Ce projet a pour objectif de développer une application distribuée, reposant sur une architecture microservices, qui permet la gestion complète d’une commande de plats, depuis la création de commande jusqu’à la livraison finale.

Les microservices développés sont les suivants :

- **Client Service** (Java, Spring Boot)
- **Paiement Service** (Java, Spring Boot)
- **Restaurant Service** (Java, Spring Boot)
- **Livraison Service** (Java, Spring Boot)
- **Auth Service** (.NET, ASP.NET Core)

Ces services échangent des données via des appels REST synchrones et via RabbitMQ pour la messagerie asynchrone. L’ensemble est sécurisé avec JWT (JSON Web Token) et Spring Security, et stocke les données dans PostgreSQL.

---

## Architecture & Technologies

### Technologies utilisées

- Backend : Java (Spring Boot), .NET (ASP.NET Core)
- Communication : REST, RabbitMQ
- Base de données : PostgreSQL
- Sécurité : JWT, Spring Security

---

## Flux Applicatif

1. Le client valide sa commande via le **Client Service**.
2. Ce dernier appelle le **Paiement Service** via REST pour effectuer le paiement.
3. Une fois validé, le **Paiement Service** notifie le **Client Service** via REST.
4. Le **Client Service** envoie un message à **Restaurant Service** via RabbitMQ.
5. Une fois le plat prêt, **Restaurant Service** notifie **Livraison Service** (RabbitMQ).
6. **Livraison Service** informe le client via RabbitMQ.

---

## Description Détaillée des Microservices

### 1. Auth Service (.NET)

- Gestion des utilisateurs : création, suppression, authentification
- Génération et validation de JWT
- Gestion des rôles : client, restaurateur, livreur, administrateur

### 2. Client Service (Java)

- Création, modification et validation des commandes
- Interaction REST avec le Paiement Service
- Envoi de messages RabbitMQ au Restaurant Service

### 3. Paiement Service (Java)

- Traitement sécurisé du paiement
- Interaction REST avec le Client Service pour retour d’état

### 4. Restaurant Service (Java)

- Gestion des plats et préparation
- Réception des messages RabbitMQ (commande à préparer)
- Notification à Livraison Service via RabbitMQ

### 5. Livraison Service (Java)

- Affectation d’un livreur
- Suivi de l’état de la livraison
- Notification client via RabbitMQ

---

## Sécurité

- Authentification via JWT
- Autorisations configurées via Spring Security
- Séparation des droits d’accès selon les rôles
- Sécurité des endpoints REST avec filtres personnalisés

---

## Schéma des Interactions


Client → Client Service → Paiement Service (REST)
Paiement Service → Client Service (REST)
Client Service → Restaurant Service (RabbitMQ)
Restaurant Service → Livraison Service (RabbitMQ)
Livraison Service → Client (RabbitMQ)

---

## Communication Inter-Services avec RabbitMQ

Le diagramme ci-dessous illustre le flux de messages entre les différents services :

![Diagramme de flux RabbitMQ](./rabbitmq-flow-diagram.svg)
## Architecture des services 

![Architecture des Microservices](./architecture-diagram.svg)
### Conclusion

Ce projet offre une solution modulaire, sécurisée et extensible pour la gestion de commandes de plats. Grâce à l'utilisation d'une architecture microservices, il garantit une séparation claire des responsabilités, une scalabilité optimale et une robustesse via RabbitMQ.
