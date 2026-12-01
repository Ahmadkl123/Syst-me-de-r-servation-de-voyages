# Reservation de voyage

Petit projet Java illustrant le patron de conception Facade pour coordonner la
reservation d'un vol, d'un hotel et le paiement.

## Fichiers

- `FacadeReservation.java` coordonne les services et gere la reservation ou son annulation.
- `ServiceVol.java` verifie, reserve et annule un vol.
- `ServiceHotel.java` verifie, reserve et annule un hotel.
- `ServicePaiement.java` valide un paiement et gere les remboursements.
- `Client.java` fournit un exemple d'appel de la facade depuis un client.
- `Main.java` lance des scenarios de demonstration.

## Prerequis

- Java Development Kit (JDK) installe.
- `javac` et `java` disponibles dans le terminal.

## Compiler et executer

Depuis le dossier du projet, lancez :

```powershell
javac *.java
java Main
```

Le programme affiche des scenarios couvrant une reservation reussie, son
annulation, l'indisponibilite d'un vol ou d'un hotel, ainsi qu'un paiement
insuffisant.
