# 构建阶段
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# 拷贝 Maven 配置和 pom.xml
COPY settings.xml .
COPY pom.xml .

# 拷贝源码
COPY src ./src

# 打包（带 shell 级重试，网络不稳时最多重试 5 次）
RUN for i in 1 2 3 4 5; do \
      echo ">>> Attempt $i: building project..." && \
      mvn -s settings.xml package -DskipTests -B \
        -Dmaven.wagon.http.retryHandler.count=5 \
        -Dmaven.wagon.httpconnectionManager.ttlSeconds=120 \
      && break || echo ">>> Attempt $i failed, retrying in 10s..." && sleep 10; \
    done

# 运行阶段
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8965
ENTRYPOINT ["java", "-jar", "app.jar"]
