FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM tomcat:10.1-jre21-temurin
COPY --from=build /workspace/target/pre-deploy-hook.war /usr/local/tomcat/webapps/ROOT.war
COPY docker/entrypoint.sh /usr/local/bin/entrypoint.sh
COPY docker/prepare-before-deploy.sh /usr/local/bin/prepare-before-deploy.sh
RUN sed -i 's/\r$//' /usr/local/bin/entrypoint.sh /usr/local/bin/prepare-before-deploy.sh \
    && chmod +x /usr/local/bin/entrypoint.sh /usr/local/bin/prepare-before-deploy.sh

EXPOSE 8080
ENTRYPOINT ["/usr/local/bin/entrypoint.sh"]
