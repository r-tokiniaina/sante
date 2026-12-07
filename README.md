# Medicall

## Configuration
- À mettre dans un `.env`:
```bash
DATABASE_USER=postgres
DATABASE_PASSWORD=password
DATABASE_URL=jdbc:postgresql://127.0.0.1:5432/medicall

JAVA_APP=localhost:8080/medicall
```
- Pour `java-app`, modifier dans `Makefile`:
```make
TOMCAT_DIR := /path/to/tomcat
```

## Lancement
- Pour `java-app`:
```bash
make deploy
```
