# 2025-YJ1-B 🎮 QuadLine

Reproduction du jeu **QuadLine** en Java avec une interface graphique en **Swing**.

> Ce projet a été réalisé dans le cadre d’un travail de groupe à l'Université Paris Cité (anciennement Paris Diderot). Il vise à comprendre et implémenter la logique de puzzle, les interfaces graphiques Java et le cycle de vie d’un jeu 2D simple nommé QuadLine.

---

## 🧩 Description du jeu

QuadLine est un jeu de puzzle minimaliste dans lequel le joueur manipule des lignes et formes géométriques pour les amener à une position cible, souvent via des mouvements restreints ou des mécanismes tournants. Le jeu propose des niveaux progressifs avec une difficulté croissante.

Chaque niveau se présente sous forme d'une grille où :
- Le joueur peut déplacer des segments via des boutons ou des flèches.
- L’objectif est de faire correspondre les positions à une forme cible.
- Une logique de "pas" limite ou valorise le nombre de mouvements.
![alt text](image.png)

---

## 👨‍👩‍👧‍👦 Équipe projet

| Nom complet      |
|------------------|
| Maxence ABRILE   |
| Ouahid HOUAT     |
| Mohamed IBRIR    |
| Marc YOUNAN      |
| Sarah El MAHBOUB |

---

## 🛠️ Technologies utilisées

- Java 11 (or above)
- Java Swing
- JUnit
- Git / GitHub

---

## 📂 Structure du projet
### MVC :
Le projet suit une architecture basée sur le patron de conception MVC (Modèle - Vue - Contrôleur), dans le but de structurer proprement le code, de séparer les responsabilités et de faciliter la maintenance ainsi que les évolutions futures.

#### Model :
Le modèle est réparti en deux packages distincts :

> `model/` : contient les objets métiers du jeu, comme les blocs, les formes, les éléments interactifs et leurs propriétés (position, orientation, état, etc.). Il s'agit des représentations concrètes des entités manipulées dans le jeu.

> `core/` : regroupe la logique métier et les règles du jeu, c’est-à-dire la structure des niveaux, la gestion des mouvements, des conditions de victoire, et l’état global de la partie. Ce package agit comme le noyau fonctionnel qui manipule les objets du dossier `model`.


#### View :
La vue est gérée via Java Swing. Elle se charge de l’affichage des éléments graphiques, de l’interface utilisateur, et de la représentation visuelle des objets du jeu. Elle est conçue pour observer le modèle et se mettre à jour en fonction de ses changements.

#### Controller :
Le contrôleur relie la vue au modèle. Il intercepte les actions de l'utilisateur (clics, boutons, touches), puis déclenche les méthodes du core pour faire évoluer l’état du jeu. Il orchestre la communication entre la logique de jeu et la présentation graphique.

Cette architecture vise à favoriser la clarté du code, la séparation des responsabilités et la possibilité de réutiliser certaines classes dans d'autres projets.

### Quelques remarques :
Afin de rendre le projet aussi modulaire et réutilisable que possible, plusieurs composants génériques ont été mis en place :
- Une classe `Graph` implémente une structure de graphe flexible, composée d’un ensemble de nœuds interconnectables. Elle est utilisée pour représenter les niveaux.
- Le patron `Observer/Observable` est utilisé pour faciliter la communication entre le modèle et la vue, permettant une mise à jour automatique de l’interface graphique en cas de modification de l’état du jeu.
- Un système de gestion audio a été intégré pour gérer les musiques de fond et les effets sonores, améliorant l’immersion du joueur.
- Un utilitaire de lecture et d’écriture de fichiers `JSON` permet de charger dynamiquement les niveaux depuis des fichiers externes et, potentiellement, d’en sauvegarder de nouveaux.

### Backtracking :
Le cœur de la résolution de niveau dans QuadLine repose sur un algorithme de backtracking, un mécanisme classique d'exploration récursive utilisé pour résoudre des problèmes combinatoires en testant toutes les possibilités de manière intelligente.

Dans ce projet, l’algorithme tente de trouver le chemin le plus court (c’est-à-dire avec le moins d’étapes) permettant de résoudre un niveau, en explorant toutes les combinaisons possibles de déplacements sur le graphe représentant le jeu. Il fonctionne en ajoutant progressivement des mouvements valides (représentés par des GraphLabel) à une solution partielle, puis en revenant en arrière si un chemin ne mène pas à une solution valide — d’où le terme “backtracking”.

#### Fonctionnalités avancées :
Parallélisation intelligente : lorsque la profondeur de récursion dépasse un certain seuil, le backtracking se fait de manière asynchrone et multithreadée à l’aide d’un ExecutorService, ce qui permet d’explorer plusieurs branches de l’arbre de solution en parallèle et d’accélérer significativement la recherche.

- Mémoïsation (prévue) : une structure de cache (actuellement désactivée) est implémentée pour éviter de recalculer plusieurs fois les mêmes sous-chemins.

- Critère d’optimisation : l’algorithme conserve la meilleure solution trouvée en cours d’exécution, en comparant la taille des chemins générés.

- Sécurité concurrente : l’algorithme utilise des objets AtomicInteger et des blocs synchronized pour garantir l’intégrité des données partagées entre les threads.

- Affichage visuel (optionnel) : chaque nœud exploré dans l’arbre de recherche peut être affiché dans une interface graphique Swing via un JTree, pour illustrer l’arborescence des décisions prises par l’algorithme.

Cette approche permet de résoudre dynamiquement n’importe quel niveau, tant que celui-ci respecte les contraintes de structure du jeu. Elle allie flexibilité, performance et lisibilité, et s’intègre parfaitement à l’architecture modulaire du projet.

## ▶️ Comment lancer le jeu

### 1. Prérequis

- Java JDK 17 ou plus
- Un IDE (ex. IntelliJ, Eclipse) OU terminal + éditeur
- Git (optionnel)

### 2. Cloner et lancer le projet

```bash
git clone https://moule.informatique.univ-paris-diderot.fr/abrile/2025-yj1-b.git

cd 2025-yj1-b 

# Run
make
```

## Fonctionnalités
Affichage graphique des niveaux

Chargement et sauvegarde de niveaux JSON

Grille de jeu avec déplacement des segments

Edition de niveau

Boutons de navigation

Rejouer un niveau

Recherche d'indice et de solution optimale

Différentes tuiles (et de différentes formes):
- Rotation (Sens horaire et anti-horaire)
- Translation (Forte et faible)
- Liées (Linked tiles)
- Chameleon (Ensemble de tuile)
- Triangulaires
- Hexagonales