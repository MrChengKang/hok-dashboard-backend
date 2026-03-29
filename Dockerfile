# 第一階段：使用 Maven 進行打包
FROM maven:3.8.5-openjdk-17 AS build
COPY . .
RUN mvn clean package -DskipTests

# 第二階段：使用運行環境執行 jar 包
# 🔴 這裡更換為 eclipse-temurin，這是目前最穩定且 Render 支援度最高的 Java 鏡像
FROM eclipse-temurin:17-jdk
COPY --from=build /target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]