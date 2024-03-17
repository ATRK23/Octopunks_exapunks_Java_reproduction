# Octopunks

Octopunks est un jeu de programmation basé sur Exapunks. 
Le but du jeu est de contrôler des robots à l'aide d'instructions écrites dans un langage assembleur créé spécifiquement pour le jeu

### Comment lancer le Jeu depuis sa machine Linux
1. Créer un dossier pour acceuillir le dépot Git
2. Se rendre dans le dossier
3. Faire la commande `git clone https://gitlab.sorbonne-paris-nord.fr/OCTOPUNKS_MATABI/octopunks_matabi`
4. Faire la commande `Make` pour compiler les fichiers
5. Faire la commande `Make run` pour lancer le jeu
6. La commande `Make clean` permet de supprimer tous les fichiers compilés une fois les tests terminés

### Comment jouer à Octopunks
1. Au lancement du jeu, choisir le niveau que vous souhaitez lancer
2. Une fois le niveau lancé, vous pouvez entrer du code assembleur pour contrôler les robots
3. Taper l'instruction `HELP` pour avoir la liste des instructions implémentés
4. Pour lancer les instructions, terminer avec l'instruction `HALT`
5. Pour voir l'avancement ligne par ligne, appuyer sur la touche "Entrer" de votre clavier
6. Pour éxecuter toutes les insctructions, taper l'instruction `RUN`

### Informations sur les niveaux
Chaque niveau implémente une fonctionnalité du jeu afin de toutes les tester
- Le niveau 1 implémente la génération aléatoire d'un fichier au début du niveau.
- Le niveau 2 implémente l'utilisation de 2 robots simultanéments.
- Le niveau 3 implémente les fichiers de type file/pile et permet de commencer le niveau avec un robot qui tient déjà un fichier sur lui.
- Les conditions des victoires ne sont cependant pas établis

### Informations complémentaires
- [Mattermost](https://chat.sorbonne-paris-nord.fr/l2-info-2023-24/channels/matabi)
- Langages utilisés : Java x Swing

### Tâches 

| Fonctionnalités     | Membre assigné                        |
| ----------------    | ---------------------------------------- |
| Coordination        | [Tassadit ZIDELMAL](https://gitlab.sorbonne-paris-nord.fr.12107741)|                                       
| Interface graphique | [Ilyes HADDAD](https://gitlab.sorbonne-paris-nord.fr/12010387)|
| Code métier         | [Amel TALBI](https://gitlab.sorbonne-paris-nord.fr/12210423)|
| Responsable textuel | [Benoit VONG A LAU](https://gitlab.sorbonne-paris-nord.fr/12102653)|
| Commandes asynchrones | [Arthur BAILLET](https://gitlab.sorbonne-paris-nord.fr/12107785)|
| Méta-fichiers       | [Meenhal Abasse GOULAM HOUSSEN](https://gitlab.sorbonne-paris-nord.fr/12102744) |