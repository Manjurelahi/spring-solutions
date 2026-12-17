# Switch the embedded runtime server

This standalone Spring MVC application excludes Tomcat from `spring-boot-starter-web`. Maven profiles add exactly one servlet container implementation. The `tomcat` profile is active by default; activate `jetty` or `undertow` to build with that alternative instead. The application code is unchanged.

| Runtime | Build command |
| --- | --- |
| Tomcat (default) | `mvn clean package` |
| Jetty | `mvn -Pjetty clean package` |
| Undertow | `mvn -Pundertow clean package` |

Run the resulting jar with `java -jar target/runtime-server-switching-1.0.0.jar`, then request `http://localhost:8080/api/server`. The response names the selected `ServletWebServerFactory`.

The server is selected at build time because the selected implementation is on the application classpath. For a traditional WAR deployed to an external server, do not package an embedded server as the runtime choice; deploy to and configure the external container instead.
