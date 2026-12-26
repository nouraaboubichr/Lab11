# TP : Conteneurisation d'une application Spring Boot avec Docker

## Prérequis
- JDK 17 ou supérieur (Spring Boot 3.2 nécessite Java 17 ; Java 11 du sujet est incompatible).
- Maven 3.9 et Docker Desktop / Docker Engine.
- Ports 8080 disponibles.

Extraire le ZIP, puis ouvrir le terminal dans le dossier qui contient pom.xml.

## Exécuter localement avec Spring Boot

```bash
mvn spring-boot:run
```

Tester http://localhost:8080/hello et http://localhost:8080/greet.
Par défaut, les deux renvoient « Bonjour depuis Spring Boot! ». Arrêter avec Ctrl+C avant le déploiement Docker.

## Tests et JAR

```bash
mvn clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Les tests MockMvc vérifient les deux endpoints. Arrêter le JAR après le test.

## Image simple (1.0)

```bash
mvn clean package -DskipTests
docker build -f Dockerfile.simple -t spring-boot-demo:1.0 .
docker run --name spring-demo -d -p 8080:8080 spring-boot-demo:1.0
docker ps -f name=spring-demo
curl http://localhost:8080/hello
docker logs spring-demo
docker stop spring-demo
docker rm spring-demo
```

Une règle Dockerfile.simple.dockerignore permet de conserver le JAR dans le contexte du build simple.

## Image multi-stage (2.0)

```bash
docker build -t spring-boot-demo:2.0 .
docker run --name spring-demo -d -p 8080:8080 -e GREETING=Salut spring-boot-demo:2.0
docker ps
curl http://localhost:8080/greet
docker logs -f spring-demo
```

La réponse attendue est « Salut depuis Spring Boot! ». Quitter le suivi des logs avec Ctrl+C.
L'étape Maven construit le JAR et l'étape JRE exécute le JAR avec un utilisateur non-root.
Le Dockerfile optimisé n'exige pas de Maven installé sur l'hôte.

## Comparaison et nettoyage

```bash
docker images spring-boot-demo
docker stop spring-demo
docker rm spring-demo
```

Noter les tailles mesurées sur votre machine. Elles dépendent des images téléchargées et de l'architecture.

## Option PostgreSQL
Le profil Maven postgres ajoute Spring JDBC et le pilote PostgreSQL. L'application reste une API de salutations.
Construire une image dédiée :
```bash
docker build --build-arg MAVEN_ARGS=-Ppostgres -t spring-boot-demo:postgres .
docker network create demo-net
docker run -d --name pg-demo --network demo-net -e POSTGRES_USER=admin -e POSTGRES_PASSWORD=change-me -e POSTGRES_DB=mydb postgres:15-alpine
docker exec pg-demo pg_isready -U admin -d mydb
docker run -d --name spring-demo --network demo-net -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:postgresql://pg-demo:5432/mydb -e SPRING_DATASOURCE_USERNAME=admin -e SPRING_DATASOURCE_PASSWORD=change-me spring-boot-demo:postgres
```
Attendre que PostgreSQL soit prêt, puis exécuter la dernière commande. Le mot de passe est une valeur d'exemple à remplacer dans les deux commandes. Le code ne réalise pas de requête SQL : le profil est fourni pour l'intégration facultative.

## Vérifications locales sans Maven ni Docker
Le dossier local contient une vérification des messages Java et un petit serveur HTTP Java standard qui réutilise GreetingMessages.
```bash
mkdir -p local/classes
javac --release 17 -d local/classes src/main/java/com/example/demo/GreetingMessages.java local/GreetingCheck.java local/LocalPreview.java
java -cp local/classes GreetingCheck
java -cp local/classes LocalPreview
```
Sur PowerShell, utiliser New-Item -ItemType Directory -Force local/classes à la place de mkdir -p.
Tester http://localhost:18081/hello et http://localhost:18081/greet.
Ces vérifications n'exécutent pas Spring Boot. Maven, Spring Boot et Docker n'ont pas été exécutés dans l'environnement de création du ZIP.
