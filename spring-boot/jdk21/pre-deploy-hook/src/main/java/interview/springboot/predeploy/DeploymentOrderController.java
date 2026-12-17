package interview.springboot.predeploy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeploymentOrderController {

    @GetMapping("/api/deployment-order")
    public String deploymentOrder() {
        return "The prerequisite check passed before embedded Tomcat started.";
    }
}
