# Require4Testing

Prototyp einer Webanwendung zur Organisation manueller Anwendertests im Rahmen der Fallstudie IPWA02-01.

## Funktionen

- Anforderungen erfassen
- Testfälle zu Anforderungen erstellen
- Tester:innen verwalten
- Testläufe anlegen
- Testzuweisungen erstellen
- Testergebnisse dokumentieren

## Technologien

- Java
- JSF / XHTML
- CDI-/JSF-Beans
- JPA / Hibernate
- MySQL

## Datenbankkonfiguration

Die Datenbankverbindung wird in `src/main/resources/META-INF/persistence.xml` konfiguriert. Das Datenbankpasswort ist aus Sicherheitsgründen nicht im Repository enthalten und muss lokal passend zur eigenen MySQL-Installation ergänzt werden.

## Build und Deployment

Das Projekt ist als Maven-Projekt aufgebaut. Die WAR-Datei kann mit folgendem Befehl erzeugt werden:

```bash
mvn clean package