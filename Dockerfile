FROM node:24-bookworm AS frontend
WORKDIR /app
RUN git clone --depth 1 https://github.com/alonsoAT10/simulacro-reserva-frontend.git .
RUN npm ci --legacy-peer-deps && npm run build

FROM maven:3.9-eclipse-temurin-17 AS backend
WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY --from=frontend /app/dist/angular-upc-frontend-2026/browser ./src/main/resources/static
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=backend /app/target/*.jar app.jar
CMD ["java", "-jar", "app.jar"]
