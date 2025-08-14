FROM maven:3.8.4-openjdk-17-slim AS build
# Рабочая директория внутри контейнера
WORKDIR /app

# Копируем pom.xml и скачиваем зависимости (кешируем этот слой)
COPY pom.xml .
RUN mvn dependency:go-offline

# Копируем исходный код
COPY src ./src

# Собираем JAR-файл
RUN mvn package -DskipTests

# Указываем команду запуска
ENTRYPOINT ["java", "-jar", "target/auth-service.jar"]