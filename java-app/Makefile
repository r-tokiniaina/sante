APP_NAME := medicall
JAVA_DIR := src/main/java
WEBAPP_DIR := src/main/webapp
BUILD_DIR := build
PROPERTIES_FILE := ../.env
TOMCAT_DIR := /home/rokito/.local/opt/apache-tomcat-11.0.26
.PHONY: clean deploy

clean:
	touch build
	rm -rf build

deploy: clean
	find $(JAVA_DIR) -name "*.java" > sources.txt
	javac -parameters -cp "$(WEBAPP_DIR)/WEB-INF/lib/*" -d "$(BUILD_DIR)/WEB-INF/classes" @sources.txt
	rm sources.txt

	cp -r "$(WEBAPP_DIR)"/* $(BUILD_DIR)
	cp "$(PROPERTIES_FILE)" "$(BUILD_DIR)/WEB-INF/classes/application.properties"

	cd $(BUILD_DIR) && jar -cvf "$(APP_NAME).war" * && cd ..

	cp "$(BUILD_DIR)/$(APP_NAME).war" "$(TOMCAT_DIR)/webapps"
