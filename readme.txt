===============================================================================
                  HERO OF SIDIUS — JEU D'AVENTURE 2D
               Instructions d'execution sous Eclipse
===============================================================================

Ce fichier explique comment importer, configurer et executer le jeu 
"Hero of Sidius" dans l'environement de developpement Eclipse.

-------------------------------------------------------------------------------
1. PREREQUIS
-------------------------------------------------------------------------------
- Java JRE 1.8 (requis par les consignes) ou superieur.
- Eclipse IDE for Java Developers.
- Les biblioteques externes necessaires sont deja incluses dans le dossier 
  "src/libs/" de l'archive.

-------------------------------------------------------------------------------
2. IMPORTER LE PROJET DANS ECLIPSE
-------------------------------------------------------------------------------
1. Lancer Eclipse.
2. Aller dans le menu "File" > "Import...".
3. Selectionner "General" > "Projects from Folder or Archive", puis "Next".
4. Cliquer sur "Directory..." et selectionner le dossier racine du projet 
   (celui qui contient le dossier "src/").
5. Verifier que le projet apparaît dans la liste et qu’il est coché.
6. Cliquer sur "Finish".

Si Eclipse ne reconnait pas automatiquement "src/" comme dossier source :
1. Faire un clic droit sur le projet > "Properties".
2. Aller dans "Java Build Path" > onglet "Source".
3. Cliquer sur "Add Folder..." et cocher le dossier "src/".
4. Cliquer sur "Apply and Close".

-------------------------------------------------------------------------------
3. CONFIGURATION DES BIBLIOTEQUES (LIBRAIRIES EXTERNES)
-------------------------------------------------------------------------------
Le projet utilise plusieurs biblioteques externes (dont log4j, jfreechart, 
junit, etc.) situees dans le dossier "src/libs/". 
Il est necessaire de les ajouter au Build Path d'Eclipse :

1. Dans le Package Explorer d'Eclipse, derouler le dossier "src/" puis "libs/".
2. Selectionner tous les fichiers ".jar" presents dans ce dossier.
3. Faire un clic droit sur la selection > "Build Path" > "Add to Build Path".

(Alternative : Clic droit sur le projet > "Properties" > "Java Build Path" > 
onglet "Libraries" > "Add JARs..." > selectionner les JARs dans src/libs/).

-------------------------------------------------------------------------------
4. LANCER LE JEU
-------------------------------------------------------------------------------
Le point d'entree principal du jeu avec interface graphique se trouve ici :
- Package : gui
- Classe  : MainGUI.java

Pour lancer la partie :
1. Dans le Package Explorer, ouvrir "src/gui/".
2. Faire un clic droit sur "MainGUI.java".
3. Selectionner "Run As" > "Java Application".

Au lancement, le menu s'affiche avec :
- Play : Lance le jeu.
- Options : Permet de regler le volume.
- Sauvegarder : Grisé tant qu'aucune partie n'est en cours.

(Alternative pour un lancement direct sans menu : lancer la classe 
"TestGame.java" situee dans "src/test/").

-------------------------------------------------------------------------------
5. LANCER LES TESTS UNITAIRES
-------------------------------------------------------------------------------
Les tests JUnit se trouvent dans le dossier "src/test/unit/".
Pour executer l'ensemble des tests du jeu :

1. Dans le Package Explorer, ouvrir "src/test/unit/".
2. Faire un clic droit sur "AventureTestSuite.java".
3. Selectionner "Run As" > "JUnit Test".

-------------------------------------------------------------------------------
6. COMMANDES DE JEU
-------------------------------------------------------------------------------
- Z Q S D : Deplacement dans les 4 directions.
- F       : Attaque au corps a corps.
- R       : Lancer le sort de feu (si debloque).
- C       : Lancer le sort de bouclier (si debloque).
- A       : Lancer le sort de soin (si debloque).
- I       : Ouvrir l’inventaire.
- Echap   : Mettre le jeu en pause / retour au menu.

-------------------------------------------------------------------------------
7. JOURNALISATION (LOGS) ET PARAMETRES
-------------------------------------------------------------------------------
- Logs : La configuration log4j (HTML et Texte) est deja prete dans "src/log/".
  Le fichier de sortie genere apres execution se trouvera dans : 
  "src/log/aventure-log.html".

- Configuration : Les constantes du jeu (taille de fenetre, FPS, delais) 
  peuvent etre modifiees dans le fichier "src/config/GameConfiguration.java".

===============================================================================
                        BONNE AVENTURE, HEROS !
===============================================================================