# 🎮 GAME DESIGN DOCUMENT

## Titre de travail : **“Momentum Protocol”**

---

# 1️⃣ Vision

**Momentum Protocol** est un jeu hybride combinant :

* 🏃 Infinite Runner skill-based
* ⚡ Économie Idle énergétique
* 🔁 Progression croisée Runner ↔ Idle
* 🌱 Génération procédurale
* 📈 Scoring basé sur distance et niveau

Le jeu est volontairement **minimaliste graphiquement**, mais mécaniquement profond.

Objectif :

Créer une boucle engageante où :

> Le joueur alterne intelligemment entre gestion d’énergie (Idle) et performance (Runner).

---

# 2️⃣ Plateformes

* Android
* iOS
* WearOS
* watchOS

Moteur logique 100% partagé (KMP).
UI native par plateforme.

---

# 3️⃣ Core Loop

```
Idle → Génère énergie → Lance run → Gagne score → Améliore idle → Génère plus vite → Run plus ambitieux → Repeat
```

---

# 4️⃣ Runner – Gameplay

## 🎯 Objectif

Parcourir la plus grande distance possible.

---

## 🎮 Contrôles

Actions possibles :

* Tap → Jump
* Double Tap → Slide
* Swipe Up → Jump
* Swipe Down → Slide

Tous les inputs mappent vers :

* Jump
* Slide

Aucune mécanique supplémentaire au lancement (simplicité volontaire).

Fenêtres d’input cibles (tuning initial) :

* Jump: 180 ms
* Slide: 200 ms

---

## 🧍 Personnage

Sprite 2D simple animé :

* Idle (menu)
* Run (boucle)
* Jump
* Slide
* Death
* Victory pose (optionnel)

---

## 🌍 Environnement

* Sol représenté par une ligne continue.
* Trous dans le sol.
* Plateformes hautes.
* Passages bas obligeant à slide.
* Trous longs nécessitant plateforme intermédiaire.

---

## ⚙️ Difficulté progressive

Au début :

* Vitesse lente
* Peu d’obstacles
* Pattern simple

Avec la distance :

* Vitesse augmente progressivement
* Fréquence d’obstacles augmente
* Combinaisons d’obstacles apparaissent

---

## 🌱 Génération procédurale

Chaque run est généré dynamiquement.

### Système prévu :

* Spawn d’obstacles basé sur difficulté
* Paramètres dynamiques :

    * gapMin
    * gapMax
    * platformProbability
    * lowTunnelProbability

Possibilité future :

* Seed déterministe (leaderboard serveur)

---

## 🧮 Score

Score =

```
distance * levelMultiplier
```

Où :

* distance = unités parcourues
* levelMultiplier = dépend du niveau d’amélioration global

Les 5 meilleurs scores sont sauvegardés localement (offline).

---

# 5️⃣ Système d'Énergie

## 🎯 Rôle

L’énergie est nécessaire pour lancer une course.

---

## 🔋 Coût de lancement

```
runCost = baseCost * levelScaling
```

Le coût augmente avec la progression idle.

---

## ⚡ Gain d’énergie

Uniquement via système Idle.

---

# 6️⃣ Idle – Gameplay

## 🎯 Objectif

Générer de l’énergie via interactions tactiles.

---

## 🎮 Interactions

### 🔹 Tap court

* Donne énergie immédiate.
* BaseEnergyGain.

---

### 🔹 Long tap (maintien)

* Ne donne PAS d’énergie immédiate.
* Active un bonus multiplicateur pendant 5 secondes.

Exemple :

```
energyGain *= 2
```

---

## 🔥 Combos

### Combo 1 – Tap rapide

Enchaîner plusieurs taps courts rapidement :

* Déclenche un bonus d’énergie.
* Exemple :

    * 5 taps en 2 secondes → + bonus

---

### Combo 2 – Long tap chainé

Si le joueur lance un long tap juste avant la fin du bonus précédent :

* Bonus d’énergie amélioré.
* Exemple :

    * Bonus x2 → x3 → x4 (stack limité)

Encourage le timing et la stratégie.

---

# 7️⃣ Progression & Économie

## 🎯 Philosophie

Plus le joueur progresse :

* Plus il génère d’énergie
* Plus les runs coûtent cher
* Plus les runs rapportent de score

---

## 🔄 Boucle d’équilibrage

Idle améliore :

* Tap power
* Bonus duration
* Combo window
* Bonus multiplier

Runner améliore :

* Score multiplier
* Distance scaling
* Niveau de départ (skip early difficulty)

---

## 💡 Idée clé

Améliorer les taps pourrait :

* Permettre de démarrer un run à un niveau plus avancé
* Skip les sections faciles
* Coûter plus d’énergie

Donc :

Idle fort → Run plus ambitieux → Besoin d’Idle plus fort

Boucle fermée très saine.

---

# 8️⃣ Difficulté & Scaling

### Runner :

* Speed(t) = baseSpeed + (distance * scalingFactor)
* SpawnRate augmente progressivement
* Obstacles plus complexes apparaissent

### Idle :

* Gains exponentiels modérés
* Coûts exponentiels contrôlés

Important : éviter inflation incontrôlée.

---

# 9️⃣ Game Over

Le joueur meurt si :

* Tombe dans un trou
* Collision avec plafond
* Mauvais timing

Fin de run :

* Score affiché
* Distance affichée
* Position dans top 5 si applicable

---

# 🔟 Esthétique

Style volontairement minimaliste :

* Couleurs contrastées
* Silhouettes simples
* Animations fluides
* Effets visuels limités

Objectif :

Focus gameplay > graphismes.

---

# 1️⃣1️⃣ Architecture technique (orientation moteur)

Le moteur doit être séparé en :

### 🔹 GameEngine

* update(delta)
* handleInput(action)
* manageCollisions()

### 🔹 IdleEngine

* handleTap()
* handleLongTap()
* updateBonusTimer()

### 🔹 EnergySystem

* addEnergy()
* spendEnergy()
* scaling()

### 🔹 ProgressionSystem

* upgrades
* multipliers
* cost scaling

Tout en commonMain.

UI = simple renderer.

---

# 1️⃣2️⃣ Scope V1

Pour MVP :

✅ Runner basique
✅ Jump / Slide
✅ Procédural simple
✅ Idle tap / long tap
✅ Énergie
✅ Coût de run
✅ Top 5 local

Pas de :

❌ Boutique complexe
❌ Multi
❌ Online
❌ Cosmetics

---

# 1️⃣3️⃣ Mise en production (paramètres, écrans, persistance, tuning)

## Paramètres chiffrés V1

### Runner

* Vitesse initiale: 6 u/s
* Scaling vitesse: +0.015 u/s par mètre
* Spawn rate obstacles: 0.8 → 1.6 par 10s (linéaire sur 300m)
* gapMin: 2.5 u, gapMax: 6.0 u
* platformProbability: 0.35
* lowTunnelProbability: 0.25
* Fenêtre d’input Jump: 180 ms, Slide: 200 ms

### Idle

* Gain base tap: +1 énergie par tap
* Long tap: multiplicateur x2 pendant 5s, cooldown 10s
* Combo rapide: 5 taps en 2s → bonus +5 énergie
* Fenêtre combo: 2s, stack max bonus long tap: x4

### Économie

* runCost = 20 + level * 5
* Score multiplier de base: 1.0, +0.1 par upgrade runner
* Upgrades idle: coût palier 50, 150, 350, 800, 1500 énergie
* Upgrades runner: coût palier 100, 300, 700, 1500, 3000 énergie

### Objectifs temps

* Idle: 15–20s
* Run: 30–90s
* Premier upgrade < 5 minutes

## États et écrans UI (navigation minimale)

### Écran principal (Run non démarré, personnage "idle")

* Menu inline:
  * Démarrer: lance un run
  * Records: affiche top 5 local
  * Settings: page simple
    * Reset: supprime records et progression
    * Générique: mention légale / version

### Écran fin de run

* Affiche: score, distance, gains énergie
* Actions: Courir à nouveau, Idle pour gagner de l’énergie

### Écran Idle

* Interaction tap/long tap/combo
* Bouton "Exit": retour au menu principal (même écran qu’au démarrage)

## Persistance

* Stockage local uniquement (téléphone/montre)
* Données: top 5 scores, progression, énergie, upgrades
* Sérialisation commune KMP: JSON simple
* Emplacement: via module shared (Key-Value par plateforme)
* Perte des données: désinstallation ou Reset dans Settings
* Migration: version de schéma (schemaVersion) en JSON, fallback to reset si version incompatible

## Inputs par plateforme (WearOS / watchOS)

* Tap → Jump
* Double Tap → Slide
* Swipe Up → Jump
* Swipe Down → Slide

Contraintes: gestes rapides, latence cible < 100 ms, surfaces tactiles petites.

Sessions cibles: Idle 15–20s, Run 30–90s.

Feedback (optionnel): vibration courte sur gain/combo et début/fin bonus long tap.

## Télémetrie et métriques

* Pas de collecte in‑app
* Cohérence des métriques/visuels dans les fiches stores Apple/Google (captures, textes, catégories)

## Seed et déterminisme

* Option seed: seed = null par défaut
* Mode leaderboard futur: seed serveur imposé par run; validation distance/score via seed reproductible
* RNG commun en commonMain, injectable pour tests

## Cibles de tuning initiales

* Taux de réussite des premiers obstacles: > 70% sur 30–60 premières secondes
* Courbe de difficulté: croissance linéaire light puis légèrement exponentielle après 60s
* Gain d’énergie en idle: progression visible toutes 5–10s
* Score: augmentation continue et lisible, palier visuel toutes ~10s

---

