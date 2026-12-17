package interview.springboot.predeploy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PreDeployApplication {

    public static void main(String[] args) {
        runPrerequisiteCheck();
        SpringApplication.run(PreDeployApplication.class, args);
    }

    private static void runPrerequisiteCheck() {
        System.out.println("Running prerequisite check before embedded Tomcat starts.");
        boolean checkPassed = Boolean.parseBoolean(
                System.getenv().getOrDefault("PRE_DEPLOY_HOOK_CHECK_PASSED", "true"));
        if (!checkPassed) {
            throw new IllegalStateException("Prerequisite check failed; application will not start.");
        }
        System.out.println("Prerequisite check passed; starting the application.");
    }
}
