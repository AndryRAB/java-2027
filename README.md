# Programmation orientée objet en Java

**ISPM · L2 Informatique · 2026-2027**

## Cours 1 — Du procédural à l’objet

[Polycopié](cours/01/POO-Java-Cours1-Polycopie.pdf) · [Diapositives imprimables](cours/01/POO-Java-Cours1-Diapositives-imprimable.pdf) · [Fiche de synthèse](cours/01/POO-Java-Cours1-Fiche-de-synthese.pdf) · [Exercices](cours/01/POO-Java-Cours1-Exercices.pdf)

Les PDF mentionnent l’ancien dépôt `JAVA-L2`. Les [exemples du polycopié](cours/01/src/) sont aussi disponibles ici.

Exécutez ces commandes depuis la racine du dépôt avec un JDK installé.

```sh
javac -encoding UTF-8 -d out/cours cours/01/src/*.java
java -cp out/cours Somme
java -cp out/cours GestionProcedurale
java -cp out/cours Main
```

Dans `GestionProcedurale`, le tri des seules moyennes est volontaire. Repérez la note de Rakoto avant et après ce tri, puis comparez avec l’affichage de `Main` qui utilise la classe `Etudiant`.

## TP 01 — Crible d’Ératosthène

[Énoncé du TP](tp/01/TP-JAVA-01.pdf)

Lisez le programme et prédisez son affichage. Saisissez-le dans votre IDE sous le nom `CribleDEratosthene.java`, puis exécutez-le pour plusieurs valeurs de `n`. Dans votre cahier, expliquez le fonctionnement du crible et commentez sa rapidité.

## TP 02 — Du diagramme UML à la classe Java

[Énoncé du TP](tp/02/TP-JAVA-02.pdf) · [Fichiers de départ](tp/02/src/)

1. **Vecteur** — Implémentez la classe à partir du diagramme, ajoutez deux méthodes de votre choix et complétez `TestVecteur`.
2. **Vehicule** — Modélisez un véhicule du parc automobile d’une banque. Dessinez le diagramme UML, écrivez la classe et testez plusieurs instances dans `TestVehicule`.

```sh
javac -encoding UTF-8 -d out/tp02 tp/02/src/*.java
java -cp out/tp02 TestVecteur
java -cp out/tp02 TestVehicule
```

Les deux programmes démarrent avec un message. Les commentaires `TODO` indiquent le travail à réaliser. Remplacez chaque `throw new UnsupportedOperationException(...)` par votre implémentation avant de tester la méthode correspondante.
