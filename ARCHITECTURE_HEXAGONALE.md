# Projet_Fall_Ndeye-Fatou - Architecture Hexagonale

## 🏗️ Architecture

Ce projet a été refactorisé d'une **architecture en couches classique** vers une **architecture hexagonale (Ports & Adapters)**.

### Structure du projet

```
src/main/java/org/simplecash/projet_fall_ndeyefatou/
├── domain/                           # Modèles métier purs (sans dépendances techniques)
│   ├── Client.java
│   ├── Conseiller.java
│   ├── CompteCourant.java
│   ├── CompteEpargne.java
│   └── Operation.java
│
├── application/                      # Couche applicative (logique métier)
│   ├── port/
│   │   ├── in/                      # Ports entrants (Use Cases)
│   │   │   ├── ClientUseCase.java
│   │   │   ├── ConseillerUseCase.java
│   │   │   ├── CompteCourantUseCase.java
│   │   │   ├── CompteEpargneUseCase.java
│   │   │   └── OperationUseCase.java
│   │   │
│   │   └── out/                     # Ports sortants (accès données)
│   │       ├── ClientPort.java
│   │       ├── ConseillerPort.java
│   │       ├── CompteCourantPort.java
│   │       ├── CompteEpargnePort.java
│   │       └── OperationPort.java
│   │
│   └── service/                     # Implémentations des use cases
│       ├── ClientService.java
│       ├── ConseillerService.java
│       ├── CompteCourantService.java
│       ├── CompteEpargneService.java
│       └── OperationService.java
│
├── adapters/                         # Adaptateurs techniques
│   ├── in/
│   │   └── web/                     # Adaptateurs REST
│   │       ├── ClientController.java
│   │       ├── ConseillerController.java
│   │       ├── OperationController.java
│   │       └── ControllerExceptionHandler.java
│   │
│   └── out/
│       └── persistence/              # Adaptateurs persistance
│           ├── entity/              # Entités JPA
│           │   ├── ClientEntity.java
│           │   ├── ConseillerEntity.java
│           │   ├── CompteCourantEntity.java
│           │   ├── CompteEpargneEntity.java
│           │   └── OperationEntity.java
│           │
│           ├── repository/          # Repositories Spring Data JPA
│           │   ├── ClientJpaRepository.java
│           │   ├── ConseillerJpaRepository.java
│           │   ├── CompteCourantJpaRepository.java
│           │   ├── CompteEpargneJpaRepository.java
│           │   └── OperationJpaRepository.java
│           │
│           └── adapter/             # Adaptateurs implémentant les ports
│               ├── ClientPersistenceAdapter.java
│               ├── ConseillerPersistenceAdapter.java
│               ├── CompteCourantPersistenceAdapter.java
│               ├── CompteEpargnePersistenceAdapter.java
│               └── OperationPersistenceAdapter.java
│
├── config/                           # Configuration Spring
│   ├── HexagonalConfig.java        # Wiring des dépendances
│   └── OpenApiConfig.java          # Configuration Swagger
│
├── dto/                             # Data Transfer Objects
├── enums/                           # Énumérations
└── ProjetFallNdeyeFatouApplication.java
```

## 📋 Principes de l'architecture hexagonale

### 1. **Domain** (Cœur métier)
- **Aucune dépendance** vers Spring, JPA ou tout framework
- Contient uniquement la logique métier pure
- POJOs avec getters/setters

### 2. **Application** (Use Cases)
- **Ports In** : définissent les opérations métier disponibles
- **Ports Out** : définissent les opérations d'accès aux données requises
- **Services** : implémentent les use cases en utilisant les ports

### 3. **Adapters** (Technique)
- **In/Web** : exposent les use cases via REST API
- **Out/Persistence** : implémentent l'accès aux données via JPA

### 4. **Config**
- Câblage des dépendances via Spring `@Bean`
- Injection des ports dans les services

## 🔄 Flux de dépendances

```
Controller (adapter/in) → UseCase (port/in) → Service (application)
                                                     ↓
                                              Port (port/out)
                                                     ↓
                                           Adapter (adapter/out)
```

**Règle clé** : Les dépendances vont **toujours vers l'intérieur** (vers le domain).

## 🚀 Technologies

- **Java** : 21
- **Spring Boot** : 3.5.8
- **Spring Data JPA** : Pour la persistance
- **H2 Database** : Base de données en mémoire
- **MapStruct** : 1.6.2 (non utilisé dans la nouvelle architecture)
- **SpringDoc OpenAPI** : 2.7.0 (Swagger)

## 📦 Compilation et exécution

```bash
# Compiler le projet
./mvnw clean compile

# Démarrer l'application
./mvnw spring-boot:run
```

L'application démarre sur `http://localhost:8080`

### Swagger UI
Documentation API disponible : `http://localhost:8080/swagger-ui.html`

### Console H2
Console H2 disponible : `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: _(vide)_

## 🎯 Bénéfices de la refactorisation

### ✅ Avant (Architecture en couches)
```
Controller → Service → Repository → Entity
```
- Couplage fort aux frameworks
- Difficile à tester unitairement
- Logique métier mélangée avec la technique

### ✅ Après (Architecture hexagonale)
```
Adapter → Port → UseCase → Domain
```
- **Indépendance** : Le domain ne dépend d'aucun framework
- **Testabilité** : Les use cases sont testables sans Spring/JPA
- **Flexibilité** : Changement d'adaptateur sans impact sur le métier
- **Maintenabilité** : Séparation claire des responsabilités

## 📝 Points d'attention

1. **Pas de MapStruct dans la nouvelle architecture** : Les conversions domain ↔ entity se font manuellement dans les adapters
2. **Mapping DTO → Domain** : Effectué dans les use cases (application/service)
3. **Endpoints REST inchangés** : Les controllers exposent la même API REST
4. **Comportement fonctionnel identique** : Aucune modification des règles métier

## 🔧 Configuration Spring

Le fichier `HexagonalConfig.java` gère l'instanciation et l'injection des dépendances :

```java
@Bean
public ClientUseCase clientUseCase(ClientPort clientPort, ...) {
    return new ClientService(clientPort, ...);
}
```

Cette approche permet de **découpler complètement** le code métier de Spring.

## 📚 Ressources

- [Hexagonal Architecture (Alistair Cockburn)](https://alistair.cockburn.us/hexagonal-architecture/)
- [Clean Architecture (Robert C. Martin)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)

---

**Refactorisation réalisée le 16 décembre 2025**
