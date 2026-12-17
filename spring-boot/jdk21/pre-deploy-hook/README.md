# Check a prerequisite before embedded Tomcat starts

This is a runnable Spring Boot JAR with embedded Tomcat. Its `main` method runs a prerequisite check before calling `SpringApplication.run`. Spring Boot creates and starts embedded Tomcat as part of `SpringApplication.run`, so if the check fails that call is never reached and the web server does not start.

```text
main() -> prerequisite check -> SpringApplication.run() -> embedded Tomcat starts
```

The sample uses the `PRE_DEPLOY_HOOK_CHECK_PASSED` environment variable to make the ordering easy to demonstrate. It defaults to `true`; replace this check with the real condition you need (for example, checking a dependency or running a process and verifying its exit code).

## Run

From this directory, build and launch the runnable JAR:

```shell
mvn clean package
java -jar target/pre-deploy-hook.jar
```

The console prints the successful prerequisite check before Spring Boot's startup logs. Once the server is ready, request `http://localhost:8080/api/deployment-order`.

The same runnable JAR can be packaged in Docker:

```shell
docker build -t pre-deploy-hook .
docker run --rm -p 8080:8080 pre-deploy-hook
```

To demonstrate a failed check in Docker, pass the environment variable to the container:

```shell
docker run --rm -e PRE_DEPLOY_HOOK_CHECK_PASSED=false -p 8080:8080 pre-deploy-hook
```

That container exits before starting Spring Boot or embedded Tomcat.

To demonstrate failure in PowerShell, launch with the check set to false:

```powershell
$env:PRE_DEPLOY_HOOK_CHECK_PASSED = "false"
java -jar target/pre-deploy-hook.jar
```

The process exits with an exception before Spring Boot starts, and no embedded Tomcat server is launched. The sample does not need a marker file, an external Tomcat installation, or WAR deployment.

Do not use `ApplicationRunner` or `CommandLineRunner` for this ordering: they execute during Spring startup, after the embedded web server has begun starting.
