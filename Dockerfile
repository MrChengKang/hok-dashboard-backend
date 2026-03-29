# 第一階段：使用 Maven 進行打包
FROM maven:3.8.5-openjdk-17 AS build
COPY . .
# 執行打包並跳過測試
RUN mvn clean package -DskipTests

# 第二階段：執行環境
FROM eclipse-temurin:17-jdk
# 使用通配符 *.jar 確保能抓到 target 資料夾下的 jar 包
COPY --from=build /target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]