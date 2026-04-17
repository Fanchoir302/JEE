# JEE
LA BRANCHE MAIN EST LA PLUS A JOUR !

- JDK 21
- Tomcat 10
  
Equipe 4 :
- AUBRY Chloé
- BIHET Lucie
- BRULÉ Quentin
- JOURDIN Clem
- ROUCHOUZE Hélène

## Inclure le .env
Il faut placer le .env fourni dans le dossier "src/main/resources" pour pouvoir se connecter à la base de données.

## Executable

### Makefile (Linux)
Pour qu’il fonctionne correctement de votre côté il faut que vous changiez la toute première ligne du makefile pour qu’elle contienne le dossier d’installation de votre serveur tomcat.

La commande 
`make`
crée l’archive target/JEE.war

La commande 
`make run`
vous permet de déployer l’archive sur votre serveur tomcat, et vous pouvez vérifier qu’il fonctionne en allant sur http://localhost:8080/JEE

La commande 
`make stop`
arrête le serveur tomcat (n’oubliez pas de faire ça si vous voulez tester avec eclipse)

La commande 
`make clean`
supprime les fichiers qui ont été créés pour faire tourner le serveur

### Autre méthode

Pour récupérer le war : Faire clique droit sur le projet -> Export -> Web -> WAR

- Déposer le fichier WAR dans le dossier webapps de son serveur Tomcat

- Aller dans Tomcat -> bin et lancer startup.bat

- Aller sur http://localhost:8080/JEE

- Fermer le terminal de Tomcat pour fermer le serveur


# Trouver la documentation Swagger

Afin d'accéder à la documentation Swagger de l'api, il faut aller à l'url http://localhost:8080/JEE/swagger-ui.html après avoir lancé le serveur Tomcat.

# Trouver la documentation JavaDoc

Afin d'accéder à la documentation JavaDoc du projet, il faut aller chercher livrables/javadoc/index.html

# Trouver les tests de couverture de code

Afin d'accéder au rapport de couverture du code par les tests de la DAO, il faut aller chercher livrables/jacoco/index.html
