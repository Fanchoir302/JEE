PATH_TO_TOMCAT := /opt/tomcat
# à modifier selon votre dossier d'installation de Tomcat

.PHONY: run stop clean

target/JEE.war: src/main/*
	mvn clean package

run: target/JEE.war
	@echo "Using Tomcat path: $(PATH_TO_TOMCAT)"
	cp $< $(PATH_TO_TOMCAT)/webapps/
	$(PATH_TO_TOMCAT)/bin/startup.sh
	@echo "Application déployée sur Tomcat. Accédez à http://localhost:8080/JEE"

stop:
	$(PATH_TO_TOMCAT)/bin/shutdown.sh
	@echo "Application arrêtée."

clean:
	mvn clean
	rm -f $(PATH_TO_TOMCAT)/webapps/JEE.war
	@echo "Application nettoyée."