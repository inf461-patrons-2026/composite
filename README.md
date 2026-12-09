# Composite

Devoir INF461 - Patrons de structuration - NGA YENDE Ali Junior - 23U2406

Contenu : `Code/` (exemple du cours), `Exemple_Modifie/Code/` (variante avec `FichierDOCX`), `Diagrammes/` (UML `.dia` / `.png`).

## Exemple du cours

`Element` (Component) est specialisee en `Fichier` (Leaf, avec `FichierTXT` et `FichierPDF`) et en `Dossier` (Composite), qui contient une liste d'`Element` et redefinit `decrire()` de facon recursive.

## Exemple modifie

Ajout d'une feuille `FichierDOCX` qui etend `Fichier`, sans modifier `Element`, `Dossier` ni la logique du client. Une feuille refuse l'ajout d'enfant (`UnsupportedOperationException`).

## Compilation

Exemple du cours :

```bash
cd Code
javac -d /tmp/build-composite *.java
java -cp /tmp/build-composite Client
```

Variante :

```bash
cd Exemple_Modifie/Code
javac -d /tmp/build-composite-mod *.java
java -cp /tmp/build-composite-mod Client
```
