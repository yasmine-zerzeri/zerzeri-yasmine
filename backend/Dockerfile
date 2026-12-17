FROM eclipse-temurin:17-jre

WORKDIR /app

# Le jar est produit par le stage "Build Backend" (backend/target/backend-1.0.0.jar)
COPY target/backend-1.0.0.jar app.jar

# Ne pas executer l'application en root
RUN useradd --system --no-create-home appuser
USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
