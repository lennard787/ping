# Ping Display - Fabric Mod (Minecraft 1.21.1)

Diese Mod zeigt deinen aktuellen Ping als Text über der Hotbar an, im Format:

**Ping: 42 ms**

Das Wort **"Ping:"** wird in **Hellblau** dargestellt, der Zahlenwert in Weiß.

## Voraussetzungen

- Java 21 (JDK)
- Internetverbindung (zum Herunterladen der Gradle-Abhängigkeiten beim ersten Build)

## Mod bauen

Hinweis: Der Gradle-Wrapper (`gradlew`) ist in diesem Paket nicht enthalten. So baust du das Projekt:

1. Stelle sicher, dass **Gradle** (Version 8.8 oder neuer) installiert ist (https://gradle.org/install/).
2. Öffne ein Terminal im Projektordner.
3. Führe folgenden Befehl aus, um den Wrapper zu erzeugen (nur einmal nötig):

   `gradle wrapper`

4. Anschließend baust du das Projekt mit:

   - Linux/Mac: `./gradlew build`
   - Windows: `gradlew.bat build`

   (Alternativ direkt `gradle build` ohne Wrapper.)

5. Nach erfolgreichem Build findest du die fertige `.jar`-Datei unter:

   `build/libs/pingdisplay-1.0.0.jar`

**Tipp:** Du kannst das Projekt auch einfach in **IntelliJ IDEA** öffnen (mit installiertem Fabric/Gradle-Support) - IntelliJ erzeugt den Wrapper dann automatisch und du kannst direkt den Gradle-Task `build` ausführen.

## Installation

1. Stelle sicher, dass du **Fabric Loader** und die **Fabric API** für Minecraft 1.21.1 installiert hast (Fabric API als separate Mod in den `mods`-Ordner legen).
2. Kopiere die gebaute `pingdisplay-1.0.0.jar` ebenfalls in den `mods`-Ordner deiner Minecraft-Installation:

   - Windows: `%appdata%\.minecraft\mods`
   - Mac/Linux: `~/.minecraft/mods`

3. Starte Minecraft über das Fabric-Profil.

## Anpassungen

- **Farbe ändern**: In `PingDisplayClient.java` die Konstante `FARBE_HELLBLAU` (Hex-Farbcode, z. B. `0x55FFFF`) anpassen.
- **Position ändern**: Den Wert `screenHeight - 35` in der `y`-Berechnung verändern (kleinerer Wert = weiter oben).
- **Text anpassen**: Die Variablen `label` und `value` im Code ändern.
