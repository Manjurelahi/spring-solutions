# Run a prerequisite before WAR deployment

This standalone Spring Boot WAR is deployed to external Tomcat. The container entrypoint runs a separate prerequisite process first; only after it succeeds does the entrypoint start Tomcat. Tomcat then discovers and deploys `ROOT.war`.

```text
container starts -> prepare-before-deploy.sh -> catalina.sh run -> Tomcat deploys ROOT.war
```

The sample prerequisite writes a marker to `/tmp/pre-deploy-marker`. The endpoint reads that marker so the order is observable. Replace the sample script with a required command such as preparing runtime files or running a migration. Because the entrypoint uses `set -e` and does not continue after a failed prerequisite, Tomcat will not start if that process fails.

## Run

From this directory:

```shell
docker build -t pre-deploy-hook .
docker run --rm -p 8080:8080 pre-deploy-hook
```

Once Tomcat is ready, request `http://localhost:8080/api/deployment-order`. The response confirms that the prerequisite completed before Tomcat started.

For Kubernetes, use an `initContainer` for a prerequisite that must finish before the application container starts; Kubernetes gates application-container startup on successful completion of init containers. This example demonstrates the equivalent ordering in a single Tomcat container.

`ApplicationRunner` and `CommandLineRunner` are not substitutes for this external hook: they run during Spring application startup, after the servlet container has started loading the web application.
