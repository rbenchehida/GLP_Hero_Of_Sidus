<div align="center">

# Hero Of Sidus

**Jeu d'aventure RPG 2D en Java** — *Architecture MVC, Design Patterns, UML & Tests JUnit*

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVC-1D4ED8?style=for-the-badge)
![Design Patterns](https://img.shields.io/badge/Design_Patterns-Builder_·_Factory_·_Strategy-7C3AED?style=for-the-badge)
![Tests](https://img.shields.io/badge/Tests-JUnit-16A34A?style=for-the-badge)
![Logging](https://img.shields.io/badge/Logs-Log4j-475569?style=for-the-badge)

<br>

<img src="doc/images/Sidus.png" alt="Hero Of Sidus" width="680"/>

</div>

---

### Présentation

**Hero Of Sidus** est un jeu vidéo RPG/Aventure 2D développé en **Java** dans le cadre du projet de **Génie Logiciel et Projet (GLP)** en Licence 2 Informatique à **CY Cergy Paris Université**.

L'objectif technique du projet est de concevoir une application modulaire, maintenable et testable en appliquant les principes de la **programmation orientée objet**, la **modélisation UML** et plusieurs **patrons de conception (Design Patterns)**.

---

### Architecture & Design Patterns

Le code source est structuré selon une séparation stricte **Modèle – Vue – Contrôleur (MVC)** répartie en six couches principales (`config`, `controller`, `engine`, `gui`, `log`, `test`) :

| Pattern / Mécanisme | Implémentation dans le projet | Rôle |
| :--- | :--- | :--- |
| **MVC** | `engine/` · `gui/` · `controller/` | Séparation entre logique métier, rendu graphique Swing et entrées clavier/souris |
| **Builder** | `GameBuilder` | Construction et initialisation complète du monde, du héros, des entités et de la carte |
| **Factory** | `EnemyFactory`, `ItemFactory`, `NPCFactory` | Instanciation centralisée des ennemis, objets et PNJ |
| **Strategy** | `PaintStrategy`, `EntityRenderer`, `MapRenderer` | Découplage du rendu graphique des entités et des tuiles |
| **Menus / États** | `MainMenu`, `PauseMenu`, `InventoryMenu`, `ShopMenu`, `GameOverMenu`, `VictoryMenu` | Gestion des transitions d'état du jeu |
| **Sérialisation** | `SaveManager` | Sauvegarde et chargement de la progression du joueur |
| **Map Loader** | `TmxMapLoader` | Chargement de cartes tuilées au format **Tiled (`.tmx`)** |

<div align="center">
  <img src="doc/images/schema_architecture.png" alt="Schéma d'architecture" width="640"/>
</div>

---

### Fonctionnalités principales

- **Exploration & Carte 2D :** Monde découpé en zones (`Map`, `Zone`, `Block`) chargé depuis Tiled (`.tmx`), gestion des collisions (`CollisionManager`) et effets sonores (`SoundManager`).
- **Combat & Sorts :** Attaque au corps-à-corps, projectiles, ennemis & boss avec IA (`AIManager`), et système de sorts (`FireSpell`, `ShieldSpell`, `HealSpell`) avec effets de statut (`BurnEffect`, `FreezeEffect`, `ShieldEffect`).
- **Progression & Interactions :** Quêtes (`QuestManager`), PNJ interactifs (`QuestGiver`, `Merchant`, `Nurse`, `Inkeeper`), inventaire (`InventoryManager`), boutique (`ShopManager`) et coffres.
- **Qualité logicielle :** Suite de tests unitaires **JUnit** (`AventureTestSuite`, `TestHero`, `TestEnemy`, `TestStats`) et journalisation **Log4j** (`LoggerUtility` avec export HTML/texte).

---

### Structure du dépôt

```text
.
├── doc/                   # Rapport LaTeX, diagrammes UML et schémas d'architecture
├── src/src/
│   ├── config/            # Constantes globales (fenêtre, FPS, délais)
│   ├── controller/        # Contrôleurs clavier (KeyboardController) et souris (MouseController)
│   ├── engine/
│   │   ├── data/          # Modèles : core, effect, item, quest, spell
│   │   ├── map/           # Carte, zones et blocs
│   │   ├── mobile/        # Entités (Hero, Enemy, Boss), PNJ, objets/projectiles
│   │   └── process/       # Builder, Factories, TmxMapLoader, Managers (Combat, IA, Save, Sound...)
│   ├── gui/               # Fenêtre principale (MainGUI), menus et renderers Swing
│   ├── log/               # Configuration et utilitaire Log4j
│   └── test/unit/         # Suite de tests unitaires JUnit
└── readme.txt             # Instructions détaillées d'exécution sous Eclipse
```

---

### Lancement & Tests

1. **Prérequis :** Java **JRE / JDK 8+** (bibliothèques externes fournies dans `src/libs/` : `log4j`, `jfreechart`, `junit`).
2. **Exécution :** Importer le projet dans Eclipse (ou ajouter `src/libs/*.jar` au classpath) et lancer `gui.MainGUI` (ou `test.TestGame` pour un accès direct).
3. **Tests unitaires :** Exécuter `test.unit.AventureTestSuite` avec JUnit.

**Commandes en jeu :** `Z Q S D` (Déplacement) · `F` (Attaque) · `R` (Sort de feu) · `C` (Bouclier) · `A` (Soin) · `I` (Inventaire) · `Échap` (Pause)

---

### Équipe

Projet réalisé en équipe de 3 étudiants en L2 Informatique à **CY Cergy Paris Université** (Avril 2026) :
**Rayane Benchehida** · **Youssef Boumrah** · **Bilal Boughatf**
