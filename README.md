# Forest Fire Simulator

Une simulation de propagation de feu de forêt développée en **Java** utilisant une architecture **MVC** et l'API **Swing** pour l'interface graphique.

## Objectif du Projet
L'objectif est de modéliser la propagation d'un incendie dans une grille de forêt définie par des dimensions $H \times L$. La simulation suit des règles probabilistes :
1. Une cellule en feu à l'étape $t$ devient de la cendre à l'étape $t+1$.
2. Le feu se propage aux cellules adjacentes (Haut, Bas, Gauche, Droite) avec une probabilité $p$ aussi appelée epsilon.
3. La simulation s'arrête lorsqu'il n'y a plus de feu actif.

## Architecture
Le projet suit le pattern **MVC (Model-View-Controller)** :
- **Model** : Gère l'état de la grille et des cellules (`Cell`, `Grid`, `State`).
- **View** : Interface graphique Swing affichant l'évolution en temps réel.
- **Controller** : Pilote la simulation et fait le pont entre le modèle et la vue.
- **Service** : Contient la logique métier (algorithme de propagation).
- **Util** : Gestion de la configuration externe.

## Configuration
Le simulateur est entièrement paramétrable via le fichier `config.properties` :
```properties
grid.height=10
grid.width=10
simulation.epsilon=0.45          # Probabilité de propagation (0.0 à 1.0)
simulation.timestep=1.0         # Temps entre chaque étape (en secondes)
simulation.initialBurningCells=0,0;2,4 # Coordonnées x,y des départs de feu
```