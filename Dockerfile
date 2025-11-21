FROM eclipse-temurin:17-jdk
WORKDIR ./
COPY . .
CMD ["./mvnw", "spring-boot:run"]
